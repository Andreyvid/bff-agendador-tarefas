package andreyvid.bffagendadortarefas.business;

import andreyvid.bffagendadortarefas.business.dto.TarefasDto;
import andreyvid.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import andreyvid.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import andreyvid.bffagendadortarefas.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasClient tarefasClient;

    public TarefasDto gravarTarefa(String token, TarefasDTORequest dto) {
        return tarefasClient.gravarTarefas(dto, token);
    }

    public List<TarefasDto> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                            LocalDateTime dataFinal,
                                                            String token) {
        return tarefasClient.buscaListaDeTarefasPorPeriodo(dataInicial, dataFinal, token);

    }

    public List<TarefasDto> buscaTarefasPorEmail(String token) {

        return tarefasClient.buscaTarefasPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token) {

        tarefasClient.deletaTarefaPorId(id, token);

    }

    public TarefasDto alteraStatus(StatusNotificacaoEnum status, String id, String token) {

        return tarefasClient.alteraStatusNotificacao(status, id, token);

    }

    public TarefasDto updateTarefas(TarefasDTORequest dto, String id, String token) {

        return tarefasClient.updateTarefas(dto, id, token);

    }


}
