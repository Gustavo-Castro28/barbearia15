package com.barbearia;

import com.barbearia.dao.AgendamentoDAO;
import com.barbearia.dao.ClienteDAO;
import com.barbearia.dao.BarbeiroDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelAgendamentos extends JPanel {

    private DefaultTableModel tableModel;
    private JTable tabela;

    private JComboBox<Cliente> cbClientes;
    private JComboBox<Barbeiro> cbBarbeiros;
    private JTextField txtHorario;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final BarbeiroDAO barbeiroDAO = new BarbeiroDAO();
    private final AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public PanelAgendamentos() {
        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);
        c.fill = GridBagConstraints.HORIZONTAL;

        cbClientes = new JComboBox<>();
        cbBarbeiros = new JComboBox<>();
        txtHorario = new JTextField(16);

        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Cliente:"), c);
        c.gridx = 1;
        form.add(cbClientes, c);

        c.gridx = 0; c.gridy = 1;
        form.add(new JLabel("Barbeiro:"), c);
        c.gridx = 1;
        form.add(cbBarbeiros, c);

        c.gridx = 0; c.gridy = 2;
        form.add(new JLabel("Horário (yyyy-MM-dd HH:mm):"), c);
        c.gridx = 1;
        form.add(txtHorario, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        JButton btnAgendar = new JButton("Agendar");
        form.add(btnAgendar, c);

        c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
        JButton btnAtualizar = new JButton("Atualizar Listas");
        form.add(btnAtualizar, c);

        add(form, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"ID","Horario","Cliente","Barbeiro"}, 0) {
            @Override public boolean isCellEditable(int row, int column){ return false; }
        };
        tabela = new JTable(tableModel);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        carregarCombos();
        carregarTabela();

        btnAgendar.addActionListener(e -> {
            Cliente cli = (Cliente) cbClientes.getSelectedItem();
            Barbeiro bar = (Barbeiro) cbBarbeiros.getSelectedItem();
            String h = txtHorario.getText().trim();

            if(cli == null || bar == null || h.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDateTime dt;
            try {
                dt = LocalDateTime.parse(h, fmt);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Formato inválido! Use yyyy-MM-dd HH:mm", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            List<Agendamento> existentes = agendamentoDAO.listar();
            boolean conflito = existentes.stream()
                    .anyMatch(a -> a.getBarbeiro().getId() == bar.getId() && a.getHorario().equals(dt));

            if (conflito) {
                JOptionPane.showMessageDialog(this, "Esse barbeiro já tem horário nesse momento!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Agendamento ag = new Agendamento(cli, bar, dt);
            agendamentoDAO.inserir(ag);
            carregarTabela();
            txtHorario.setText("");
            JOptionPane.showMessageDialog(this, "Agendamento salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        });

        btnAtualizar.addActionListener(e -> {
            carregarCombos();
            JOptionPane.showMessageDialog(this, "Listas atualizadas com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void carregarCombos() {
        cbClientes.removeAllItems();
        for (Cliente c : clienteDAO.listar()) cbClientes.addItem(c);
        if (cbClientes.getItemCount() > 0) cbClientes.setSelectedIndex(0);

        cbBarbeiros.removeAllItems();
        for (Barbeiro b : barbeiroDAO.listar()) cbBarbeiros.addItem(b);
        if (cbBarbeiros.getItemCount() > 0) cbBarbeiros.setSelectedIndex(0);
    }

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<Agendamento> lista = agendamentoDAO.listar();
        for (Agendamento a : lista) {
            tableModel.addRow(new Object[]{ a.getId(), a.getHorario().format(fmt), a.getCliente().getNome(), a.getBarbeiro().getNome() });
        }
    }
}
