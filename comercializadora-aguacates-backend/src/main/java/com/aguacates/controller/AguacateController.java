
package com.aguacates.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aguacates.model.Aguacate;
import com.aguacates.service.AguacateService;

@RestController
@RequestMapping("/aguacates")
@CrossOrigin("*")
public class AguacateController {

    @Autowired
    private AguacateService service;

    @GetMapping
    public List<Aguacate> listar(){
        return service.listar();
    }

    @PostMapping
    public Aguacate guardar(@RequestBody Aguacate aguacate){
        return service.guardar(aguacate);
    }

    @PutMapping("/{id}")
    public Aguacate actualizar(@PathVariable Long id,
                               @RequestBody Aguacate aguacate){
        return service.actualizar(id, aguacate);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
