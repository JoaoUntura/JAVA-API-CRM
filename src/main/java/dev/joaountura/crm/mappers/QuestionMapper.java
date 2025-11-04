package dev.joaountura.crm.mappers;

import dev.joaountura.crm.models.Question;
import dev.joaountura.crm.types.QuestionInput;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface QuestionMapper {


    Question toEntity(QuestionInput questionInput);


}
