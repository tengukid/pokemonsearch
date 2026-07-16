package com.example.pokemon;

import com.example.demo.Pokemon;
import com.example.demo.PokemonService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/pokemon")
public class PostPokemonController {

    private final PokemonService pokemonService;

    public PostPokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @PostMapping
    public ResponseEntity<Integer> createPokemon(@RequestBody Pokemon pokemon) {
        int rowsAffected = pokemonService.savePokemon(pokemon);
        return new ResponseEntity<>(rowsAffected, HttpStatus.CREATED);
    }
}