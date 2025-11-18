package com.example.pescadito.service;

import com.example.pescadito.model.Combinado;
import com.example.pescadito.repository.CombinadoRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CombinadoService {
    private final CombinadoRepository combinadoRepository;

    public CombinadoService(CombinadoRepository combinadoRepository){
        this.combinadoRepository = combinadoRepository;
    }

    // 1. Listar t
    public List<Combinado> listarTodas(){
        return combinadoRepository.findAll();
    }

    // 2. Obtener Combinado p
    public Optional<Combinado> buscarPorId(Integer id){
        return combinadoRepository.findById(id);
    }

    // 3. Crear Combinado
    public Combinado crearCombinado(Combinado combinado){
        return combinadoRepository.save(combinado);
    }

    // 4. Actualizar Combinado
    public Combinado actualizarCombinado(Integer id, Combinado combinado){
        combinado.setId(id);
        return combinadoRepository.save(combinado);
    }

    // 5. Eliminamos Combinado
    public void eliminarCombinado(Integer id){
        combinadoRepository.deleteById(id);
    }

    // 6.Buscar por disponibilidad
    public Optional<Combinado> buscarPordisponibilidad(Integer Disponibilidad){
        return combinadoRepository.findById(Disponibilidad);
    }

}


