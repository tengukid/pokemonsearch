package com.example.demo;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

@Repository
public class PokemonDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Pokemon> findAll() {
        String sql = "SELECT * FROM Pokemon";
        return jdbcTemplate.query(sql, new PokemonRowMapper());
    }

    public Pokemon findById(int id) {
        String sql = "SELECT * FROM Pokemon WHERE ID = ?";
        return jdbcTemplate.queryForObject(sql, new PokemonRowMapper(), id);
    }

    public Pokemon findByName(String name) {
        String sql = "SELECT * FROM Pokemon WHERE NAME = ?";
        List<Pokemon> results = jdbcTemplate.query(sql, new PokemonRowMapper(), name);
        return results.isEmpty() ? null : results.get(0);
    }

    public List<Pokemon> findByType(String type) {
        String sql = "SELECT * FROM Pokemon WHERE PokemonType LIKE ?";
        return jdbcTemplate.query(sql, new PokemonRowMapper(), "%" + type + "%");
    }

    public int save(Pokemon pokemon) {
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
