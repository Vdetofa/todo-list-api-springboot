package com.example.todolist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TarefaModel {
    static int contadorGlobal=0;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String descricao;
    private boolean concluida;

    public TarefaModel() {
    }

    public TarefaModel(String descricao){
        this.descricao = descricao;
        this.concluida = false;
    }

    public int getId(){return id;}
    public String getDescricao(){return descricao;}
    public boolean isConcluida(){return concluida;}


    public void concluir() {
        this.concluida = true;
    }

}

