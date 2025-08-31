package com.swing;



import com.model.DonorModel;
import com.service.DonorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

@SuppressWarnings("serial")
public class DonorFrame extends JFrame {

    private JTextField txtId, txtName, txtEmail, txtPhone, txtCity, txtQual, txtSearchId, txtNewPhone;
    private JTable table;
    private DefaultTableModel model;
    private DonorService service = new DonorService();

    public DonorFrame() {
        setTitle("Donor Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Top Form
        JPanel form = new JPanel(new GridLayout(2, 6, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Donor Details"));

        txtId = new JTextField(); txtName = new JTextField(); txtEmail = new JTextField();
        txtPhone = new JTextField(); txtCity = new JTextField(); txtQual = new JTextField();

        form.add(new JLabel("ID"));    form.add(new JLabel("Name"));
        form.add(new JLabel("Email")); form.add(new JLabel("Phone"));
        form.add(new JLabel("City"));  form.add(new JLabel("Qualification"));

        form.add(txtId); form.add(txtName); form.add(txtEmail);
        form.add(txtPhone); form.add(txtCity); form.add(txtQual);

        // Buttons
        JPanel actions = new JPanel(new GridLayout(2, 4, 8, 8));
        actions.setBorder(BorderFactory.createTitledBorder("Actions"));

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update All");
        JButton btnDelete = new JButton("Delete");
        JButton btnViewAll = new JButton("View All");

        txtSearchId = new JTextField();
        JButton btnSearch = new JButton("Search by ID");

        txtNewPhone = new JTextField();
        JButton btnUpdatePhone = new JButton("Update Phone by ID");

        JButton btnGroupQual = new JButton("Group by Qualification");
        JButton btnGroupCity  = new JButton("Group by City");

        actions.add(btnAdd);
        actions.add(btnUpdate);
        actions.add(btnDelete);
        actions.add(btnViewAll);

        actions.add(new JLabel("ID:"));
        actions.add(txtSearchId);
        actions.add(btnSearch);

        actions.add(new JLabel()); // filler

        actions.add(new JLabel("New Phone:"));
        actions.add(txtNewPhone);
        actions.add(btnUpdatePhone);

        actions.add(btnGroupQual);
        actions.add(btnGroupCity);

        // Table
        model = new DefaultTableModel(new String[]{"ID","Name","Email","Phone","City","Qualification"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(form, BorderLayout.NORTH);
        add(actions, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // Listeners
        btnAdd.addActionListener(e -> addDonor());
        btnUpdate.addActionListener(e -> updateDonor());
        btnDelete.addActionListener(e -> deleteDonor());
        btnViewAll.addActionListener(e -> loadAll());
        btnSearch.addActionListener(e -> searchById());
        btnUpdatePhone.addActionListener(e -> updatePhone());
        btnGroupQual.addActionListener(e -> showGroupByQualification());
        btnGroupCity.addActionListener(e -> showGroupByCity());

        // initial
        loadAll();

        // table row select -> fill fields
        table.getSelectionModel().addListSelectionListener(e -> {
            int i = table.getSelectedRow();
            if (i >= 0) {
                txtId.setText(model.getValueAt(i,0).toString());
                txtName.setText(model.getValueAt(i,1).toString());
                txtEmail.setText(model.getValueAt(i,2).toString());
                txtPhone.setText(model.getValueAt(i,3).toString());
                txtCity.setText(model.getValueAt(i,4).toString());
                txtQual.setText(model.getValueAt(i,5).toString());
            }
        });
    }

    private void addDonor() {
        try {
            DonorModel d = new DonorModel(
                Integer.parseInt(txtId.getText().trim()),
                txtName.getText().trim(),
                txtEmail.getText().trim(),
                txtPhone.getText().trim(),
                txtCity.getText().trim(),
                txtQual.getText().trim()
            );
            service.addDonor(d);
            JOptionPane.showMessageDialog(this, "Donor added.");
            loadAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void updateDonor() {
        try {
            DonorModel d = new DonorModel(
                Integer.parseInt(txtId.getText().trim()),
                txtName.getText().trim(),
                txtEmail.getText().trim(),
                txtPhone.getText().trim(),
                txtCity.getText().trim(),
                txtQual.getText().trim()
            );
            service.updateDonor(d);
            JOptionPane.showMessageDialog(this, "Donor updated.");
            loadAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void deleteDonor() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            service.deleteDonor(id);
            JOptionPane.showMessageDialog(this, "Donor deleted.");
            loadAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void loadAll() {
        try {
            model.setRowCount(0);
            for (DonorModel d : service.getAllDonors()) {
                model.addRow(new Object[]{
                    d.getDonor_id(), d.getName(), d.getEmail(), d.getPhone(), d.getCity(), d.getHigher_qualification()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void searchById() {
        try {
            int id = Integer.parseInt(txtSearchId.getText().trim());
            List<DonorModel> list = service. getDonor(id);
            model.setRowCount(0);
            for (DonorModel d : list) {
                model.addRow(new Object[]{
                    d.getDonor_id(), d.getName(), d.getEmail(), d.getPhone(), d.getCity(), d.getHigher_qualification()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void updatePhone() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String newPhone = txtNewPhone.getText().trim();
            service.updateDonorPhone(id, newPhone);
            JOptionPane.showMessageDialog(this, "Phone updated.");
            loadAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void showGroupByQualification() {
        try {
            Map<String,Integer> map = service.getDonorCountByQualification();
            StringBuilder sb = new StringBuilder("Qualification-wise counts:\n");
            map.forEach((k,v)-> sb.append(k).append(" : ").append(v).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }

    private void showGroupByCity() {
        try {
            Map<String,Integer> map = service.getDonorCountByCity();
            StringBuilder sb = new StringBuilder("City-wise counts:\n");
            map.forEach((k,v)-> sb.append(k).append(" : ").append(v).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
        }
    }
}
