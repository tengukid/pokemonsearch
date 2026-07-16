package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonDao dao;

    public PokemonService(PokemonDao dao) {
        this.dao = dao;
    }

    public List<Pokemon> getAllPokemon() {
        return dao.findAll();
    }

    public Pokemon getPokemonById(int id) {
        return dao.findById(id);
    }

    public Pokemon getPokemonByName(String name) {
        return dao.findByName(name);
    }

    public List<Pokemon> getPokemonByType(String type) {
        return dao.findByType(type);
    }

    public int savePokemon(Pokemon pokemon) {
        return dao.save(pokemon);
    }
}


