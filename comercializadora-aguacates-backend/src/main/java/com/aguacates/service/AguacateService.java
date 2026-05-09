
package com.aguacates.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aguacates.model.Aguacate;
import com.aguacates.repository.AguacateRepository;

@Service
public class AguacateService {

    @Autowired
    private AguacateRepository repository;

    public List<Aguacate> listar(){
        return repository.findAll();
    }

    public Aguacate guardar(Aguacate aguacate){
        return repository.save(aguacate);
    }

    public Aguacate actualizar(Long id, Aguacate aguacate){

        Aguacate existente = repository.findById(id).orElse(null);

        existente.setNombre(aguacate.getNombre());
        existente.setTipo(aguacate.getTipo());
        existente.setPrecio(aguacate.getPrecio());
        existente.setStock(aguacate.getStock());

        return repository.save(existente);
    }

    public void eliminar(Long id){
        repository.deleteById(id);
    }
}
