package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class PessoaBO {

    private UUID id;
    private String nomeCompleto;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;

        validarEstado();
    }

    private void validarEstado() {
        // 1. Validação de Maioridade (mínimo 18 anos)
        if (dataNascimento == null || ChronoUnit.YEARS.between(dataNascimento, LocalDate.now()) < 18) {
            throw new DomainException("O cliente deve ter no mínimo 18 anos.");
        }

        if (cpf == null || cpf.length() != 11){
            throw new DomainException("O cpf cadastrado deve ter 11 caracteres");
        }

        if (telefone == null || telefone.length() != 11){
            throw new DomainException("O telefone cadastrado deve ter 11 caracteres");
        }

        if(email == null || !email.contains("@")){
            throw new DomainException("O email deve conter @ para ser válido");
        }
    }

    public UUID getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}