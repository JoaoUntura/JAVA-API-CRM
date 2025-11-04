package dev.joaountura.crm.controllers;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import dev.joaountura.crm.models.Campaign;
import dev.joaountura.crm.models.CampaignMetric;
import dev.joaountura.crm.services.CampaignServices;
import dev.joaountura.crm.types.CampaignInput;
import dev.joaountura.crm.types.CampaignMetricInput;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@DgsComponent
public class CampaignController {

    @Autowired
    private CampaignServices campaignServices;

    @DgsQuery
    public List<Campaign> campaign(){
        return campaignServices.getAllCampaigns();
    }

    @DgsQuery
    public List<CampaignMetric> campaignMetric(){
        return campaignServices.getAllCampaignMetrics();
    }


    @DgsMutation
    public Campaign createCampaign(@InputArgument("input") CampaignInput campaignInput){
        return campaignServices.createCampaign(campaignInput);
    }


    @DgsMutation
    public CampaignMetric createCampaignMetric(@InputArgument("input") CampaignMetricInput campaignMetricInput){
        return campaignServices.createCampaignMetric(campaignMetricInput);
    }


}
