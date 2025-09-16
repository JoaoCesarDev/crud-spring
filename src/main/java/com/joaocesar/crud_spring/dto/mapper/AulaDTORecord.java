package com.joaocesar.crud_spring.dto.mapper;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AulaDTORecord(Long id, 
                            @NotBlank 
                            @NotNull 
                            @Length(min=10, max=100) 
                            String nome, 
                            @NotBlank 
                            @NotNull 
                            @Length(min=10, max=20) 
                            String enderecoUrl) {
}
