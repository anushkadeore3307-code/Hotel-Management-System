/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
import javax.swing.*;
public class MainDashboard extends JFrame{
    public MainDashboard() {
        setTitle("Hotel Management System");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton addCustomer = new JButton("Add Customer");
        JButton viewRooms = new JButton("View Rooms");
        JButton bookRoom = new JButton("Book Room");
        JButton viewBookings = new JButton("View Bookings");

        addCustomer.setBounds(100, 50, 200, 40);
        viewRooms.setBounds(100, 110, 200, 40);
        bookRoom.setBounds(100, 170, 200, 40);
        viewBookings.setBounds(100, 230, 200, 40);
         
        add(addCustomer);
        add(viewRooms);
        add(bookRoom);
        add(viewBookings);

        addCustomer.addActionListener(e -> new AddCustomerForm());
        viewRooms.addActionListener(e -> new ViewRoomsForm());
        bookRoom.addActionListener(e -> new BookRoomForm());
        viewBookings.addActionListener(e -> new ViewBookingsForm());

        setVisible(true);
    }
        public static void main(String[] args) {
        new MainDashboard();
    }
}
    

