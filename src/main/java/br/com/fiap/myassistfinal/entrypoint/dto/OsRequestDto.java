package br.com.fiap.myassistfinal.entrypoint.dto;

import br.com.fiap.myassistfinal.resources.repository.entity.OsEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OsRequestDto {

    @NotBlank
    private String proprietario;

    @NotBlank
    private String tipoEquipamento;

    @NotNull
    private LocalDate entradaLab;

    @NotBlank
    private String defeito;

    private LocalDate previsaoEntrega;

    @NotBlank
    private String statusConserto;

    private String observacoes;


}
