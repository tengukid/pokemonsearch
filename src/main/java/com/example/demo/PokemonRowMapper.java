package com.example.demo;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PokemonRowMapper implements RowMapper<Pokemon> {
    @Override
    public Pokemon mapRow(ResultSet rs, int rowNum) throws SQLException {
        Pokemon pokemon = new Pokemon();
        pokemon.setId(rs.getInt("ID"));
        pokemon.setName(rs.getString("Name"));
        pokemon.setType(rs.getString("PokemonType"));
        pokemon.setRegion(rs.getString("HomeRegion"));
        pokemon.setWeight(rs.getInt("Weight"));
        pokemon.setHeight(rs.getInt("Height"));
        return pokemon;
    }
}


