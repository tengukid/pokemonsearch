package com.example.demo;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

@Repository
public class PokemonDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<PokemonResponseDTO> findAll() {
        String sql = "SELECT * FROM Pokemon";
        return jdbcTemplate.query(sql, new PokemonRowMapper());
    }

    public PokemonResponseDTO findById(int id) {
        String sql = "SELECT * FROM Pokemon WHERE ID = ?";
        return jdbcTemplate.queryForObject(sql, new PokemonRowMapper(), id);
    }

    public PokemonResponseDTO findByName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        String normalized = name.toUpperCase();


        String sql = "SELECT * FROM Pokemon WHERE NAME = ?";
        List<PokemonResponseDTO> results = jdbcTemplate.query(sql, new PokemonRowMapper(), normalized);
        return results.isEmpty() ? null : results.get(0);
    }

    public List<PokemonResponseDTO> findByType(String type) {
        String sql = "SELECT * FROM Pokemon WHERE PokemonType LIKE ?";
        return jdbcTemplate.query(sql, new PokemonRowMapper(), "%" + type + "%");
    }


    public int save(PokemonPostRequestDTO pokemon) {
        String sql = "INSERT INTO Pokemon (ID, Name, PokemonType, HomeRegion, Weight, Height) VALUES (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                pokemon.getId(),
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getRegion(),
                pokemon.getWeight(),
                pokemon.getHeight()
        );
    }
}
