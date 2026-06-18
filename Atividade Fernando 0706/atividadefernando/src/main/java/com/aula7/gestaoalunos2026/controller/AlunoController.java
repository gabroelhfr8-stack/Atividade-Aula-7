package com.aula7.gestaoalunos2026.controller;

import com.aula7.gestaoalunos2026.model.Aluno;
import com.aula7.gestaoalunos2026.services.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

@Autowired
private AlunoService service;

@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
public Aluno buscarPorId(@PathVariable("id") String id) {
return service.buscarPorId(id);
}

@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public List<Aluno> buscarTodas() {
return service.buscarTodas();
}

@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
public Aluno criar(@RequestBody Aluno aluno) {
return service.criar(aluno);
}

@PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
public Aluno atualizar(@RequestBody Aluno aluno) {
return service.atualizar(aluno);
}

@DeleteMapping("/{id}")
public void deletar(@PathVariable("id") String id) {
service.deletar(id);
}
}
