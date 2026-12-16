package com.api.batuque.domain.port.output;

import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;

import java.util.List;
import java.util.Optional;

public interface CalendarioEventoRepositoryOutputPort {
    CalendarioEvento cadastrarEvento(CalendarioEvento evento);
    List<CalendarioEvento> buscarPorMesAno(Integer mes, Integer ano);
    Optional<CalendarioEvento> buscarPorId(Long id);
    List<CalendarioEvento> buscarPorFiltro(CalendarioEventoFiltro filtro);
    void deletarPorId(Long id);
    void atualizarCalendario(CalendarioEvento evento);
}
