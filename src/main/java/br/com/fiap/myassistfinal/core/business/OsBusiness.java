package br.com.fiap.myassistfinal.core.business;

import br.com.fiap.myassistfinal.core.domain.OsDomain;

import java.util.List;

public interface OsBusiness {
    public OsDomain cadastrar(OsDomain osDomain);

    public OsDomain consultar(Long id);

    public List<OsDomain> consultarTodos();

    public OsDomain atualizar(Long id, OsDomain osDomain);
}
