package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class BookFlight extends JFrame implements ActionListener {

    JTextField tfaadhar, tfemail;
    JLabel tfname, tfnationality, tfaddress, labelgender, labelfname, labelfcode;
    JButton bookflight, fetchButton, flight;
    Choice source, destination;
    JDateChooser dcdate;

    public BookFlight() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // Heading
        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(420, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        heading.setForeground(Color.BLUE);
        add(heading);

        // Aadhar
        JLabel lblaadhar = new JLabel("Aadhar");
        lblaadhar.setBounds(60, 80, 100, 25);
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(200, 80, 150, 25);
        add(tfaadhar);

        // Email
        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(60, 120, 100, 25);
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(200, 120, 150, 25);
        add(tfemail);

        // Fetch Button
        fetchButton = new JButton("Fetch User");
        fetchButton.setBounds(370, 80, 120, 25);
        fetchButton.addActionListener(this);
        add(fetchButton);

        // Labels for user info
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 160, 100, 25);
        add(lblname);

        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setBounds(60, 190, 100, 25);
        add(lblnationality);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60, 220, 100, 25);
        add(lbladdress);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 250, 100, 25);
        add(lblgender);

        tfname = new JLabel();
        tfname.setBounds(200, 160, 200, 25);
        add(tfname);

        tfnationality = new JLabel();
        tfnationality.setBounds(200, 190, 200, 25);
        add(tfnationality);

        tfaddress = new JLabel();
        tfaddress.setBounds(200, 220, 200, 25);
        add(tfaddress);

        labelgender = new JLabel();
        labelgender.setBounds(200, 250, 200, 25);
        add(labelgender);

        // From / To
        JLabel lblfrom = new JLabel("From");
        lblfrom.setBounds(60, 300, 100, 25);
        add(lblfrom);

        source = new Choice();
        source.setBounds(200, 300, 150, 25);
        add(source);

        JLabel lblto = new JLabel("To");
        lblto.setBounds(60, 340, 100, 25);
        add(lblto);

        destination = new Choice();
        destination.setBounds(200, 340, 150, 25);
        add(destination);

        // Load flights
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from flight");

            while (rs.next()) {
                source.add(rs.getString("source"));
                destination.add(rs.getString("destination"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fetch Flight Button
        flight = new JButton("Fetch Flights");
        flight.setBounds(370, 320, 150, 25);
        flight.addActionListener(this);
        add(flight);

        // Flight Name
        JLabel lblfname = new JLabel("Flight Name");
        lblfname.setBounds(60, 380, 150, 25);
        add(lblfname);

        labelfname = new JLabel();
        labelfname.setBounds(200, 380, 150, 25);
        add(labelfname);

        // Flight Code
        JLabel lblfcode = new JLabel("Flight Code");
        lblfcode.setBounds(60, 410, 150, 25);
        add(lblfcode);

        labelfcode = new JLabel();
        labelfcode.setBounds(200, 410, 150, 25);
        add(labelfcode);

        // Date
        JLabel lbldate = new JLabel("Date of Travel");
        lbldate.setBounds(60, 450, 150, 25);
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(200, 450, 150, 25);
        add(dcdate);

        // Book Button
        bookflight = new JButton("Book Flight");
        bookflight.setBounds(200, 520, 150, 30);
        bookflight.addActionListener(this);
        add(bookflight);

        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        JLabel lblimage = new JLabel(new ImageIcon(i2));
        lblimage.setBounds(450, 100, 500, 350);
        add(lblimage);

        setSize(900, 650);
        setLocation(300, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == fetchButton) {

            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from passenger where aadhar='" + tfaadhar.getText() + "'");

                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    tfnationality.setText(rs.getString("nationality"));
                    tfaddress.setText(rs.getString("address"));
                    labelgender.setText(rs.getString("gender"));
                    tfemail.setText(rs.getString("email"));
                } else {
                    JOptionPane.showMessageDialog(null, "User not found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == flight) {

            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from flight where source='" + source.getSelectedItem() + "' and destination='" + destination.getSelectedItem() + "'");

                if (rs.next()) {
                    labelfname.setText(rs.getString("f_name"));
                    labelfcode.setText(rs.getString("f_code"));
                } else {
                    JOptionPane.showMessageDialog(null, "No Flights Found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            try {
                Random r = new Random();

                String pnr = "PNR-" + r.nextInt(100000);
                String ticket = "TIC-" + r.nextInt(10000);

                String aadhar = tfaadhar.getText();
                String name = tfname.getText();
                String nationality = tfnationality.getText();
                String flightname = labelfname.getText();
                String flightcode = labelfcode.getText();
                String src = source.getSelectedItem();
                String des = destination.getSelectedItem();
                String date = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
                String email = tfemail.getText();

                Conn c = new Conn();

                String query = "INSERT INTO reservation (PNR, ticket, aadhar, name, nationality, flightname, flightcode, src, des, ddate, email, checkin_status, seat_number) VALUES('"
        + pnr + "','" + ticket + "','" + aadhar + "','" + name + "','"
        + nationality + "','" + flightname + "','" + flightcode + "','"
        + src + "','" + des + "','" + date + "','" + email + "',"
        + "'Not Checked-In', NULL)";

                c.s.executeUpdate(query);

                sendEmail(email, name, flightname, flightcode, src, des, date, pnr);

                JOptionPane.showMessageDialog(null,
                        "Booking Successful!\nPNR: " + pnr);

                setVisible(false);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    private void sendEmail(String toEmail, String name, String flightname,
                           String flightcode, String src, String des,
                           String date, String pnr) {

        final String fromEmail = "yourgmail@gmail.com";
        final String password = "your_app_password";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));

            message.setSubject("Flight Booking Confirmation - " + pnr);

            message.setText(
                    "Hi " + name + ",\n\n" +
                    "Your booking is confirmed!\n\n" +
                    "PNR: " + pnr + "\n" +
                    "Flight: " + flightname + " (" + flightcode + ")\n" +
                    "From: " + src + "\n" +
                    "To: " + des + "\n" +
                    "Date: " + date + "\n\n" +
                    "Thank you ✈️"
            );

            Transport.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new BookFlight();
    }
}