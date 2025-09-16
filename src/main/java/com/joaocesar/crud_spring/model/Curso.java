package com.joaocesar.crud_spring.model;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.joaocesar.crud_spring.enums.Categoria;
import com.joaocesar.crud_spring.enums.conversores.CategoriaConversor;
import com.joaocesar.crud_spring.enums.conversores.statusConversor;
import com.joaocesar.crud_spring.enums.statusEnum;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@SQLDelete(sql = "Update Curso SET status = 'Inativo' WHERE id = ?")
@SQLRestriction("status <> 'Inativo'")
public class Curso {
    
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

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public statusEnum getStatus() {
        return status;
    }

    public void setStatus(statusEnum status) {
        this.status = status;
    }

    public List<Aula> getAulas() {
        return aulas;
    }

    public void setAulas(List<Aula> aulas) {
        this.aulas = aulas;
    }

    @Id
    @JsonProperty("_id")
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @NotBlank
    @NotNull
    @Length(min=3,max=50)
    @Column(length=50,nullable=false)
    private String nome;

    @NotNull
    @Column(length=30,nullable=false)
    @Convert(converter = CategoriaConversor.class)
    private Categoria categoria;

    @Column(length=10,nullable=false)
    @NotNull
    @Convert(converter = statusConversor.class)
    private statusEnum status = statusEnum.ATIVO;

    @NotNull
    @NotEmpty
    @Valid
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Aula> aulas = new ArrayList<>();

    public Curso() {
    }
}
