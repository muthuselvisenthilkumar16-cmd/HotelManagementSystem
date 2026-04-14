import javax.swing.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField user;
    JPasswordField pass;
    JButton loginBtn;

    Login() {

        setTitle("Login");
        setSize(300,200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        user = new JTextField();
        pass = new JPasswordField();
        loginBtn = new JButton("Login");

        user.setBounds(50,30,150,25);
        pass.setBounds(50,70,150,25);
        loginBtn.setBounds(50,110,100,30);

        add(user);
        add(pass);
        add(loginBtn);

        loginBtn.addActionListener(e -> loginCheck());

        setVisible(true);
    }

    void loginCheck() {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, user.getText());
            ps.setString(2, pass.getText());

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                new Dashboard();
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}