package org.example.model;

import java.time.LocalDate;

public class AluguelDevolucao extends Aluguel{
    private String tituloFilme;
    private String clienteNome;

    public AluguelDevolucao(int idAluguel, LocalDate DataAluguel, String tituloFilme, String clienteNome ){
        super(idAluguel, DataAluguel );
        this.tituloFilme = tituloFilme;
        this.clienteNome = clienteNome;

    }



    public String getTituloFilme() {
        return tituloFilme;
    }

    public void setTituloFilme(String tituloFilme) {
        this.tituloFilme = tituloFilme;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }


}
