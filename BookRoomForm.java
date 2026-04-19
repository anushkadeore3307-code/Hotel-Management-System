/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import javax.swing.*;
import java.sql.*;

public class BookRoomForm  extends JFrame{
     public BookRoomForm() {
        setTitle("Book Room");
        setSize(300, 250);
        setLayout(null);

        JLabel cidLabel = new JLabel("Customer ID:");
        JLabel ridLabel = new JLabel("Room ID:");

        JTextField cidField = new JTextField();
        JTextField ridField = new JTextField();

        JButton bookBtn = new JButton("Book");

        cidLabel.setBounds(20, 30, 100, 30);
        ridLabel.setBounds(20, 70, 100, 30);
        cidField.setBounds(120, 30, 120, 30);
        ridField.setBounds(120, 70, 120, 30);
        bookBtn.setBounds(100, 120, 100, 30);
        
         add(cidLabel);
        add(ridLabel);
        add(cidField);
        add(ridField);
        add(bookBtn);

        bookBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                String insert = "INSERT INTO bookings(customer_id, room_id, date) VALUES(?, ?, CURDATE())";
                PreparedStatement ps = con.prepareStatement(insert);
                ps.setInt(1, Integer.parseInt(cidField.getText()));
                ps.setInt(2, Integer.parseInt(ridField.getText()));
                ps.executeUpdate();

                String update = "UPDATE rooms SET status='Booked' WHERE room_id=?";
                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1, Integer.parseInt(ridField.getText()));
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Room Booked!");
                  } catch (Exception ex) {
                System.out.println(ex);
            }
        });

        setVisible(true);
    
     }
}

