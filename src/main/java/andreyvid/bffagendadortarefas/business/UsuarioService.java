package andreyvid.bffagendadortarefas.business;


import andreyvid.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import andreyvid.bffagendadortarefas.business.dto.in.LoginRequestDTO;
import andreyvid.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import andreyvid.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import andreyvid.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioDTORequest salvaUsuario(UsuarioDTORequest usuarioDTO) {

        return client.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginRequestDTO dto) {
        return client.login(dto);
    }

    public UsuarioDTORequest buscarUsuarioPorEmail(String email, String token) {

        return client.buscarUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {

        client.deletarUsuarioPorEmail(email, token);
    }

    public UsuarioDTORequest atualizaDadosUsuario(String token, UsuarioDTORequest dto) {

        return client.atualizaDadosUsuario(dto, token);
    }

    public EnderecoDTORequest atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {

        return client.atualizaEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTORequest atualizaTelefone(Long idTelefone, TelefoneDTORequest dto, String token) {

        return client.atualizaTelefone(dto, idTelefone, token);
    }

    public EnderecoDTORequest cadastraEndereco(String token, EnderecoDTORequest dto) {

        return client.cadastraEndereco(dto, token);
    }

    public TelefoneDTORequest cadastraTelefone(String token, TelefoneDTORequest dto) {

        return client.cadastraTelefone(dto, token);
    }
}
