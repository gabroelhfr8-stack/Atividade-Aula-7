package com.aula7.gestaoalunos2026.services;

import com.aula7.gestaoalunos2026.model.Aluno;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AlunoService {

public Aluno buscarPorId(String id) {
Aluno a = new Aluno();
a.setId(Long.parseLong(id));

if (id.equals("1")) {
a.setNome("Gabriel");
a.setSobrenome("Henrique");
a.setEndereco("Porto Alegre 71");
a.setCpf("111.111.111-11");
a.setNumeroMatricula("2026001");
a.setCurso("Sistemas de Informacao");
a.setPeriodo("3");
} else if (id.equals("2")) {
a.setNome("Guilherme");
a.setSobrenome("dos Reis");
a.setEndereco("Porto Alegre 72");
a.setCpf("222.222.222-22");
a.setNumeroMatricula("2026002");
a.setCurso("Engenharia de Software");
a.setPeriodo("2");
} else if (id.equals("3")) {
a.setNome("Ana");
a.setSobrenome("Clara");
a.setEndereco("Porto Alegre 73");
a.setCpf("333.333.333-33");
a.setNumeroMatricula("2026003");
a.setCurso("Ciencia da Computacao");
a.setPeriodo("4");
}

return a;
}


public List<Aluno> buscarTodas() {
List<Aluno> lista = new ArrayList<>();

Aluno a1 = new Aluno();
a1.setId(1L);
a1.setNome("Gabriel");
a1.setSobrenome("Henrique");
a1.setEndereco("Porto Alegre 71");
a1.setCpf("111.111.111-11");
a1.setNumeroMatricula("2026001");
a1.setCurso("Sistemas de Informacao");
a1.setPeriodo("3");
lista.add(a1);

Aluno a2 = new Aluno();
a2.setId(2L);
a2.setNome("Guilherme");
a2.setSobrenome("dos Reis");
a2.setEndereco("Porto Alegre 72");
a2.setCpf("222.222.222-22");
a2.setNumeroMatricula("2026002");
a2.setCurso("Engenharia de Software");
a2.setPeriodo("2");
lista.add(a2);

Aluno a3 = new Aluno();
a3.setId(3L);
a3.setNome("Ana");
a3.setSobrenome("Clara");
a3.setEndereco("Porto Alegre 73");
a3.setCpf("333.333.333-33");
a3.setNumeroMatricula("2026003");
a3.setCurso("Ciencia da Computacao");
a3.setPeriodo("4");
lista.add(a3);

return lista;
}

public Aluno criar(Aluno aluno) {
return aluno;
}

public Aluno atualizar(Aluno aluno) {
return aluno;
}

public void deletar(String id) {

}
}
