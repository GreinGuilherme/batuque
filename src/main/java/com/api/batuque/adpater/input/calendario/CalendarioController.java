package com.api.batuque.adpater.input.calendario;

import com.api.batuque.adpater.input.calendario.dto.CalendarioFiltroRequest;
import com.api.batuque.adpater.input.calendario.dto.CalendarioRequest;
import com.api.batuque.adpater.input.calendario.dto.CalendarioResponse;
import com.api.batuque.adpater.input.calendario.mapper.CalendarioRequestMapper;
import com.api.batuque.domain.model.CalendarioEvento;
import com.api.batuque.domain.model.CalendarioEventoFiltro;
import com.api.batuque.domain.port.input.ControleCalendarioInputPort;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/calendario")
public class CalendarioController {

    private final ControleCalendarioInputPort calendarioInputPort;
    private final CalendarioRequestMapper calendarioRequestMapper;

    @PostMapping(value = "/cadastrar", produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<?> cadastrarEvento (@RequestBody CalendarioRequest request) {
        log.info("[SALVAR CALENDARIO] - Iniciando processo para cadastrar evento no calendario: {}", request.nomeEvento());
        CalendarioEvento calendarioEvento = calendarioRequestMapper.dtoToModel(request);
        calendarioInputPort.cadastrarEvento(calendarioEvento);
        log.info("[SALVAR CALENDARIO] - Evento salvo no calendario com sucesso!");
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping(value = "/buscar/{mes}/{ano}")
    public ResponseEntity<List<CalendarioResponse>> buscarPorMesAno(@PathVariable Integer mes, @PathVariable Integer ano) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar o evento.");
        List<CalendarioEvento> response = calendarioInputPort.buscarPorMesAno(mes, ano);
        List<CalendarioResponse> responselist = calendarioRequestMapper.modelToResponseList(response);
        log.info("[BUSCAR CALENDARIO] - Busca de evento realizada com sucesso");
        return ResponseEntity.ok().body(responselist);
    }

    @GetMapping(value = "/buscar/{id}")
    public ResponseEntity<CalendarioResponse> buscarPorId(@PathVariable Long id) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar o evento.");
        CalendarioEvento response = calendarioInputPort.buscarPorId(id);
        CalendarioResponse responselist = calendarioRequestMapper.modelToResponse(response);
        log.info("[BUSCAR CALENDARIO] - Busca de evento realizada com sucesso");
        return ResponseEntity.ok().body(responselist);
    }

    @GetMapping(value = "/buscar/filtrar")
    public ResponseEntity<List<CalendarioResponse>> buscarPorFiltro(@RequestBody CalendarioFiltroRequest request) {
        log.info("[BUSCAR CALENDARIO] - Iniciando processo para buscar evento por filtro.");
        CalendarioEventoFiltro filtro = calendarioRequestMapper.dtoToModelFiltro(request);
        List<CalendarioEvento> response = calendarioInputPort.buscarPorFiltro(filtro);
        List<CalendarioResponse> responselist = calendarioRequestMapper.modelToResponseList(response);
        log.info("[BUSCAR CALENDARIO] - Busca de pontos realizada com sucesso");
        return ResponseEntity.ok().body(responselist);
    }

    @DeleteMapping(value = "/deletar/{id}")
    public ResponseEntity<?> deletarCalendarioPorId(@PathVariable Long id,
                                                    @RequestParam(required = false) String nomeEvento) {
        log.info("[DELETAR CALENDARIO] - Iniciando processo para deletar evento: {}.", nomeEvento);
        calendarioInputPort.deletarPorId(id, nomeEvento);
        log.info("[DELETAR CALENDARIO] - Deleção do devento: {}, realizada com sucesso.", nomeEvento);
        return ResponseEntity.ok().build();
    }

    @PutMapping(value = "/atualizar/{id}", produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<?> altualizarCalendario (@PathVariable Long id,
                                                   @RequestBody CalendarioRequest request) {
        log.info("[ATUALIZAR CALENDARIO] - Iniciando processo para atualizar o calendario: {}", request.nomeEvento());
        CalendarioEvento calendarioEvento = calendarioRequestMapper.dtoToModel(request);
        calendarioInputPort.atualizarCalendario(id, calendarioEvento);
        log.info("[ATUALIZAR CALENDARIO] - Atualização realizada com sucesso");
        return ResponseEntity.ok().build();
    }
}
