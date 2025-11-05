package br.com.fiap.myassistfinal.core.domain;

import br.com.fiap.myassistfinal.entrypoint.dto.OsRequestDto;
import br.com.fiap.myassistfinal.resources.repository.entity.OsEntity;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OsDomain {

    private Long id;
    private String proprietario;
    private String tipoEquipamento;
    private LocalDate entradaLab;
    private String defeito;
    private LocalDate previsaoEntrega;
    private String statusConserto;
    private String observacoes;

    public OsDomain (OsEntity osEntity){
        this.id = osEntity.getId();
        this.proprietario = osEntity.getProprietario();
        this.tipoEquipamento = osEntity.getTipoEquipamento();
        this.entradaLab = osEntity.getEntradaLab();
        this.defeito = osEntity.getDefeito();
        this.previsaoEntrega = osEntity.getPrevisaoEntrega();
        this.statusConserto = osEntity.getStatusConserto();
        this.observacoes = osEntity.getObservacoes();
    }

    public OsDomain (OsRequestDto osRequest){
        this.proprietario = osRequest.getProprietario();
        this.tipoEquipamento = osRequest.getTipoEquipamento();
        this.entradaLab = osRequest.getEntradaLab();
        this.defeito = osRequest.getDefeito();
        this.previsaoEntrega = osRequest.getPrevisaoEntrega();
        this.statusConserto = osRequest.getStatusConserto();
        this.observacoes = osRequest.getObservacoes();
    }




}
