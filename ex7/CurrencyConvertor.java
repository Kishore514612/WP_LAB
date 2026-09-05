import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConvertor extends JFrame {

    JTextField amountField;
    JComboBox<String> fromCurrency;
    JComboBox<String> toCurrency;
    JButton convertButton;
    JLabel resultLabel;

    public CurrencyConvertor() {

        setTitle("Currency Converter");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel amountLabel = new JLabel("Amount:");

        amountField = new JTextField();

        JLabel fromLabel = new JLabel("From:");

        String[] currencies = {
            "USD", "EUR", "GBP", "INR"
        };

        fromCurrency = new JComboBox<>(currencies);

        JLabel toLabel = new JLabel("To:");

        toCurrency = new JComboBox<>(currencies);

        convertButton = new JButton("Convert");

        resultLabel = new JLabel("Result: ");

        add(amountLabel);
        add(amountField);

        add(fromLabel);
        add(fromCurrency);

        add(toLabel);
        add(toCurrency);

        add(convertButton);
        add(resultLabel);

        convertButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                try {
                    double amount =
                            Double.parseDouble(amountField.getText());

                    String from =
                            (String) fromCurrency.getSelectedItem();

                    String to =
                            (String) toCurrency.getSelectedItem();

                    double result = convert(amount, from, to);

                    resultLabel.setText(
                        String.format("Result: %.2f %s", result, to)
                    );

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                        null,
                        "Please enter a valid amount."
                    );
                }
            }
        });

        setVisible(true);
    }

    double convert(double amount, String from, String to) {

        // Exchange rates relative to USD
        double fromRate = getRate(from);
        double toRate = getRate(to);

        // Convert source currency to USD
        double usd = amount / fromRate;

        // Convert USD to target currency
        return usd * toRate;
    }

    double getRate(String currency) {

        switch (currency) {

            case "USD":
                return 1.0;

            case "EUR":
                return 0.92;

            case "GBP":
                return 0.79;

            case "INR":
                return 94.0;

            default:
                return 1.0;
        }
    }

    public static void main(String[] args) {
        new CurrencyConvertor();
    }
}