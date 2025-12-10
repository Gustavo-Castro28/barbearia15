package com.barbearia;

import javax.swing.*;
import java.awt.*;

public class PanelInicio extends JPanel {

    public PanelInicio() {
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Bem-vindo ao Sistema da Barbearia", JLabel.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(20f));
        add(titulo, BorderLayout.NORTH);

        JTextArea texto = new JTextArea();
        texto.setEditable(false);
        texto.setText("Funcionalidades:\n"
                + "- Cadastrar clientes (MySQL)\n"
                + "- Cadastrar barbeiros (MySQL)\n"
                + "- Criar agendamentos (MySQL)\n\n"
                + "Observação: os dados são persistidos no banco de dados.");
        texto.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        add(texto, BorderLayout.CENTER);
    }
}
