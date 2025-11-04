package dev.joaountura.crm.controllers;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import dev.joaountura.crm.models.Client;
import dev.joaountura.crm.models.enums.Stage;
import dev.joaountura.crm.services.ClienteServices;
import dev.joaountura.crm.types.ClientInput;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;



import java.util.List;


@DgsComponent
public class ClientController {

    @Autowired
    private ClienteServices clienteServices;

    @DgsQuery
    public List<Client> client(){
        return clienteServices.getAllClients();
    }


    @DgsMutation
    @Transactional
    public Client createClient(@InputArgument("input") ClientInput clientInput){
        return clienteServices.createClient(clientInput);
    }

    @DgsMutation
    @Transactional
    public Client updateClient(@InputArgument("externalId") String externalId, @InputArgument("input") ClientInput clientInput){
        return clienteServices.updateClient(externalId, clientInput);
    }

    @DgsMutation
    @Transactional
    public Boolean deleteClient(@InputArgument String externalId){
        clienteServices.deleteClientByExternalId(externalId);
        return true;
    }



}
