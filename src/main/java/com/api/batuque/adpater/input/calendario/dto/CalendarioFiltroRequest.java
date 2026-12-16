package com.api.batuque.adpater.input.calendario.dto;

import com.api.batuque.domain.enums.EventoCalendarioEnum;

public record CalendarioFiltroRequest (
    Integer ano,
    Integer mes,
    EventoCalendarioEnum tipo,
    String titulo) {}
