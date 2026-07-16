package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Pokemon>> getAllPokemon() {
        return ResponseEntity.ok(pokemonService.getAllPokemon());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> getPokemonById(@PathVariable int id) {
        Pokemon pokemon = pokemonService.getPokemonById(id);
        return pokemon == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pokemon);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Pokemon> getPokemonByName(@PathVariable String name) {
        Pokemon pokemon = pokemonService.getPokemonByName(name);
        return pokemon == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pokemon);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<Pokemon>> getPokemonByType(@PathVariable String type) {
        List<Pokemon> pokemonList = pokemonService.getPokemonByType(type);
        return pokemonList.isEmpty()
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(pokemonList);
    }

}






