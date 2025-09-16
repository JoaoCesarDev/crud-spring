package com.joaocesar.crud_spring.model;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
@Entity
@SQLDelete(sql = "Update Curso SET status = 'Inativo' WHERE id = ?")
@SQLRestriction("status <> 'Inativo'")
public class Curso {
    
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
    @Length(max=30)
    @Pattern(regexp="Back-End|Front-End")
    @Column(length=30,nullable=false)
    private String categoria;

    @Length(max=10)
    @Column(nullable=false)
    @NotNull
    @Pattern(regexp="Ativo|Inativo")
    private String status = "Ativo";
}
