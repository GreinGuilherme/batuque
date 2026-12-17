package com.api.batuque.adpater.input.calendario.dto;

import com.api.batuque.domain.enums.EventoCalendarioEnum;

import java.time.LocalDate;

public record CalendarioResponse (
        Long id,
        String nomeEvento,
        String descricao,
        LocalDate dataEvento,
        EventoCalendarioEnum tipoEventoCalendario,
        Boolean eventoRecorrenteAnual) {}
