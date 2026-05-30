package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class Cancel extends JFrame implements ActionListener {

    JTextField tfpnr;
    JLabel tfname, cancellationno, lblfcode, lbldateoftravel;
    JButton fetchButton, cancelBtn;

    public Cancel() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        Random random = new Random();

        JLabel heading = new JLabel("CANCELLATION");
        heading.setBounds(180, 20, 300, 35);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30));
        add(heading);

        // ================= IMAGE =================
        ImageIcon icon = null;

        java.net.URL imgURL = getClass().getResource("/airlinemanagementsystem/icons/cancel.jpg");

        if (imgURL != null) {
            ImageIcon i1 = new ImageIcon(imgURL);
            Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
            icon = new ImageIcon(i2);
        } else {
            System.out.println("cancel.jpg not found!");
        }

        JLabel image = new JLabel(icon);
        image.setBounds(470, 120, 250, 250);
        add(image);

        // ================= FORM =================
        JLabel lblpnr = new JLabel("PNR Number");
        lblpnr.setBounds(60, 80, 150, 25);
        add(lblpnr);

        tfpnr = new JTextField();
        tfpnr.setBounds(220, 80, 150, 25);
        add(tfpnr);

        fetchButton = new JButton("Show Details");
        fetchButton.setBounds(380, 80, 130, 25);
        fetchButton.addActionListener(this);
        add(fetchButton);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 130, 150, 25);
        add(lblname);

        tfname = new JLabel();
        tfname.setBounds(220, 130, 150, 25);
        add(tfname);

        JLabel lblcancel = new JLabel("Cancellation No");
        lblcancel.setBounds(60, 180, 150, 25);
        add(lblcancel);

        cancellationno = new JLabel("" + random.nextInt(100000));
        cancellationno.setBounds(220, 180, 150, 25);
        add(cancellationno);

        JLabel lblfcodeText = new JLabel("Flight Code");
        lblfcodeText.setBounds(60, 230, 150, 25);
        add(lblfcodeText);

        lblfcode = new JLabel();
        lblfcode.setBounds(220, 230, 150, 25);
        add(lblfcode);

        JLabel lbldateText = new JLabel("Date");
        lbldateText.setBounds(60, 280, 150, 25);
        add(lbldateText);

        lbldateoftravel = new JLabel();
        lbldateoftravel.setBounds(220, 280, 150, 25);
        add(lbldateoftravel);

        cancelBtn = new JButton("Cancel Ticket");
        cancelBtn.setBounds(220, 280, 150, 30);
        cancelBtn.setBackground(Color.BLACK);
        cancelBtn.setForeground(Color.black);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setOpaque(true);
        cancelBtn.addActionListener(this);
        add(cancelBtn);

        setSize(800, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == fetchButton) {

            String pnr = tfpnr.getText().trim();

            if (pnr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter PNR");
                return;
            }

            try {
                Conn conn = new Conn();

                ResultSet rs = conn.s.executeQuery(
                        "SELECT * FROM reservation WHERE pnr='" + pnr + "'"
                );

                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    lblfcode.setText(rs.getString("flightcode"));
                    lbldateoftravel.setText(rs.getString("ddate"));
                } else {
                    JOptionPane.showMessageDialog(null, "PNR Not Found ❌");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancelBtn) {

            String pnr = tfpnr.getText();
            String name = tfname.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Fetch details first!");
                return;
            }

            try {
                Conn conn = new Conn();

                // Insert into cancel table
                String insert = "INSERT INTO cancel VALUES('"
                        + pnr + "', '"
                        + name + "', '"
                        + cancellationno.getText() + "', '"
                        + lblfcode.getText() + "', '"
                        + lbldateoftravel.getText() + "')";

                conn.s.executeUpdate(insert);

                // Delete from reservation
                conn.s.executeUpdate(
                        "DELETE FROM reservation WHERE pnr='" + pnr + "'"
                );

                JOptionPane.showMessageDialog(null, "Ticket Cancelled Successfully ✅");

                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Cancel();
    }
}