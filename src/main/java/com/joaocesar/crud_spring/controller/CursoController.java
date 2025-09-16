package com.joaocesar.crud_spring.controller;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.joaocesar.crud_spring.dto.CursoDTORecord;
import com.joaocesar.crud_spring.dto.CursoPageDTO;
import com.joaocesar.crud_spring.service.CursoService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


@Validated
@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        
        this.cursoService = cursoService;
    }

    @GetMapping()
    public CursoPageDTO list(@RequestParam(defaultValue="0") @PositiveOrZero int page, 
                             @RequestParam(defaultValue="10") @Positive @Max(100) int pageSize){

        return cursoService.list(page, pageSize);
    }

    @PostMapping()
    @ResponseStatus(code = HttpStatus.CREATED)
    public CursoDTORecord save(@RequestBody @Valid @NotNull CursoDTORecord cursoDTORecord) {
        
      return cursoService.save(cursoDTORecord);
      
    }
    
    @GetMapping("/{id}")
    public CursoDTORecord findById(@PathVariable @NotNull @Positive Long id){
      
      return cursoService.findById(id);
      
    }
    
    @PutMapping("/{id}")
    public CursoDTORecord update(@PathVariable @NotNull @Positive Long id,@RequestBody @Valid CursoDTORecord cursoDTORecord){

        return cursoService.update(id, cursoDTORecord);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @NotNull @Positive Long id){

        cursoService.delete(id);

    }
}
