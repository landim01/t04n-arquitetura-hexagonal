package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa.PessoaJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PessoaRepositoryAdapter implements PessoaServicePort {

    private final PessoaJpaRepository repository;

    public PessoaRepositoryAdapter(PessoaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PessoaBO persist(PessoaBO pessoa) {
        // Converte de BO para Entity
        PessoaEntity entity = new PessoaEntity(
                pessoa.getId(),
                pessoa.getNomeCompleto(),
                pessoa.getCpf(),
                pessoa.getDataNascimento(),
                pessoa.getEmail(),
                pessoa.getTelefone()
        );

        // Salva no banco
        repository.save(entity);

        // Retorna o BO
        return pessoa;
    }
}