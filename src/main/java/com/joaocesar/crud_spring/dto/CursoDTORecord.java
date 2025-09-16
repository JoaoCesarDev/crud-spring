package com.joaocesar.crud_spring.dto;

import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.joaocesar.crud_spring.dto.mapper.AulaDTORecord;
import com.joaocesar.crud_spring.enums.Categoria;
import com.joaocesar.crud_spring.enums.validation.ValueOfEnum;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CursoDTORecord(Long _id,
                            @NotBlank
                            @NotNull
                            @Length(min=5,max=50)
                            String nome,
                            @NotNull
                            @Length(max=10)
                            @ValueOfEnum(enumClass = Categoria.class)
                            String categoria,
                            @NotNull
                            @NotEmpty
                            @Valid
                            List<AulaDTORecord> aulas
                             ) {

   


}
