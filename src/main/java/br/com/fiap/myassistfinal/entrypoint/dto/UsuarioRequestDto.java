package br.com.fiap.myassistfinal.entrypoint.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioRequestDto {

    @NotNull
    @Size(min = 3, max = 20)
    private String usuario;

    @NotNull
    @Size(min = 6, max = 20)
    private String senha;
}
