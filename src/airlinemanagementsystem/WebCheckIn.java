package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class WebCheckIn extends JFrame implements ActionListener {

    JTextField tfpnr;
    JButton checkin;

    public WebCheckIn() {

        setTitle("Web Check-In");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("WEB CHECK-IN");
        heading.setBounds(80, 10, 250, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setForeground(Color.BLUE);
        add(heading);

        JLabel lbl = new JLabel("Enter PNR");
        lbl.setBounds(50, 60, 100, 25);
        add(lbl);

        tfpnr = new JTextField();
        tfpnr.setBounds(150, 60, 150, 25);
        add(tfpnr);

        checkin = new JButton("Check-In");
        checkin.setBounds(100, 120, 120, 30);
        checkin.setBackground(Color.BLACK);
        checkin.setForeground(Color.red);
        checkin.addActionListener(this);
        add(checkin);

        setSize(350, 230);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String pnr = tfpnr.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter PNR");
            return;
        }

        try {
            Conn c = new Conn();

            // 🔹 1. Check PNR
            String checkQuery = "SELECT * FROM reservation WHERE pnr=?";
            PreparedStatement ps1 = c.con.prepareStatement(checkQuery);
            ps1.setString(1, pnr);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "PNR Not Found ❌");
                return;
            }

            String flightCode = rs.getString("flightcode");
            String status = rs.getString("checkin_status");

            // 🔹 2. Already checked-in
            if ("Checked-In".equals(status)) {
                JOptionPane.showMessageDialog(null,
                        "Already Checked-In ✈\nSeat: " + rs.getString("seat_number"));
                return;
            }

            // 🔹 3. Count seats for that flight
            String countQuery = "SELECT COUNT(*) FROM reservation WHERE checkin_status='Checked-In' AND flightcode=?";
            PreparedStatement ps2 = c.con.prepareStatement(countQuery);
            ps2.setString(1, flightCode);

            ResultSet rs2 = ps2.executeQuery();

            int count = 0;
            if (rs2.next()) {
                count = rs2.getInt(1);
            }

            // 🔹 4. Limit seats = 10
            if (count >= 10) {
                JOptionPane.showMessageDialog(null,
                        "Flight Full ❌ (No Seats Available)");
                return;
            }

            // 🔹 5. Assign seat
            String seat = "A" + (count + 1);

            // 🔹 6. Update DB
            String updateQuery = "UPDATE reservation SET checkin_status=?, seat_number=? WHERE pnr=?";
            PreparedStatement ps3 = c.con.prepareStatement(updateQuery);

            ps3.setString(1, "Checked-In");
            ps3.setString(2, seat);
            ps3.setString(3, pnr);

            ps3.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Check-In Successful ✅\nSeat: " + seat);

            setVisible(false);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new WebCheckIn();
    }
}