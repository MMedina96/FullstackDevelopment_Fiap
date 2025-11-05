package br.com.fiap.myassistfinal.entrypoint.dto;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioResponseDto {
    private String usuario;
    private String senha;

    public UsuarioResponseDto(UsuarioDomain usuarioDomain){
        this.usuario = usuarioDomain.getUsuario();
        this.senha = usuarioDomain.getSenha();
    }
}
