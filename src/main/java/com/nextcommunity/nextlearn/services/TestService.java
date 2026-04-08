package com.nextcommunity.nextlearn.services;

import com.nextcommunity.nextlearn.dto.TestDtos.*;
import com.nextcommunity.nextlearn.entity.*;
import com.nextcommunity.nextlearn.repository.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TestService {

    private static final int QUESTIONS_PAR_COMPETENCE = 3;

    private final TestRepository testRepo;
    private final TestQuestionRepository testQuestionRepo;
    private final EmployeRepository employeRepo;
    private final ProfilRequisRepository profilRequisRepo;
    private final QuestionRepository questionRepo;
    private final CompetenceRepository competenceRepo;
    private final EvaluationRepository evaluationRepo;
    private final UtilisateurRepository utilisateurRepo;

    @Transactional
    public TestEnCoursDto genererTest(Long employeId) {
        // Vérifier qu'il n'y a pas déjà un test en cours
        testRepo.findByEmployeIdAndStatut(employeId, "EN_COURS").ifPresent(t -> {
            throw new RuntimeException("Un test est déjà en cours pour cet employé");
        });

        // Récupérer le poste de l'employé
        Employe employe = employeRepo.findById(employeId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        if (employe.getPosteId() == null) {
            throw new RuntimeException("L'employé n'a pas de poste assigné");
        }

        // Récupérer les compétences du poste
        List<ProfilRequis> profils = profilRequisRepo.findByPosteId(employe.getPosteId());
        if (profils.isEmpty()) {
            throw new RuntimeException("Aucun profil requis défini pour ce poste");
        }

        // Créer le test
        Test test = Test.builder()
                .employeId(employeId)
                .date(LocalDate.now())
                .statut("EN_COURS")
                .build();
        test = testRepo.save(test);

        // Tirer aléatoirement les questions par compétence
        List<QuestionDto> questionDtos = new ArrayList<>();

        for (ProfilRequis profil : profils) {
            List<Question> questions = questionRepo.findRandomByCompetenceId(
                    profil.getCompetenceId(), QUESTIONS_PAR_COMPETENCE);

            for (Question q : questions) {
                TestQuestion tq = TestQuestion.builder()
                        .testId(test.getId())
                        .questionId(q.getId())
                        .reponseEmploye(null)
                        .estCorrect(false)
                        .build();
                testQuestionRepo.save(tq);

                QuestionDto dto = buildQuestionDto(q);
                questionDtos.add(dto);
            }
        }

        TestEnCoursDto result = new TestEnCoursDto();
        result.setTestId(test.getId());
        result.setQuestions(questionDtos);
        return result;
    }

    public TestEnCoursDto getTestEnCours(Long employeId) {
        Test test = testRepo.findByEmployeIdAndStatut(employeId, "EN_COURS")
                .orElseThrow(() -> new RuntimeException("Aucun test en cours pour cet employé"));

        List<TestQuestion> testQuestions = testQuestionRepo.findByTestId(test.getId());
        List<QuestionDto> dtos = testQuestions.stream()
                .map(tq -> {
                    Question q = questionRepo.findById(tq.getQuestionId())
                            .orElseThrow(() -> new RuntimeException("Question introuvable"));
                    return buildQuestionDto(q);
                })
                .collect(Collectors.toList());

        TestEnCoursDto result = new TestEnCoursDto();
        result.setTestId(test.getId());
        result.setQuestions(dtos);
        return result;
    }

    @Transactional
    public void soumettrReponse(Long testId, ReponseRequest request) {
        Test test = testRepo.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test introuvable"));

        if (!"EN_COURS".equals(test.getStatut())) {
            throw new RuntimeException("Ce test est déjà terminé");
        }

        TestQuestion tq = testQuestionRepo.findByTestIdAndQuestionId(testId, request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question non trouvée dans ce test"));

        Question question = questionRepo.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question introuvable"));

        boolean correct = false;
        if ("QCM".equals(question.getType())) {
            correct = question.getBonneReponse() != null &&
                    question.getBonneReponse().equalsIgnoreCase(request.getReponse());
        } else {
            // Pour les questions TEXTE, comparaison simple (à enrichir si besoin)
            correct = question.getBonneReponse() != null &&
                    question.getBonneReponse().equalsIgnoreCase(
                            request.getReponse() != null ? request.getReponse().trim() : "");
        }

        tq.setReponseEmploye(request.getReponse());
        tq.setEstCorrect(correct);
        testQuestionRepo.save(tq);
    }

    @Transactional
    public void terminerTest(Long testId) {
        Test test = testRepo.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test introuvable"));

        if (!"EN_COURS".equals(test.getStatut())) {
            throw new RuntimeException("Ce test est déjà terminé");
        }

        // Calculer le score pondéré
        Employe employe = employeRepo.findById(test.getEmployeId())
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        List<ProfilRequis> profils = profilRequisRepo.findByPosteId(employe.getPosteId());
        List<TestQuestion> testQuestions = testQuestionRepo.findByTestId(testId);

        double scoreFinal = 0;
        double totalCoeff = 0;

        for (ProfilRequis profil : profils) {
            // Questions de ce test pour cette compétence
            List<Long> questionsDeCompetence = questionRepo.findByCompetenceId(profil.getCompetenceId())
                    .stream().map(Question::getId).collect(Collectors.toList());

            List<TestQuestion> tqsDeCompetence = testQuestions.stream()
                    .filter(tq -> questionsDeCompetence.contains(tq.getQuestionId()))
                    .collect(Collectors.toList());

            if (!tqsDeCompetence.isEmpty()) {
                long nbBonnes = tqsDeCompetence.stream().filter(tq -> Boolean.TRUE.equals(tq.getEstCorrect())).count();
                double scoreComp = ((double) nbBonnes / tqsDeCompetence.size()) * 100;
                scoreFinal += scoreComp * profil.getCoefficient();
                totalCoeff += profil.getCoefficient();
            }
        }

        if (totalCoeff > 0) {
            scoreFinal = scoreFinal / totalCoeff;
        }

        String statut = scoreFinal >= 70 ? "APTE" : "NON_APTE";

        // Sauvegarder l'évaluation
        Evaluation evaluation = Evaluation.builder()
                .employeId(test.getEmployeId())
                .date(LocalDate.now())
                .score(scoreFinal)
                .statut(statut)
                .build();
        evaluationRepo.save(evaluation);

        // Mettre à jour le statut du test
        test.setStatut("TERMINE");
        testRepo.save(test);
    }

    private QuestionDto buildQuestionDto(Question q) {
        QuestionDto dto = new QuestionDto();
        dto.setId(q.getId());
        dto.setContenu(q.getContenu());
        dto.setType(q.getType());
        dto.setOptions(q.getOptions());
        competenceRepo.findById(q.getCompetenceId()).ifPresent(c -> dto.setCompetenceNom(c.getNom()));
        return dto;
    }
}