package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import com.fag.lucasmartins.arquitetura_software.application.services.PessoaService;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PessoaBO> criarPessoa(@RequestBody PessoaBO pessoa) {
        // Como o PessoaBO já tem as validações no construtor/estado,
        // se os dados vierem errados, o Spring vai lançar a DomainException
        // que você configurou.

        // Aqui, para simplificar o teste, vamos garantir que o ID seja gerado
        // se não vier no JSON:
        PessoaBO novaPessoa = new PessoaBO(
                UUID.randomUUID(),
                pessoa.getNomeCompleto(),
                pessoa.getCpf(),
                pessoa.getDataNascimento(),
                pessoa.getEmail(),
                pessoa.getTelefone()
        );

        PessoaBO salvo = service.criarPessoa(novaPessoa);

        return ResponseEntity.ok(salvo);
    }
}