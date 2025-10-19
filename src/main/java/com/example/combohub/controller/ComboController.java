package com.example.combohub.controller;

import com.example.combohub.model.Combo;
import com.example.combohub.repository.ComboRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/combos")
public class ComboController {


    private final ComboRepository comboRepository;


    public ComboController(ComboRepository comboRepository) {
        this.comboRepository = comboRepository;
    }

    @GetMapping("/getCombos")
    public List<Combo> findAll() {
        return comboRepository.findAll();
    }

    @PostMapping("/createCombos")
    public Combo save(@RequestBody Combo combo) {
        return comboRepository.save(combo);
    }


}
