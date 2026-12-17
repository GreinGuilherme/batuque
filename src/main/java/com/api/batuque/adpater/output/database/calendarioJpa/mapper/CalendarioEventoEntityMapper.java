package com.api.batuque.adpater.output.database.calendarioJpa.mapper;

import com.api.batuque.adpater.output.database.calendarioJpa.entity.CalendarioEventoEntity;
import com.api.batuque.adpater.output.database.pontoJpa.mapper.PontoEntityMapper;
import com.api.batuque.domain.model.CalendarioEvento;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {PontoEntityMapper.class})
public interface CalendarioEventoEntityMapper {
        CalendarioEventoEntity modelToEntity(CalendarioEvento calendarioEvento);
    CalendarioEvento entityToModel(CalendarioEventoEntity calendarioEventoEntity);
}
