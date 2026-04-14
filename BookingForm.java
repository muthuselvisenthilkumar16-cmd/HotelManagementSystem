import javax.swing.*;
import java.sql.*;

public class BookingForm extends JFrame {

    JTextField name, room, phone;
    JButton book;

    BookingForm() {

        setTitle("Booking");
        setSize(300,250);
        setLayout(null);

        name = new JTextField();
        room = new JTextField();
        phone = new JTextField();
        book = new JButton("Book");

        name.setBounds(100,30,150,25);
        room.setBounds(100,70,150,25);
        phone.setBounds(100,110,150,25);
        book.setBounds(100,150,100,30);

        add(name);
        add(room);
        add(phone);
        add(book);

        book.addActionListener(e -> bookRoom());

        setVisible(true);
    }

    void bookRoom() {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO bookings (customer_name, room_number, customer_phone) VALUES (?,?,?)"
            );

            ps.setString(1, name.getText());
            ps.setString(2, room.getText());
            ps.setString(3, phone.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booked Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}