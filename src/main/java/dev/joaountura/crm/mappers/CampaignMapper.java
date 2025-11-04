package dev.joaountura.crm.mappers;

import dev.joaountura.crm.models.Campaign;
import dev.joaountura.crm.types.CampaignInput;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CampaignMapper {

    Campaign toEntity(CampaignInput campaingInput);

}
