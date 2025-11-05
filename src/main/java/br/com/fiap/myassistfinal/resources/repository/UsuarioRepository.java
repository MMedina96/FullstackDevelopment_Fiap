package br.com.fiap.myassistfinal.resources.repository;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import br.com.fiap.myassistfinal.resources.repository.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

    UsuarioEntity findByUsuarioAndSenha(String usuario, String senha);
}
