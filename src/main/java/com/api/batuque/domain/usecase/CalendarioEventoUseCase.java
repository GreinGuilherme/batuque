package com.api.batuque.domain.usecase;

import com.api.batuque.domain.Exception.BadRequestException;
import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;
import com.api.batuque.domain.port.input.ControleCalendarioInputPort;
import com.api.batuque.domain.port.output.CalendarioEventoRepositoryOutputPort;
import com.api.batuque.domain.utils.SyncEvent;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.List;

@Slf4j
@AllArgsConstructor
public class CalendarioEventoUseCase implements ControleCalendarioInputPort {
    private final CalendarioEventoRepositoryOutputPort calendarioEventoRepositoryOutputPort;
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public CalendarioEvento cadastrarEvento(CalendarioEvento evento) {
        log.info("[SALVAR CALENDARIO] - Iniciando processo para salvar o evento: ", evento.getNomeEvento());
        CalendarioEvento eventoSalvo = calendarioEventoRepositoryOutputPort.cadastrarEvento(evento);
        messagingTemplate.convertAndSend("/topic/calendario", new SyncEvent<>("CREATE", eventoSalvo));
        log.info("[SALVAR CALENDARIO] - Processo de salvar evento concluído!");
        return eventoSalvo;
    }

    @Override
    public List<CalendarioEvento> buscarPorMesAno(Integer mes, Integer ano) {
        if (mes < 1 || mes > 12) {
            throw new BadRequestException("O mês deve estar entre 1 e 12.");
        }
        if (ano < 1900 || ano > 2100) {
            throw new BadRequestException("Ano inválido.");
        }

        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar o evento filtrado.");
        List<CalendarioEvento> eventoEncontrado = calendarioEventoRepositoryOutputPort.buscarPorMesAno(mes, ano);
        log.info("[BUSCAR CALENDARIO] - Processo de busca por evento filtrado concluído!");
        return eventoEncontrado;
    }

    @Override
    public CalendarioEvento buscarPorId(Long id) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar o evento expecifico.");
        CalendarioEvento eventoEncontrado = calendarioEventoRepositoryOutputPort.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento não encontrado para o ID: " + id));
        log.info("[BUSCAR CALENDARIO] - Processo de busca por evento especifico concluído!");
        return eventoEncontrado;
    }

    @Override
    public List<CalendarioEvento> buscarPorFiltro(CalendarioEventoFiltro filtro) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar o evento filtrado.");
        List<CalendarioEvento> eventoEncontrado = calendarioEventoRepositoryOutputPort.buscarPorFiltro(filtro);
        log.info("[BUSCAR CALENDARIO] - Processo de busca por evento filtrado concluído!");
        return eventoEncontrado;
    }

    @Override
    public void deletarPorId(Long id, String nomeEvento) {
        log.info("[DELETAR CALENDARIO] - Iniciando processo para deletar o evento.");
        calendarioEventoRepositoryOutputPort.deletarPorId(id);
        messagingTemplate.convertAndSend("/topic/calendario", new SyncEvent<>("DELETE", id));
        log.info("[DELETAR CALENDARIO] - Processo de deleção para o evento realizado!");
    }

    @Override
    public void atualizarCalendario(Long id, CalendarioEvento evento) {
        log.info("[ATUALIZAR CALENDARIO] - Iniciando processo para atualizar o evento: .", evento.getNomeEvento());
        CalendarioEvento eventoEncontrado = calendarioEventoRepositoryOutputPort.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException("Evento não encontrado para o ID: " + id));
        evento.setId(eventoEncontrado.getId());
        calendarioEventoRepositoryOutputPort.atualizarCalendario(evento);
        messagingTemplate.convertAndSend("/topic/calendario", new SyncEvent<>("UPDATE", evento));
        log.info("[ATUALIZAR CALENDARIO] - Processo de atualização para o evento realizado!");
    }
}
