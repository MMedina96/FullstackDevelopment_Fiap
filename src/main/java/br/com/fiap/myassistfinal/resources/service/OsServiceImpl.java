package br.com.fiap.myassistfinal.resources.service;

import br.com.fiap.myassistfinal.commom.exceptions.NotFoundException;
import br.com.fiap.myassistfinal.core.domain.OsDomain;
import br.com.fiap.myassistfinal.core.service.OsService;
import br.com.fiap.myassistfinal.resources.repository.OsRepository;
import br.com.fiap.myassistfinal.resources.repository.entity.OsEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OsServiceImpl implements OsService {
    @Autowired
    private OsRepository osRepository;
    @Override
    public OsDomain cadastrar(OsDomain osDomain) {
        return new OsDomain(osRepository.save(new OsEntity(osDomain)));
    }

    @Override
    public OsDomain consultar(Long id) {
        return new OsDomain(osRepository.findById(id).orElse(null));
    }

    @Override
    public List<OsDomain> consultarTodos() {
        List<OsDomain> listaDeOs = new ArrayList<>();

        osRepository.findAll().forEach(osEntity -> {
            listaDeOs.add(new OsDomain(osEntity));
        });
        return listaDeOs;
    }

    @Override
    public OsDomain atualizar(Long id, OsDomain osDomain) {

        OsEntity entityUpdate = osRepository.findById(id).orElseThrow(() -> new NotFoundException("Os Não Cadastrada"));

        entityUpdate.setProprietario(osDomain.getProprietario());
        entityUpdate.setTipoEquipamento(osDomain.getTipoEquipamento());
        entityUpdate.setEntradaLab(osDomain.getEntradaLab());
        entityUpdate.setDefeito(osDomain.getDefeito());
        entityUpdate.setPrevisaoEntrega(osDomain.getPrevisaoEntrega());
        entityUpdate.setStatusConserto(osDomain.getStatusConserto());
        entityUpdate.setObservacoes(osDomain.getObservacoes());


        return new OsDomain(osRepository.save(entityUpdate));

    }
}
