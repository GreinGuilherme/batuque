package com.api.batuque.domain.model;

import com.api.batuque.domain.enums.EventoCalendarioEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class CalendarioEvento {

    private Long id;
    private LocalDate dataEvento;
    private String nomeEvento;
    private String descricao;
    private EventoCalendarioEnum tipoEventoCalendario;
    private Boolean eventoRecorrenteAnual;
    private LocalDateTime dataCriacao;
}
