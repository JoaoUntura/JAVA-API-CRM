package dev.joaountura.crm.mappers;

import dev.joaountura.crm.models.Client;
import dev.joaountura.crm.types.ClientInput;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    Client toEntity(ClientInput dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateClientFromInput(ClientInput dto, @MappingTarget Client entity);
}

