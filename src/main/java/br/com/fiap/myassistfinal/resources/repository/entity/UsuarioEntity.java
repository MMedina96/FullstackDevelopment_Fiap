package br.com.fiap.myassistfinal.resources.repository.entity;

import br.com.fiap.myassistfinal.core.domain.UsuarioDomain;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Usuario")
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column
    private String usuario;

    @Column
    private String senha;

    public UsuarioEntity(UsuarioDomain usuarioDomain){
        this.usuario = usuarioDomain.getUsuario();
        this.senha = usuarioDomain.getSenha();
    }
}
