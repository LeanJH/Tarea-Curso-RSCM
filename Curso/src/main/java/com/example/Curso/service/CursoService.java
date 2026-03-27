package com.example.Curso.service;

import com.example.Curso.model.Curso;
import com.example.Curso.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    public List<Curso> listarCursos() {
        return repository.obtenerTodos();
    }

    public Curso crearCurso(Curso curso) {
        return repository.guardar(curso);
    }

    public Curso obtenerCurso(Long id) {
        return repository.buscarPorId(id);
    }

    public Curso actualizarCurso(Long id, Curso nuevoCurso) {
        Curso existente = repository.buscarPorId(id);

        if (existente != null) {
            existente.setNombre(nuevoCurso.getNombre());
            existente.setDuracionSemanas(nuevoCurso.getDuracionSemanas());
            existente.setProfesor(nuevoCurso.getProfesor());
        }

        return existente;
    }

    public void eliminarCurso(Long id) {
        repository.eliminar(id);
    }
}