package com.aula7.gestaoalunos2026.controller;

import com.aula7.gestaoalunos2026.exceptions.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

@GetMapping("/int/{v1}")
public String testeInterno(@PathVariable("v1") String v1) {
if (v1.equals("1")) {
throw new RuntimeException("Erro interno do servidor");
}



return "ok";
}



@GetMapping("/bad/{v1}")
public String testeBadRequest(@PathVariable("v1") String v1) {
if (v1.equals("1")) {
throw new RequisicaoInvalidaException("Requisicao invalida");
}

return "ok";
}


@GetMapping("/nao/{v1}")
public String testeNaoAutorizado(@PathVariable("v1") String v1) {
if (v1.equals("1")) {
throw new AcessoNaoAutorizadoException("Acesso nao autorizado");
}

return "ok";

}
}
