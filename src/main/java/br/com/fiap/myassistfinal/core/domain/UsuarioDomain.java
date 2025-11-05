package br.com.fiap.myassistfinal.core.domain;

import br.com.fiap.myassistfinal.entrypoint.dto.UsuarioRequestDto;
import br.com.fiap.myassistfinal.resources.repository.entity.UsuarioEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class UsuarioDomain {
    private String usuario;
    private String senha;

    public UsuarioDomain(UsuarioRequestDto request){
        this.usuario = request.getUsuario();
        this.senha = request.getSenha();
    }

    public UsuarioDomain(UsuarioEntity usuarioEntity){
        if (usuarioEntity == null){
            return;
        }

        this.usuario = usuarioEntity.getUsuario();
        this.senha = usuarioEntity.getSenha();
    }
}
