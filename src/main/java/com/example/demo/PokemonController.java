package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }


    @PostMapping
    public ResponseEntity<PokemonResponseDTO> createPokemon(@RequestBody PokemonPostRequestDTO pokemonRequest) {

        int rowsAffected = pokemonService.savePokemon(pokemonRequest);

        PokemonResponseDTO response = new PokemonResponseDTO();
        response.setId(pokemonRequest.getId());
        response.setName(pokemonRequest.getName());
        response.setType(pokemonRequest.getType());
        response.setRegion(pokemonRequest.getRegion());
        response.setWeight(pokemonRequest.getWeight());
        response.setHeight(pokemonRequest.getHeight());

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping("/all")
    public ResponseEntity<List<PokemonResponseDTO>> getAllPokemon() {
        return ResponseEntity.ok(pokemonService.getAllPokemon());
    }


    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponseDTO> getPokemonById(@PathVariable int id) {
        PokemonResponseDTO pokemon = pokemonService.getPokemonById(id);
        return pokemon == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pokemon);
    }


    @GetMapping("/name/{name}")
    public ResponseEntity<PokemonResponseDTO> getPokemonByName(@PathVariable String name) {
        PokemonResponseDTO pokemon = pokemonService.getPokemonByName(name);
        return pokemon == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pokemon);
    }


    @GetMapping("/pokemon/type/{type}")
    public List<PokemonResponseDTO> getByType(@PathVariable String type) {
        return pokemonService.getPokemonByType(type);
    }

    @PatchMapping("/{id}")
    public PokemonPatchResponseDTO patchPokemon(
            @PathVariable int id,
            @RequestBody PokemonPatchRequestDTO patchRequest
    ) {
        return pokemonService.patchPokemon(id, patchRequest);
    }
}
