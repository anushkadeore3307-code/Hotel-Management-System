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
public class ViewBookingsForm extends JFrame{
    public ViewBookingsForm() {
        setTitle("View Bookings");
        setSize(500, 300);

        JTable table = new JTable();
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"Booking ID", "Customer ID", "Room ID", "Date"});
        table.setModel(model);

        add(new JScrollPane(table));

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM bookings");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("room_id"),
                    rs.getDate("date")
                });
            }
         } catch (Exception e) {
            System.out.println(e);
        }

        setVisible(true);
    }
    
}
