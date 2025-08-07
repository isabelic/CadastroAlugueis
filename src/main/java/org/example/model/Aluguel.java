package org.example.model;

import java.time.LocalDate;
import java.util.Date;

public class Aluguel {
     private int id;
     private int clienteId;
     private int filmeId;

     private LocalDate aluguel;
     private LocalDate devolucao;


     public Aluguel(int id, int clienteId , int filmeId, LocalDate aluguel, LocalDate devolucao){
         this.id = id;
         this.clienteId = clienteId;
         this.filmeId = filmeId;
         this.aluguel = aluguel;
         this.devolucao = devolucao;
     }

    public Aluguel(int clienteId , int filmeId, LocalDate aluguel, LocalDate devolucao){
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.aluguel = aluguel;
        this.devolucao = devolucao;
    }

    public Aluguel(int idAluguel, LocalDate aluguel){
         this.id = idAluguel;
         this.aluguel = aluguel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(int filmeId) {
        this.filmeId = filmeId;
    }

    public LocalDate getAluguel() {
        return aluguel;
    }

    public void setAluguel(LocalDate aluguel) {
        this.aluguel = aluguel;
    }

    public LocalDate getDevolucao() {
        return devolucao;
    }

    public void setDevolucao(LocalDate devolucao) {
        this.devolucao = devolucao;
    }

}
