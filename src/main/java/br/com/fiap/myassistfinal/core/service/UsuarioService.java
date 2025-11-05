package br.com.fiap.myassistfinal.core.service;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;

public interface UsuarioService {
    UsuarioDomain cadastrarUsuario(UsuarioDomain usuarioDomain);

    UsuarioDomain obterUsuarioPorUsuarioESenha(String usuario, String senha);
    public void deleteUser(Long id);
}
