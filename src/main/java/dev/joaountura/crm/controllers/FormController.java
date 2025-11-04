package dev.joaountura.crm.controllers;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import dev.joaountura.crm.models.Form;
import dev.joaountura.crm.models.FormResponse;
import dev.joaountura.crm.services.FormServices;
import dev.joaountura.crm.types.FormInput;
import dev.joaountura.crm.types.FormResponseInput;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


@DgsComponent
public class FormController {

    @Autowired
    private FormServices formServices;

    @DgsQuery
    public List<Form> form(){
        return formServices.getAllForms();
    }

    @DgsMutation
    public Form createForm(@InputArgument("input")FormInput formInput){
        return formServices.createQuestionsAndForm(formInput);
    }

    @DgsMutation
    public FormResponse createFormResponse(@InputArgument("input") FormResponseInput formResponseInput){
        return formServices.createAnswersAndFormResponse(formResponseInput);
    }

}
