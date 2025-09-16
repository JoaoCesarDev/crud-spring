package com.joaocesar.crud_spring.dto.mapper;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.joaocesar.crud_spring.dto.CursoDTORecord;
import com.joaocesar.crud_spring.enums.Categoria;
import com.joaocesar.crud_spring.model.Aula;
import com.joaocesar.crud_spring.model.Curso;

@Component
public class CursoMapper {

    public CursoDTORecord toDto(Curso curso) {
        if(curso == null) {
            return null;
        }
        List<AulaDTORecord> aulasDto = curso.getAulas().stream()
            .map(aula -> new AulaDTORecord(aula.getId(), aula.getNome(), aula.getEnderecoUrl()))
            .toList();
        return new CursoDTORecord(
            curso.getId(),
            curso.getNome(),
            curso.getCategoria().getValue(),
            aulasDto
        );
    }
    public Curso toEntity(CursoDTORecord cursoDTORecord) {
         if(cursoDTORecord == null) {
            return null;
        }

        Curso curso = new Curso();

        if(cursoDTORecord._id() != null) {
            curso.setId(cursoDTORecord._id());
        }

        curso.setNome(cursoDTORecord.nome());
        curso.setCategoria(obterCategoriaValue(cursoDTORecord.categoria()));

        List<Aula>aulas = cursoDTORecord.aulas().stream().map(aulaDto -> {
            Aula aula = new Aula();
            aula.setNome(aulaDto.nome());
            aula.setEnderecoUrl(aulaDto.enderecoUrl());
            aula.setCurso(curso); // Set the course for the lesson
            return aula;
        }).collect(Collectors.toList());
        
        curso.setAulas(aulas);
        
        return curso;
    }
    public Categoria obterCategoriaValue(String value) {
        if(value == null || value.isEmpty()) {
            return null;
        }

        for (Categoria categoria : Categoria.values()) {
            if (categoria.getValue().equalsIgnoreCase(value)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoria não encontrada: " + value);
    }
    
}
