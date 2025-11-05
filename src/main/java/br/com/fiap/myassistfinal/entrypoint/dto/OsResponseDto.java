package br.com.fiap.myassistfinal.entrypoint.dto;

import br.com.fiap.myassistfinal.core.domain.OsDomain;
import br.com.fiap.myassistfinal.resources.repository.entity.OsEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OsResponseDto {

    private Long id;
    private String proprietario;
    private String tipoEquipamento;
    private LocalDate entradaLab;
    private String defeito;
    private LocalDate previsaoEntrega;
    private String statusConserto;
    private String observacoes;

    public OsResponseDto(OsDomain osDomain){
        this.id = osDomain.getId();
        this.proprietario = osDomain.getProprietario();
        this.tipoEquipamento = osDomain.getTipoEquipamento();
        this.entradaLab = osDomain.getEntradaLab();
        this.defeito = osDomain.getDefeito();
        this.previsaoEntrega = osDomain.getPrevisaoEntrega();
        this.statusConserto = osDomain.getStatusConserto();
        this.observacoes = osDomain.getObservacoes();
    }
}
