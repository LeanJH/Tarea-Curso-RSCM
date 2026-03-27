package com.example.Curso.repository;

import com.example.Curso.model.Curso;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CursoRepository {

    private List<Curso> listaCursos = new ArrayList<>();

    public List<Curso> obtenerTodos() {
        return listaCursos;
    }

    public Curso guardar(Curso curso) {
        listaCursos.add(curso);
        return curso;
    }

    public Curso buscarPorId(Long id) {
        for (Curso c : listaCursos) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public void eliminar(Long id) {
        listaCursos.removeIf(c -> c.getId().equals(id));
    }
}