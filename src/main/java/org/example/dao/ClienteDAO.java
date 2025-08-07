package org.example.dao;

import com.mysql.cj.jdbc.ConnectionWrapper;
import com.mysql.cj.protocol.Resultset;
import org.example.model.Cliente;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    public void cadastrar(Cliente cliente){
        String query = "INSERT INTO cliente (nome,email) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
        PreparedStatement st = conn.prepareStatement(query)){

            st.setString(1,cliente.getNome());
            st.setString(2,cliente.getEmail());
            st.executeUpdate();

                System.out.print("Cliente cadastrado com sucesso");

        }catch (SQLException e){
            e.printStackTrace();
        }

    }


    public List<Cliente> listarCLientes(){
        String query = "SELECT id,nome,email FROM cliente";

        List<Cliente> clientes = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
            PreparedStatement st = conn.prepareStatement(query);
            ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome =  rs.getString("nome");
                    String email = rs.getString("email");

                    Cliente cliente =  new Cliente (id,nome,email);
                    clientes.add(cliente);
            }

        }catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }



}
