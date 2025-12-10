package com.barbearia;

import com.barbearia.dao.ClienteDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelClientes extends JPanel {

    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTable tabela;
    private DefaultTableModel tableModel;

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public PanelClientes() {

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

        c.gridx = 0; c.gridy = 1;
        form.add(new JLabel("Telefone:"), c);

        c.gridx = 1;
        txtTelefone = new JTextField(14);
        form.add(txtTelefone, c);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 2;
        JButton btnAdd = new JButton("Cadastrar Cliente");
        form.add(btnAdd, c);

        add(form, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"ID","Nome","Telefone"}, 0) {
            @Override public boolean isCellEditable(int row, int column){ return false; }
        };
        tabela = new JTable(tableModel);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        carregarTabela();

        btnAdd.addActionListener(e -> {
            String n = txtNome.getText().trim();
            String t = txtTelefone.getText().trim();

            if(n.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome é obrigatório.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cli = new Cliente(n, t);
            clienteDAO.inserir(cli);
            carregarTabela();

            txtNome.setText("");
            txtTelefone.setText("");
        });
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<Cliente> lista = clienteDAO.listar();
        for (Cliente c : lista) {
            tableModel.addRow(new Object[]{ c.getId(), c.getNome(), c.getTelefone() });
        }
    }
}
