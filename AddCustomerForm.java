/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class AddCustomerForm extends JFrame {
    public AddCustomerForm() {
        setTitle("Add Customer");
        setSize(300, 250);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        JLabel phoneLabel = new JLabel("Phone:");

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        JButton addBtn = new JButton("Add");

        nameLabel.setBounds(30, 30, 80, 30);
        phoneLabel.setBounds(30, 70, 80, 30);
        nameField.setBounds(100, 30, 150, 30);
        phoneField.setBounds(100, 70, 150, 30);
        addBtn.setBounds(100, 120, 100, 30);
        
        add(nameLabel);
        add(phoneLabel);
        add(nameField);
        add(phoneField);
        add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String sql = "INSERT INTO customers(name, phone) VALUES(?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, nameField.getText());
                ps.setString(2, phoneField.getText());
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Customer Added");
            } catch (Exception ex) {
                System.out.println(ex);
            }
        });

        setVisible(true);
    }
    
}
