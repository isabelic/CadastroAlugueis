package org.example.dao;
import org.example.model.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {
     public void cadastrarAluguel(Aluguel aluguel){
         String query = "INSERT INTO aluguel (cliente_id, filme_id, dataAluguel) VALUES(?,?,?)";

         try(Connection conn = Conexao.conectar();
             PreparedStatement st = conn.prepareStatement(query)){

             st.setInt(1,aluguel.getClienteId());
             st.setInt(2,aluguel.getFilmeId());
             st.setDate(3, Date.valueOf(aluguel.getAluguel()));
             st.executeUpdate();

                System.out.println("Filme cadastrado com sucesso!");
         }catch (SQLException e){
             e.printStackTrace();
         }
     }


     public List<AluguelDevolucao> listarAlugueisDevolucoes(){
         String query = """
                 SELECT 		 a.id AS id 
                                 , f.titulo AS tituloFilme 
                                 , cs.nome AS nomeCliente 
                                 , a.dataAluguel 
                             FROM aluguel a   
                             LEFT JOIN filme  f  
                             ON a.filme_id = f.id 
                             LEFT JOIN cliente cs 
                             ON a.cliente_id = a.id 
                             WHERE dataDevolucao IS NULL;""";

         List<AluguelDevolucao> devolucoesPendentes = new ArrayList<>();

         try ( Connection conn = Conexao.conectar();
         PreparedStatement st = conn.prepareStatement(query)){
             ResultSet rs = st.executeQuery();


             while(rs.next()){
                 int id = rs.getInt("id");
                 String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");
                LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();


                AluguelDevolucao devolucao  = new AluguelDevolucao(id, dataAluguel, nomeCliente,tituloFilme);
                 devolucoesPendentes.add(devolucao);
             }
         }catch (SQLException e){
             e.printStackTrace();
         }
         return devolucoesPendentes;
     }

     public void registroDevo(int id){
         String query = "UPDATE aluguel SET dataDevolucao = ?  WHERE id = ? ";

         try (Connection conn = Conexao.conectar();
         PreparedStatement st = conn.prepareStatement(query)){

             st.setDate(1,Date.valueOf(LocalDate.now()));
             st.setInt(2,id);
             st.executeUpdate();


         }catch (SQLException e){
             e.printStackTrace();
         }
     }


     public List<ListarTodosAlugueis> ListarTodosAlugueis(){

         String query = """
                 SELECT 		 a.id AS id 
                                 , f.titulo AS tituloFilme 
                                 , cs.nome AS nomeCliente 
                                 , a.dataAluguel 
                             FROM aluguel a   
                             LEFT JOIN filme  f  
                             ON a.filme_id = f.id 
                             LEFT JOIN cliente cs 
                             ON a.cliente_id = a.id 
               """;
            List<ListarTodosAlugueis> alugueis = new ArrayList<>();
            try(Connection conn = Conexao.conectar();
            PreparedStatement st = conn.prepareStatement(query)){

                ResultSet rs = st.executeQuery();


                while(rs.next()){
                    int id = rs.getInt("id");
                    String tituloFilme = rs.getString("tituloFilme");
                    String clienteNome = rs.getString("clienteNome");
                    LocalDate dataAluguel = rs.getDate("dataAluguel").toLocalDate();



                    ListarTodosAlugueis alu =  new ListarTodosAlugueis (id, tituloFilme, clienteNome, dataAluguel);
                    alugueis.add(alu);



                }
            }catch (SQLException e){
                e.printStackTrace();
            }
     return alugueis;

    }

}
