package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BoardingPass extends JFrame implements ActionListener {

    JTextField tfpnr;
    JLabel tfname, tfnationality, lblsrc, lbldest, labelfname, labelfcode, labeldate, lblseat, lblstatus;
    JButton fetchButton, sendBtn;

    public BoardingPass() {

        setLayout(null);

        JLabel heading = new JLabel("Boarding Pass");
        heading.setBounds(300, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        add(heading);

        JLabel lblpnr = new JLabel("Enter PNR:");
        lblpnr.setBounds(60, 80, 150, 25);
        add(lblpnr);

        tfpnr = new JTextField();
        tfpnr.setBounds(200, 80, 150, 25);
        add(tfpnr);

        fetchButton = new JButton("Fetch");
        fetchButton.setBounds(370, 80, 100, 25);
        fetchButton.addActionListener(this);
        add(fetchButton);

        tfname = new JLabel(); tfname.setBounds(200, 130, 300, 25); add(tfname);
        tfnationality = new JLabel(); tfnationality.setBounds(200, 160, 300, 25); add(tfnationality);
        lblsrc = new JLabel(); lblsrc.setBounds(200, 190, 300, 25); add(lblsrc);
        lbldest = new JLabel(); lbldest.setBounds(200, 220, 300, 25); add(lbldest);
        labelfname = new JLabel(); labelfname.setBounds(200, 250, 300, 25); add(labelfname);
        labelfcode = new JLabel(); labelfcode.setBounds(200, 280, 300, 25); add(labelfcode);
        labeldate = new JLabel(); labeldate.setBounds(200, 310, 300, 25); add(labeldate);

        lblseat = new JLabel(); lblseat.setBounds(200, 340, 300, 25); add(lblseat);
        lblstatus = new JLabel(); lblstatus.setBounds(200, 370, 300, 25); add(lblstatus);

        sendBtn = new JButton("Send Email");
        sendBtn.setBounds(250, 410, 150, 30);
        sendBtn.addActionListener(this);
        add(sendBtn);

        setSize(700, 520);
        setLocation(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == fetchButton) {

            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery(
                        "SELECT * FROM reservation WHERE PNR='" + tfpnr.getText() + "'");

                if (rs.next()) {
                    tfname.setText("Name: " + rs.getString("name"));
                    tfnationality.setText("Nationality: " + rs.getString("nationality"));
                    lblsrc.setText("From: " + rs.getString("src"));
                    lbldest.setText("To: " + rs.getString("des"));
                    labelfname.setText("Flight: " + rs.getString("flightname"));
                    labelfcode.setText("Code: " + rs.getString("flightcode"));
                    labeldate.setText("Date: " + rs.getString("ddate"));
                    lblseat.setText("Seat: " + rs.getString("seat_number"));
                    lblstatus.setText("Status: " + rs.getString("checkin_status"));
                } else {
                    JOptionPane.showMessageDialog(null, "PNR Not Found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        else if (ae.getSource() == sendBtn) {

            try {
                Conn conn = new Conn();
                ResultSet rs = conn.s.executeQuery(
                        "SELECT * FROM reservation WHERE PNR='" + tfpnr.getText() + "'");

                if (rs.next()) {

                    String msg = "---- Boarding Pass ----\n\n"
                            + "Name: " + rs.getString("name")
                            + "\nFrom: " + rs.getString("src")
                            + "\nTo: " + rs.getString("des")
                            + "\nFlight: " + rs.getString("flightname")
                            + "\nDate: " + rs.getString("ddate")
                            + "\nSeat: " + rs.getString("seat_number")
                            + "\nStatus: " + rs.getString("checkin_status");

                    SendEmail.send(rs.getString("email"), msg);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}