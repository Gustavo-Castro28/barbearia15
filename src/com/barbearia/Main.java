package com.barbearia;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ex) {}

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Sistema Barbearia - Swing (MySQL)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 650);

            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Início", new PanelInicio());
            tabs.addTab("Clientes", new PanelClientes());
            tabs.addTab("Barbeiros", new PanelBarbeiros());
            tabs.addTab("Agendamentos", new PanelAgendamentos());

            frame.add(tabs, BorderLayout.CENTER);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
