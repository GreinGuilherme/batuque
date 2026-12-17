package com.api.batuque.domain.port.input;

import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;

import java.util.List;

public interface ControleCalendarioInputPort {
    CalendarioEvento cadastrarEvento(CalendarioEvento evento);
    List<CalendarioEvento> buscarPorMesAno(Integer mes, Integer ano);
    CalendarioEvento buscarPorId(Long id);
    List<CalendarioEvento> buscarPorFiltro(CalendarioEventoFiltro filtro);
    void deletarPorId(Long id, String nomeEvento);
    void atualizarCalendario(Long id, CalendarioEvento evento);
}
