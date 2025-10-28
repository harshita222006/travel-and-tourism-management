
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class TravelManagementSystem extends JFrame {

    // GUI components
    private JComboBox<String> cbDestination, cbAccommodation;
    private JRadioButton rbStandard, rbEconomy, rbFirst;
    private JCheckBox chkAirportTax, chkMiles, chkInsurance, chkLuggage;
    private JLabel lblSubTotal, lblTax, lblTotal;
    private JTextArea txtReceipt;
    private JTextField txtName, txtAddress, txtPostCode, txtTelephone, txtEmail;

    public TravelManagementSystem() {
        setTitle("Travel Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Panel for inputs
        JPanel panelInputs = new JPanel(new GridLayout(10, 2, 5, 5));

        panelInputs.add(new JLabel("Name:"));
        txtName = new JTextField();
        panelInputs.add(txtName);

        panelInputs.add(new JLabel("Address:"));
        txtAddress = new JTextField();
        panelInputs.add(txtAddress);

        panelInputs.add(new JLabel("Post Code:"));
        txtPostCode = new JTextField();
        panelInputs.add(txtPostCode);

        panelInputs.add(new JLabel("Telephone:"));
        txtTelephone = new JTextField();
        panelInputs.add(txtTelephone);

        panelInputs.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelInputs.add(txtEmail);

        panelInputs.add(new JLabel("Destination:"));
        cbDestination = new JComboBox<>(new String[]{
            "Select Destination",
            "Canada - 7 Days in Toronto",
            "Canada - 7 Days in Ottawa",
            "Norway - 7 Days in Oslo",
            "Nigeria - 5 Days in Lagos Eko Atlantic",
            "India - 5 Days in New Delhi",
            "South Africa - 4 Days in Cape Town",
            "Ghana - 5 Days in Accra",
            "France - 7 Days in Paris"
        });
        panelInputs.add(cbDestination);

        panelInputs.add(new JLabel("Accommodation:"));
        cbAccommodation = new JComboBox<>(new String[]{"Single", "Double", "Extra"});
        panelInputs.add(cbAccommodation);

        panelInputs.add(new JLabel("Flight Type:"));
        JPanel panelFlight = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbStandard = new JRadioButton("Standard");
        rbEconomy = new JRadioButton("Economy");
        rbFirst = new JRadioButton("First Class");
        ButtonGroup grpFlight = new ButtonGroup();
        grpFlight.add(rbStandard);
        grpFlight.add(rbEconomy);
        grpFlight.add(rbFirst);
        panelFlight.add(rbStandard);
        panelFlight.add(rbEconomy);
        panelFlight.add(rbFirst);
        panelInputs.add(panelFlight);

        panelInputs.add(new JLabel("Extras:"));
        JPanel panelExtras = new JPanel(new FlowLayout(FlowLayout.LEFT));
        chkAirportTax = new JCheckBox("Airport Tax");
        chkMiles = new JCheckBox("Air Miles");
        chkInsurance = new JCheckBox("Travel Insurance");
        chkLuggage = new JCheckBox("Extra Luggage");
        panelExtras.add(chkAirportTax);
        panelExtras.add(chkMiles);
        panelExtras.add(chkInsurance);
        panelExtras.add(chkLuggage);
        panelInputs.add(panelExtras);

        add(panelInputs, BorderLayout.WEST);

        // Right side - totals and receipt
        JPanel panelRight = new JPanel(new BorderLayout());
        JPanel panelTotals = new JPanel(new GridLayout(3, 2, 5, 5));
        panelTotals.add(new JLabel("Sub Total:"));
        lblSubTotal = new JLabel("$0.00");
        panelTotals.add(lblSubTotal);

        panelTotals.add(new JLabel("Tax:"));
        lblTax = new JLabel("$0.00");
        panelTotals.add(lblTax);

        panelTotals.add(new JLabel("Total:"));
        lblTotal = new JLabel("$0.00");
        panelTotals.add(lblTotal);

        panelRight.add(panelTotals, BorderLayout.NORTH);

        txtReceipt = new JTextArea(15, 30);
        txtReceipt.setEditable(false);
        panelRight.add(new JScrollPane(txtReceipt), BorderLayout.CENTER);

        add(panelRight, BorderLayout.CENTER);

        // Bottom buttons
        JPanel panelButtons = new JPanel();
        JButton btnTotal = new JButton("Total");
        JButton btnReceipt = new JButton("Receipt");
        JButton btnReset = new JButton("Reset");
        JButton btnExit = new JButton("Exit");
        panelButtons.add(btnTotal);
        panelButtons.add(btnReceipt);
        panelButtons.add(btnReset);
        panelButtons.add(btnExit);
        add(panelButtons, BorderLayout.SOUTH);

        // Event Listeners
        btnTotal.addActionListener(e -> calculateTotal());
        btnReceipt.addActionListener(e -> generateReceipt());
        btnReset.addActionListener(e -> resetFields());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // ---- Calculation Logic ----
    private void calculateTotal() {
        double taxRate = 4.5;

        Map<String, Double> destinations = Map.of(
            "Canada - 7 Days in Toronto", 320.0,
            "Canada - 7 Days in Ottawa", 350.0,
            "Norway - 7 Days in Oslo", 130.0,
            "Nigeria - 5 Days in Lagos Eko Atlantic", 450.0,
            "India - 5 Days in New Delhi", 820.0,
            "South Africa - 4 Days in Cape Town", 760.0,
            "Ghana - 5 Days in Accra", 480.0,
            "France - 7 Days in Paris", 120.0
        );

        Map<String, Double> accommodations = Map.of(
            "Single", 45.0,
            "Double", 65.0,
            "Extra", 90.0
        );

        double flightCost = 0;
        if (rbStandard.isSelected()) flightCost = 2.5;
        else if (rbEconomy.isSelected()) flightCost = 65.5;
        else if (rbFirst.isSelected()) flightCost = 122.5;

        double extras = 0;
        if (chkAirportTax.isSelected()) extras += 6.7;
        if (chkMiles.isSelected()) extras += 85.9;
        if (chkInsurance.isSelected()) extras += 62.4;
        if (chkLuggage.isSelected()) extras += 25.9;

        String destination = (String) cbDestination.getSelectedItem();
        String accommodation = (String) cbAccommodation.getSelectedItem();

        double base = destinations.getOrDefault(destination, 0.0);
        double acc = accommodations.getOrDefault(accommodation, 0.0);
        double subtotal = base + acc + flightCost + extras;
        double tax = subtotal * (taxRate / 100);
        double total = subtotal + tax;

        lblSubTotal.setText(String.format("$%.2f", subtotal));
        lblTax.setText(String.format("$%.2f", tax));
        lblTotal.setText(String.format("$%.2f", total));
    }
+
    // ---- Receipt ----
    private void generateReceipt() {
        Random rand = new Random();
        int ref = rand.nextInt(10000);

        String date = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());

        txtReceipt.setText(
            "Travel Management System\n" +
            "Reference No: " + ref + "\n" +
            "==============================\n" +
            "Name: " + txtName.getText() + "\n" +
            "Address: " + txtAddress.getText() + "\n" +
            "Post Code: " + txtPostCode.getText() + "\n" +
            "Telephone: " + txtTelephone.getText() + "\n" +
            "Email: " + txtEmail.getText() + "\n" +
            "Destination: " + cbDestination.getSelectedItem() + "\n" +
            "Accommodation: " + cbAccommodation.getSelectedItem() + "\n" +
            "------------------------------\n" +
            "Sub Total: " + lblSubTotal.getText() + "\n" +
            "Tax: " + lblTax.getText() + "\n" +
            "Total: " + lblTotal.getText() + "\n" +
            "==============================\n" +
            "Date: " + date + "   Time: " + time + "\n" +
            "Thank you for booking with us!"
        );
    }

    // ---- Reset ----
    private void resetFields() {
        txtName.setText("");
        txtAddress.setText("");
        txtPostCode.setText("");
        txtTelephone.setText("");
        txtEmail.setText("");
        cbDestination.setSelectedIndex(0);
        cbAccommodation.setSelectedIndex(0);
        rbStandard.setSelected(false);
        rbEconomy.setSelected(false);
        rbFirst.setSelected(false);
        chkAirportTax.setSelected(false);
        chkMiles.setSelected(false);
        chkInsurance.setSelected(false);
        chkLuggage.setSelected(false);
        lblSubTotal.setText("$0.00");
        lblTax.setText("$0.00");
        lblTotal.setText("$0.00");
        txtReceipt.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TravelManagementSystem::new);
    }
}
