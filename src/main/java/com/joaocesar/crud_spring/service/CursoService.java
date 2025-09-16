package com.joaocesar.crud_spring.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import com.joaocesar.crud_spring.dto.CursoDTORecord;
import com.joaocesar.crud_spring.dto.CursoPageDTO;
import com.joaocesar.crud_spring.dto.mapper.CursoMapper;
import com.joaocesar.crud_spring.exception.RecordNotFoundException;
import com.joaocesar.crud_spring.model.Curso;
import com.joaocesar.crud_spring.repository.CursoRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Validated
@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;
    
    public CursoService(CursoRepository cursoRepository, CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }

    public CursoPageDTO list(int pageNumber, int size){
        // Convert the list of Curso entities to a list of CursoDTORecord
        // using the CursoMapper
        Page<Curso> page = cursoRepository.findAll(PageRequest.of(pageNumber, size));
        List<CursoDTORecord> cursos = page.get().map(cursoMapper::toDto).collect(Collectors.toList());
        return new CursoPageDTO(cursos, page.getTotalElements(), page.getTotalPages());
    }

    public CursoDTORecord findById(@NotNull @Positive Long id){
      
      return cursoRepository.findById(id).map(cursoMapper::toDto)
                                         .orElseThrow(() -> new RecordNotFoundException(id));
      
    }

    public CursoDTORecord save(@Valid @NotNull CursoDTORecord cursoDTORecord) {
        
      return cursoMapper.toDto(cursoRepository.save(cursoMapper.toEntity(cursoDTORecord)));
      
    }

    public CursoDTORecord update(@NotNull @Positive Long id, @Valid @NotNull CursoDTORecord cursoDTORecord){

        return cursoRepository.findById(id)
        .map(recordFound -> {
            Curso curso = cursoMapper.toEntity(cursoDTORecord);
            recordFound.setNome(cursoDTORecord.nome());
            recordFound.setCategoria(cursoMapper.obterCategoriaValue(cursoDTORecord.categoria()));
            recordFound.getAulas().clear();
            curso.getAulas().forEach(recordFound.getAulas()::add);
            return cursoMapper.toDto(cursoRepository.save(recordFound));
        })                    .orElseThrow(() -> new RecordNotFoundException(id));
    }

    public void delete(@NotNull @Positive Long id){

        cursoRepository.delete(cursoRepository.findById(id).orElseThrow(() -> new RecordNotFoundException(id)));
      
    }

}
