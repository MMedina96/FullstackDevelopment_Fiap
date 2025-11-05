package br.com.fiap.myassistfinal.core.business.impl;

import br.com.fiap.myassistfinal.commom.exceptions.UnprocessableException;
import br.com.fiap.myassistfinal.core.business.UsuarioBusiness;
import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import br.com.fiap.myassistfinal.core.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UsuarioBusinessImpl implements UsuarioBusiness {
    @Autowired
    private UsuarioService usuarioService;

    @Override
    public UsuarioDomain cadastrarUsuario(UsuarioDomain usuarioDomain) {
        //Regra de negocio --  Validar se usuario ja existe
        return usuarioService.cadastrarUsuario(usuarioDomain);
    }

    @Override
    public void login(String usuario, String senha) {
        if (usuarioService.obterUsuarioPorUsuarioESenha(usuario, senha).getUsuario() == null) {
            throw new UnprocessableException("Usuario e senha não encontrado");
        }
    }

    @Override
    public void deletar(Long id) {
        usuarioService.deleteUser(id);
    }
}
