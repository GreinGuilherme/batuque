package com.api.batuque.domain.model;

import com.api.batuque.domain.enums.EventoCalendarioEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CalendarioEventoFiltro {

    private Integer ano;
    private Integer mes;
    private EventoCalendarioEnum tipo;
    private String titulo;
}
