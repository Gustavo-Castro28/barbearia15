package com.barbearia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Agendamento {

    private int id;
    private Cliente cliente;
    private Barbeiro barbeiro;
    private LocalDateTime horario;

    private static final DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Agendamento() {}

    public Agendamento(int id, Cliente cliente, Barbeiro barbeiro, LocalDateTime horario) {
        this.id = id;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.horario = horario;
    }

    public Agendamento(Cliente cliente, Barbeiro barbeiro, LocalDateTime horario) {
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.horario = horario;
    }

    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public Cliente getCliente(){ return cliente; }
    public void setCliente(Cliente cliente){ this.cliente = cliente; }

    public Barbeiro getBarbeiro(){ return barbeiro; }
    public void setBarbeiro(Barbeiro barbeiro){ this.barbeiro = barbeiro; }

    public LocalDateTime getHorario(){ return horario; }
    public void setHorario(LocalDateTime horario){ this.horario = horario; }

    @Override
    public String toString() {
        if (horario != null) return id + " | " + cliente.getNome() + " | " +
               barbeiro.getNome() + " | " + horario.format(fmt);
        return id + " | " + cliente.getNome() + " | " + barbeiro.getNome();
    }
}
