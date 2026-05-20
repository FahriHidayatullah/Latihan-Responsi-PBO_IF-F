/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class RecruitView extends JFrame {
    private JTextField txtNama, txtWriting, txtCoding, txtInterview;
    private JComboBox<String> cbPath;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;
    private RecruitController controller;
    private int selectedId = -1;

    public RecruitView() {
        controller = new RecruitController();
        setTitle("Latihan Responsi PBO - PT. OOP");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        String[] columns = {"Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelKanan = new JPanel();
        panelKanan.setLayout(new BoxLayout(panelKanan, BoxLayout.Y_AXIS));
        panelKanan.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 15));
        panelKanan.setPreferredSize(new Dimension(220, 500));

        JLabel lblNama = new JLabel("Name");
        lblNama.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtNama = new JTextField();
        txtNama.setMaximumSize(new Dimension(200, 25));
        txtNama.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPath = new JLabel("Path");
        lblPath.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbPath = new JComboBox<>(new String[]{"Android Dev", "Web Dev"});
        cbPath.setMaximumSize(new Dimension(200, 25));
        cbPath.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblWriting = new JLabel("Writing");
        lblWriting.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtWriting = new JTextField();
        txtWriting.setMaximumSize(new Dimension(200, 25));
        txtWriting.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblCoding = new JLabel("Coding");
        lblCoding.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCoding = new JTextField();
        txtCoding.setMaximumSize(new Dimension(200, 25));
        txtCoding.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblInterview = new JLabel("Interview");
        lblInterview.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtInterview = new JTextField();
        txtInterview.setMaximumSize(new Dimension(200, 25));
        txtInterview.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelKanan.add(lblNama);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 3)));
        panelKanan.add(txtNama);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 8)));

        panelKanan.add(lblPath);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 3)));
        panelKanan.add(cbPath);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 8)));

        panelKanan.add(lblWriting);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 3)));
        panelKanan.add(txtWriting);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 8)));

        panelKanan.add(lblCoding);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 3)));
        panelKanan.add(txtCoding);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 8)));

        panelKanan.add(lblInterview);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 3)));
        panelKanan.add(txtInterview);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 20)));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        Dimension btnSize = new Dimension(200, 30);
        JButton[] buttons = {btnAdd, btnUpdate, btnDelete, btnClear};
        for (JButton btn : buttons) {
            btn.setMaximumSize(btnSize);
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        panelKanan.add(btnAdd);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 5)));
        panelKanan.add(btnUpdate);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 5)));
        panelKanan.add(btnDelete);
        panelKanan.add(Box.createRigidArea(new Dimension(0, 5)));
        panelKanan.add(btnClear);

        add(panelKanan, BorderLayout.EAST);

        // Event Handling dan Event Listener
        btnAdd.addActionListener(e -> actionAdd());
        btnUpdate.addActionListener(e -> actionUpdate());
        btnDelete.addActionListener(e -> actionDelete());
        btnClear.addActionListener(e -> clearForm());

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    List<Kandidat> currentList = controller.getAll();
                    Kandidat selected = currentList.get(row);
                    selectedId = selected.getId();
                    
                    txtNama.setText(tableModel.getValueAt(row, 0).toString());
                    cbPath.setSelectedItem(tableModel.getValueAt(row, 1).toString());
                    txtWriting.setText(tableModel.getValueAt(row, 2).toString());
                    txtCoding.setText(tableModel.getValueAt(row, 3).toString());
                    txtInterview.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        loadData();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Kandidat> list = controller.getAll();
        for (Kandidat k : list) {
            tableModel.addRow(new Object[]{
                    k.getNama(), k.getPath(), k.getWriting(), k.getCoding(), k.getInterview(), String.format("%.2f", k.getScore()), k.getStatus()
            });
        }
    }

    private void actionAdd() {
        try {
            validateInput();
            String nama = txtNama.getText();
            String path = cbPath.getSelectedItem().toString();
            int writing = Integer.parseInt(txtWriting.getText());
            int coding = Integer.parseInt(txtCoding.getText());
            int interview = Integer.parseInt(txtInterview.getText());

            Kandidat k = path.equals("Android Dev") ? 
                    new AndroidDeveloper(nama, writing, coding, interview) : 
                    new WebDeveloper(nama, writing, coding, interview);

            controller.add(k);
            JOptionPane.showMessageDialog(this, "Kandidat Berhasil Ditambahkan!\nStatus: " + k.getStatus());
            loadData();
            clearForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Input Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionUpdate() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Silakan pilih baris data pada tabel terlebih dahulu!");
            return;
        }
        try {
            validateInput();
            String nama = txtNama.getText();
            String path = cbPath.getSelectedItem().toString();
            int writing = Integer.parseInt(txtWriting.getText());
            int coding = Integer.parseInt(txtCoding.getText());
            int interview = Integer.parseInt(txtInterview.getText());

            Kandidat k = path.equals("Android Dev") ? 
                    new AndroidDeveloper(nama, writing, coding, interview) : 
                    new WebDeveloper(nama, writing, coding, interview);
            k.setId(selectedId);

            controller.update(k);
            JOptionPane.showMessageDialog(this, "Data Kandidat Berhasil Diperbarui!");
            loadData();
            clearForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Update Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionDelete() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Silakan pilih baris data pada tabel terlebih dahulu!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data ini?", "Hapus Data", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.delete(selectedId);
            JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
            loadData();
            clearForm();
        }
    }

    private void validateInput() throws Exception {
        if (txtNama.getText().trim().isEmpty() || txtWriting.getText().isEmpty() || txtCoding.getText().isEmpty() || txtInterview.getText().isEmpty()) {
            throw new Exception("Semua kolom pengisian tidak boleh kosong!");
        }
        int w = Integer.parseInt(txtWriting.getText());
        int c = Integer.parseInt(txtCoding.getText());
        int i = Integer.parseInt(txtInterview.getText());

        if (w < 0 || w > 100 || c < 0 || c > 100 || i < 0 || i > 100) {
            throw new Exception("Skor nilai harus berada dalam rentang angka 0 - 100!");
        }
    }

    private void clearForm() {
        txtNama.setText("");
        txtWriting.setText("");
        txtCoding.setText("");
        txtInterview.setText("");
        cbPath.setSelectedIndex(0);
        selectedId = -1;
        table.clearSelection();
    }
}