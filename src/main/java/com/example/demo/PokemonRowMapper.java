package com.example.demo;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PokemonRowMapper implements RowMapper<PokemonResponseDTO> {
    @Override
    public PokemonResponseDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        PokemonResponseDTO pokemon = new PokemonResponseDTO();
        pokemon.setId(rs.getInt("ID"));
        pokemon.setName(rs.getString("Name"));
        pokemon.setType(rs.getString("PokemonType"));
        pokemon.setRegion(rs.getString("HomeRegion"));
        pokemon.setWeight(rs.getInt("Weight"));
        pokemon.setHeight(rs.getInt("Height"));
        return pokemon;
    }
}


