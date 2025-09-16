package com.joaocesar.crud_spring.model;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Aula {

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEnderecoUrl() {
        return enderecoUrl;
    }

    public void setEnderecoUrl(String enderecoUrl) {
        this.enderecoUrl = enderecoUrl;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @NotBlank
    @NotNull
    @Length(min=10,max=100)
    @Column(length=100,nullable=false)
    private String nome;

    @NotBlank
    @NotNull
    @Length(min=10,max=20)
    @Column(length=20,nullable=false)
    private String enderecoUrl;

    @ManyToOne(fetch= FetchType.LAZY, optional=false)
    @JoinColumn(name = "curso_id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Curso curso;

    public Aula() {
    }
}
