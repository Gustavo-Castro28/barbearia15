package com.barbearia;

import com.barbearia.dao.BarbeiroDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelBarbeiros extends JPanel {

    private JTextField txtNome;
    private JTable tabela;
    private DefaultTableModel tableModel;

    private final BarbeiroDAO barbeiroDAO = new BarbeiroDAO();

    public PanelBarbeiros() {

        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(5,5,5,5);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Nome:"), c);

        c.gridx = 1;
        txtNome = new JTextField(20);
        form.add(txtNome, c);

        c.gridx = 0; c.gridy = 1; c.gridwidth = 2;
        JButton btnAdd = new JButton("Cadastrar Barbeiro");
        form.add(btnAdd, c);

        add(form, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"ID","Nome"}, 0) {
            @Override public boolean isCellEditable(int row, int column){ return false; }
        };
        tabela = new JTable(tableModel);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        carregarTabela();

        btnAdd.addActionListener(e -> {
            String n = txtNome.getText().trim();

            if(n.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Barbeiro b = new Barbeiro(n);
            barbeiroDAO.inserir(b);
            carregarTabela();

            txtNome.setText("");
        });
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<Barbeiro> lista = barbeiroDAO.listar();
        for (Barbeiro b : lista) {
            tableModel.addRow(new Object[]{ b.getId(), b.getNome() });
        }
    }
}
