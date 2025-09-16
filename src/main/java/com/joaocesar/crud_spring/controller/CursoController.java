package com.joaocesar.crud_spring.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.joaocesar.crud_spring.model.Curso;
import com.joaocesar.crud_spring.repository.CursoRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;


@Validated
@RestController
@RequestMapping("/api/cursos")
@AllArgsConstructor
public class CursoController {
    
    private final CursoRepository cursoRepository;

    @GetMapping()
    public List<Curso> list(){
      
        return cursoRepository.findAll();
    }

    @PostMapping()
    @ResponseStatus(code = HttpStatus.CREATED)
    public Curso save(@RequestBody @Valid Curso curso) {
        
      return cursoRepository.save(curso);
      
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Curso> findById(@PathVariable @NotNull @Positive Long id){
      
      return cursoRepository.findById(id)
      .map(recordFound -> ResponseEntity.ok().body(recordFound))
      .orElse(ResponseEntity.notFound().build()); 
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Curso> update(@PathVariable @NotNull @Positive Long id,@RequestBody @Valid Curso curso){
        return cursoRepository.findById(id)
               .map(recordFound ->{recordFound.setNome(curso.getNome());
                                   recordFound.setCategoria(curso.getCategoria());
                                   Curso updatedCurso = cursoRepository.save(recordFound);
                                   return ResponseEntity.ok().body(updatedCurso);})
                                   .orElse(ResponseEntity.notFound().build()); 
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotNull @Positive Long id){

        return cursoRepository.findById(id).map(recordFound ->{cursoRepository.deleteById(recordFound.getId());
                                                                return ResponseEntity.noContent().<Void>build();})
                                                                       .orElse(ResponseEntity.notFound().build()); 
      
    }
}
