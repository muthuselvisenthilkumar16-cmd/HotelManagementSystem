import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewBookings extends JFrame {

    JTable table;
    DefaultTableModel model;

    ViewBookings() {

        setTitle("Bookings");
        setSize(400,300);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Room");
        model.addColumn("Phone");

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,20,350,200);

        add(sp);

        loadData();

        setVisible(true);
    }

    void loadData() {
        try {
            Connection con = DBConnection.getConnection();

            ResultSet rs = con.createStatement()
                .executeQuery("SELECT * FROM bookings");

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4)
                });
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}