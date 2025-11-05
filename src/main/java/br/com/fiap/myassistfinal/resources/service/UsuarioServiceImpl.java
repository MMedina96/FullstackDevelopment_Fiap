package br.com.fiap.myassistfinal.resources.service;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import br.com.fiap.myassistfinal.core.service.UsuarioService;
import br.com.fiap.myassistfinal.resources.repository.UsuarioRepository;
import br.com.fiap.myassistfinal.resources.repository.entity.UsuarioEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Override
    public UsuarioDomain cadastrarUsuario(UsuarioDomain usuarioDomain) {
                return new UsuarioDomain(
                        usuarioRepository.save(new UsuarioEntity(usuarioDomain)));

    }

    @Override
    public UsuarioDomain obterUsuarioPorUsuarioESenha(String usuario, String senha) {
        return new UsuarioDomain(usuarioRepository.findByUsuarioAndSenha(usuario, senha));
    }

    @Override
    public void deleteUser(Long id) {
        usuarioRepository.delete(usuarioRepository.findById(id).orElse(new UsuarioEntity()));
    }
}
