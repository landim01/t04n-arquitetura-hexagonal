package com.fag.lucasmartins.arquitetura_software.application.services;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import org.springframework.stereotype.Service;

import java.util.UUID;
@org.springframework.stereotype.Service
public class PessoaService {

    // Aqui está a "Tomada" (Interface)
    private final PessoaServicePort servicePort;

    // O Spring vai usar este construtor para "conectar" o banco depois
    public PessoaService(PessoaServicePort servicePort) {
        this.servicePort = servicePort;
    }

    public PessoaBO criarPessoa(PessoaBO pessoa) {
        // O Service apenas orquestra: recebe a pessoa e manda o porto salvar
        return servicePort.persist(pessoa);
    }
}