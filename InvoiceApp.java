import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InvoiceApp extends JFrame {
    private JTextField nameField, streetField, cityField, stateField, zipField;
    private JTextField productField, priceField, quantityField;
    private JTextArea outputArea;
    private Invoice invoice;

    public InvoiceApp() {
        setTitle("Lab07A Invoice App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Customer Info"));

        nameField = new JTextField();
        streetField = new JTextField();
        cityField = new JTextField();
        stateField = new JTextField();
        zipField = new JTextField();

        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Street:")); inputPanel.add(streetField);
        inputPanel.add(new JLabel("City:")); inputPanel.add(cityField);
        inputPanel.add(new JLabel("State:")); inputPanel.add(stateField);
        inputPanel.add(new JLabel("ZIP:")); inputPanel.add(zipField);

        JPanel productPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        productPanel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));
        productField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();

        productPanel.add(new JLabel("Product Name:")); productPanel.add(productField);
        productPanel.add(new JLabel("Unit Price:")); productPanel.add(priceField);
        productPanel.add(new JLabel("Quantity:")); productPanel.add(quantityField);

        JButton addButton = new JButton("Add Item");
        JButton showButton = new JButton("Show Invoice");

        addButton.addActionListener(this::addItem);
        showButton.addActionListener(this::showInvoice);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(showButton);

        outputArea = new JTextArea(15, 40);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(productPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.EAST);
    }

    private void addItem(ActionEvent e) {
        if (invoice == null) {
            Address addr = new Address(
                    streetField.getText(),
                    cityField.getText(),
                    stateField.getText(),
                    zipField.getText()
            );
            Customer cust = new Customer(nameField.getText(), addr);
            invoice = new Invoice(cust);
        }

        String name = productField.getText();
        double price = Double.parseDouble(priceField.getText());
        int qty = Integer.parseInt(quantityField.getText());

        invoice.addLineItem(new LineItem(new Product(name, price), qty));
        outputArea.append("Added: " + name + "\n");
    }

    private void showInvoice(ActionEvent e) {
        if (invoice != null) {
            outputArea.setText(invoice.getInvoiceText());
        } else {
            outputArea.setText("No invoice created yet!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InvoiceApp().setVisible(true);
        });
    }
}


