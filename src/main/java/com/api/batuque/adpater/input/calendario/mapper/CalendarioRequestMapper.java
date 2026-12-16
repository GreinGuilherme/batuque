package com.api.batuque.adpater.input.calendario.mapper;


import com.api.batuque.adpater.input.calendario.dto.CalendarioFiltroRequest;
import com.api.batuque.adpater.input.calendario.dto.CalendarioRequest;
import com.api.batuque.adpater.input.calendario.dto.CalendarioResponse;
import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CalendarioRequestMapper {

    // Entrada (POST)
    CalendarioRequest modelToDto(CalendarioEvento calendarioEvento);
    CalendarioEvento dtoToModel(CalendarioRequest calendarioRequest);
    CalendarioFiltroRequest modelToDtoFiltro(CalendarioEventoFiltro calendarioEvento);
    CalendarioEventoFiltro dtoToModelFiltro(CalendarioFiltroRequest calendarioRequest);



    // Saída (GET)
    CalendarioResponse modelToResponse(CalendarioEvento calendarioEvento);
    List<CalendarioResponse> modelToResponseList(List<CalendarioEvento> calendarioEvento);
}
