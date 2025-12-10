package com.barbearia;

public class Barbeiro {
    private int id;
    private String nome;

    public Barbeiro() {}

    public Barbeiro(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Barbeiro(String nome) {
        this.nome = nome;
    }

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getNome(){ return nome; }
    public void setNome(String nome){ this.nome = nome; }

    @Override
    public String toString() {
        if (id > 0) return id + " - " + nome;
        return nome;
    }
}
