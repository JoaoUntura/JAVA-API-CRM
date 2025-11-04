package dev.joaountura.crm.services;

import dev.joaountura.crm.mappers.ClientMapper;
import dev.joaountura.crm.models.Client;
import dev.joaountura.crm.models.StageUpdate;
import dev.joaountura.crm.models.enums.Stage;
import dev.joaountura.crm.repositories.ClientRepo;
import dev.joaountura.crm.repositories.StageUpdateRepo;
import dev.joaountura.crm.types.ClientInput;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClienteServices {

    @Autowired
    private ClientRepo clientRepo;

    @Autowired
    private StageUpdateRepo stageUpdateRepo;


    @Autowired
    private ClientMapper clientMapper;

    public List<Client> getAllClients(){
        return  clientRepo.findAll();
    }

    public Client createClient(ClientInput clientInput){
        Client client = clientMapper.toEntity(clientInput);

        return clientRepo.save(client);
    }

    public void deleteClientByExternalId(String externalId){
        clientRepo.deleteByExternalId(UUID.fromString(externalId));
    }

    public Client updateClient(String externalId, ClientInput clientInput){

        Client client = clientRepo.findByExternalId(UUID.fromString(externalId)).orElseThrow();

        if (clientInput.getStage() != null){
            stageUpdateRepo.save(StageUpdate
                    .builder()
                    .client(client)
                    .previousStage(client.getStage())
                    .newStage(clientInput.getStage())
                    .build()
            );
        }
        clientMapper.updateClientFromInput(clientInput, client);
       return clientRepo.save(client);


    }



}
