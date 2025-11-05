package br.com.fiap.myassistfinal.resources.repository;

import br.com.fiap.myassistfinal.resources.repository.entity.OsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OsRepository extends JpaRepository<OsEntity, Long> {
}
