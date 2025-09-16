package com.joaocesar.crud_spring.dto;

import java.util.List;

public record CursoPageDTO(List<CursoDTORecord> cursos, long totalElements, int totalPages) {

}
