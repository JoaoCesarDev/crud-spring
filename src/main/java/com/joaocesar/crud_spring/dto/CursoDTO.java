package com.joaocesar.crud_spring.dto;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CursoDTO {

    private Long _id;

    @NotBlank
    @NotNull
    @Length(min=3,max=50)
    private String nome;

    @NotNull
    @Length(max=30)
    @Pattern(regexp="Back-End|Front-End")
    private String categoria;

    @Length(max=10)
    @NotNull
    @Pattern(regexp="Ativo|Inativo")
    private String status = "Ativo";

    public Long getId() {
        return _id;
    }

    public void setId(Long _id) {
        this._id = _id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
