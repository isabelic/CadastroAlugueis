package org.example.dao;

import org.example.model.Cliente;
import org.example.model.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {
    public void cadastrarFilme(Filme filme){
        String query = "INSERT INTO filme (titulo, genero,anoLancamento) VALUES(?,?,?) ";

        try (Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(query)){

                st.setString(1,filme.getTitulo());
                st.setString(2,filme.getGenero());
                st.setInt(3,filme.getAnoLancamento());
                st.executeUpdate();

            System.out.print("Filme cadastrado com sucesso");

        }catch (SQLException e){
            e.printStackTrace();
        }
    }


    public List<Filme> listarFilmes(){
        String query = "SELECT id,titulo,genero, anoLancamento FROM filme";
        List<Filme> filmes = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement st = conn.prepareStatement(query)){
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString ("titulo");
                String genero = rs.getString("genero");
                int anoLancamento = rs.getInt("anoLancamento");


                Filme filme = new Filme(id,titulo,genero, anoLancamento);
                filmes.add(filme);

            }

        }catch (SQLException e ){
            e.printStackTrace();
        }
        return filmes;

    }





}
