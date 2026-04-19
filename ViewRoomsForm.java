/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewRoomsForm extends JFrame {
     public ViewRoomsForm() {
        setTitle("View Rooms");
        setSize(500, 300);

        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Type", "Price", "Status"});
        table.setModel(model);

        add(new JScrollPane(table));

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM rooms");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("room_id"),
                    rs.getString("room_type"),
                    rs.getDouble("price"),
                    rs.getString("status")
                });
            }
            } catch (Exception e) {
            System.out.println(e);
        }

        setVisible(true);
    }
}

