package org.example.model;

import java.time.LocalDate;

public class ListarTodosAlugueis extends Aluguel {

        private String tituloFilme;
        private String clienteNome;


    public ListarTodosAlugueis(int idAluguel, String tituloFilme , String clienteNome, LocalDate DataAluguel){
        super(idAluguel, DataAluguel );
        this.clienteNome = clienteNome;
        this.tituloFilme = tituloFilme;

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


