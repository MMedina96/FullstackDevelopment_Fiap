package br.com.fiap.myassistfinal.core.business;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;

public interface UsuarioBusiness {
    public UsuarioDomain cadastrarUsuario(UsuarioDomain usuarioDomain);
    public void login(String usuario, String senha);

    public void deletar(Long id);
}
