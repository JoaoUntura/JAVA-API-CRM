package dev.joaountura.crm.services;

import dev.joaountura.crm.mappers.CampaignMapper;
import dev.joaountura.crm.mappers.CampaignMetricMapper;
import dev.joaountura.crm.models.Campaign;
import dev.joaountura.crm.models.CampaignMetric;
import dev.joaountura.crm.repositories.CampaignMetricRepo;
import dev.joaountura.crm.repositories.CampaignRepo;
import dev.joaountura.crm.types.CampaignInput;
import dev.joaountura.crm.types.CampaignMetricInput;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CampaignServices {

    @Autowired
    private CampaignRepo campaignRepo;

    @Autowired
    private CampaignMetricRepo campaignMetricRepo;

    @Autowired
    private CampaignMapper campaignMapper;

    @Autowired
    private CampaignMetricMapper campaignMetricMapper;

    public List<Campaign> getAllCampaigns(){
        return campaignRepo.findAll();
    }

    public List<CampaignMetric> getAllCampaignMetrics(){
        return  campaignMetricRepo.findAll();
    }

    public Campaign createCampaign(CampaignInput campaingInput){
        return campaignRepo.save(campaignMapper.toEntity(campaingInput));
    }


    public CampaignMetric createCampaignMetric(CampaignMetricInput campaignMetricInput){

        Campaign campaign = campaignRepo.findByExternalId(UUID.fromString(campaignMetricInput.getCampaignId())).orElseThrow();

        CampaignMetric campaignMetric =  campaignMetricMapper.toEntity(campaignMetricInput);

        campaignMetric.setCampaign(campaign);

        return campaignMetricRepo.save(campaignMetric);
    }
}
