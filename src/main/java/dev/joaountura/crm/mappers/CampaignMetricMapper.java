package dev.joaountura.crm.mappers;

import dev.joaountura.crm.models.CampaignMetric;
import dev.joaountura.crm.types.CampaignMetricInput;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CampaignMetricMapper {


    CampaignMetric toEntity(CampaignMetricInput campaignMetricInput);

}
