package br.com.fiap.myassistfinal.resources.repository.entity;

import br.com.fiap.myassistfinal.core.domain.OsDomain;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "Ordem de Servico")
@AllArgsConstructor
@NoArgsConstructor
public class OsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column
    private String proprietario;

    @Column
    private String tipoEquipamento;

    @Column
    private LocalDate entradaLab;

    @Column
    private String defeito;

    @Column
    private LocalDate previsaoEntrega;

    @Column
    private String statusConserto;

    @Column
    private String observacoes;


    public OsEntity(OsDomain osDomain) {
        this.proprietario = osDomain.getProprietario();
        this.tipoEquipamento = osDomain.getTipoEquipamento();
        this.entradaLab = osDomain.getEntradaLab();
        this.defeito = osDomain.getDefeito();
        this.previsaoEntrega = osDomain.getPrevisaoEntrega();
        this.statusConserto = osDomain.getStatusConserto();
        this.observacoes = osDomain.getObservacoes();
    }
}
