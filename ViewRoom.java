import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewRoom extends JFrame {

    JTable table;
    DefaultTableModel model;

    ViewRoom() {

        setTitle("Rooms");
        setSize(400,300);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Room");
        model.addColumn("Type");
        model.addColumn("Price");
        model.addColumn("Status");

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,20,350,200);

        add(sp);

        loadRooms();

        setVisible(true);
    }

    void loadRooms() {
        try {
            Connection con = DBConnection.getConnection();

            ResultSet rs = con.createStatement()
                .executeQuery("SELECT * FROM rooms");

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getString(1),
                    rs.getString(2),
                    rs.getDouble(3),
                    rs.getString(4)
                });
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}