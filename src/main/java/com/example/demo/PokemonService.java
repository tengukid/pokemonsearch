package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonDAO dao;

    public PokemonService(PokemonDAO dao) {
        this.dao = dao;
    }

    public List<PokemonResponseDTO> getAllPokemon() {
        return dao.findAll();
    }

    public PokemonResponseDTO getPokemonById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }
        return dao.findById(id);
    }

    public PokemonResponseDTO getPokemonByName(String name) {
        validateName(name);
        String normalized = normalizeCapitalized(name);
        return dao.findByName(normalized);
    }

    public List<PokemonResponseDTO> getPokemonByType(String type) {
        validateType(type);
        String normalized = normalizeCapitalized(type);
        return dao.findByType(normalized);
    }


    public int savePokemon(PokemonPostRequestDTO pokemon) {
        validatePokemon(pokemon);
        pokemon.setName(normalizeCapitalized(pokemon.getName()));
        pokemon.setType(normalizeCapitalized(pokemon.getType()));
        return dao.save(pokemon);
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
    }

    private void validateType(String type) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Type cannot be null or empty");
        }
    }

    private void validatePokemon(PokemonPostRequestDTO pokemon) {
        if (pokemon == null) {
            throw new IllegalArgumentException("Pokemon cannot be null");
        }
        validateName(pokemon.getName());
        validateType(pokemon.getType());
    }

    private String normalizeCapitalized(String value) {
        value = value.toLowerCase();
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }

    public PokemonPatchResponseDTO patchPokemon(int id, PokemonPatchRequestDTO patch) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }

        if (patch == null) {
            throw new IllegalArgumentException("Patch body cannot be null");
        }

        // Normalize casing if needed
        if (patch.getName() != null) {
            patch.setName(normalizeCapitalized(patch.getName()));
        }

        if (patch.getType() != null) {
            patch.setType(normalizeCapitalized(patch.getType()));
        }

        dao.patch(id, patch);

        // Return updated Pokémon
        PokemonResponseDTO updated = dao.findById(id);

        return new PokemonPatchResponseDTO(
                updated.getId(),
                updated.getName(),
                updated.getType(),
                updated.getRegion(),
                updated.getWeight(),
                updated.getHeight()
        );
    }



}
