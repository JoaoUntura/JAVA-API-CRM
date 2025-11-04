package dev.joaountura.crm.services;

import dev.joaountura.crm.mappers.QuestionMapper;
import dev.joaountura.crm.models.*;
import dev.joaountura.crm.repositories.ClientRepo;
import dev.joaountura.crm.repositories.FormRepo;
import dev.joaountura.crm.repositories.FormResponseRepo;
import dev.joaountura.crm.repositories.QuestionRepo;
import dev.joaountura.crm.types.FormInput;
import dev.joaountura.crm.types.FormResponseInput;
import dev.joaountura.crm.types.QuestionInput;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FormServices {

    @Autowired
    private FormRepo formRepo;

    @Autowired
    private FormResponseRepo formResponseRepo;

    @Autowired
    private QuestionRepo questionRepo;

    @Autowired
    private ClientRepo clientRepo;

    @Autowired
    private QuestionMapper questionMapper;


    public List<Form> getAllForms(){
        return formRepo.findAll();
    }

    @Transactional
    public Form createQuestionsAndForm(FormInput formInput) {
        Form form = Form.builder()
                .build();

        List<Question> questions = formInput.getQuestions().stream()
                .map(q -> questionMapper.toEntity(q))
                .toList();

        form.setQuestions(questions);
        return formRepo.save(form);
    }

    @Transactional
    public FormResponse createAnswersAndFormResponse(FormResponseInput formResponseInput){

        Client client = clientRepo.findByExternalId(UUID.fromString(formResponseInput.getClientId())).orElseThrow();
        Form form = formRepo.findByExternalId(UUID.fromString(formResponseInput.getFormId())).orElseThrow();

        List<Answer> answerList = formResponseInput.getAnswerList().stream().map(answerInput -> {
            Question question = questionRepo.findReferenceById(Integer.valueOf(answerInput.getQuestionId()));
            return Answer.builder()
                    .answerText(answerInput.getAnswerText())
                    .question(question)
                    .build();
        }).toList();


        FormResponse formResponse = FormResponse.builder()
                .answerList(answerList)
                .form(form)
                .client(client)
                .build();

        return formResponseRepo.save(formResponse);


    }

}
