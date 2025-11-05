package br.com.fiap.myassistfinal.core.business.impl;

import br.com.fiap.myassistfinal.core.business.OsBusiness;
import br.com.fiap.myassistfinal.core.domain.OsDomain;
import br.com.fiap.myassistfinal.core.service.OsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OsBusinessImpl implements OsBusiness {
    @Autowired
    OsService osService;
    @Override
    public OsDomain cadastrar(OsDomain osDomain) {
        return osService.cadastrar(osDomain);
    }

    @Override
    public OsDomain consultar(Long id) {
        return osService.consultar(id);
    }

    @Override
    public List<OsDomain> consultarTodos() {
        return osService.consultarTodos();
    }

    @Override
    public OsDomain atualizar(Long id, OsDomain osDomain) {
        //Não Atualizar quando OS Finalizada
        return osService.atualizar(id, osDomain);
    }
}
