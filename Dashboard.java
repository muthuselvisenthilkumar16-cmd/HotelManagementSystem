import javax.swing.*;

public class Dashboard extends JFrame {

    JButton roomBtn, viewRoomBtn, bookBtn, customerBtn;

    Dashboard() {

        setTitle("Dashboard");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        roomBtn = new JButton("Add Room");
        viewRoomBtn = new JButton("View Rooms");
        bookBtn = new JButton("Book Room");
        customerBtn = new JButton("View Bookings");

        roomBtn.setBounds(100,30,200,30);
        viewRoomBtn.setBounds(100,70,200,30);
        bookBtn.setBounds(100,110,200,30);
        customerBtn.setBounds(100,150,200,30);

        add(roomBtn);
        add(viewRoomBtn);
        add(bookBtn);
        add(customerBtn);

        roomBtn.addActionListener(e -> new RoomForm());
        viewRoomBtn.addActionListener(e -> new ViewRoom());
        bookBtn.addActionListener(e -> new BookingForm());
        customerBtn.addActionListener(e -> new ViewBookings());

        setVisible(true);
    }
}