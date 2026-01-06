import javax.swing.*;

public class Courrancy_Convertor {

    public Courrancy_Convertor() {

        JFrame frame = new JFrame("Currency Converter");
        frame.setLayout(null);

        String[] countries = {
                "India", "USA", "UK", "Canada", "Australia",
                "Germany", "France", "Japan", "China", "Russia",
                "Brazil", "South Africa", "UAE", "Singapore", "Italy"
        };

        JLabel j4 = new JLabel("Cuurent Country Enter: ");
        j4.setBounds(110, 10, 150, 30);
        frame.add(j4);

        JComboBox<String> countryBox1 = new JComboBox<>(countries);
        countryBox1.setBounds(20, 60, 150, 30);
        frame.add(countryBox1);

        JTextField textField1 = new JTextField();
        textField1.setBounds(180, 60, 180, 30);
        frame.add(textField1);

        JLabel j3 = new JLabel("Select  Couracncy Country");
        j3.setBounds(100, 100, 150, 30);
        frame.add(j3);

        JComboBox<String> countryBox2 = new JComboBox<>(countries);
        countryBox2.setBounds(20, 150, 150, 30);
        frame.add(countryBox2);

        JTextField textField2 = new JTextField();
        textField2.setBounds(180, 150, 180, 30);
        frame.add(textField2);

        JButton jButton = new JButton("Convert");
        jButton.setBounds(130, 200, 110, 30);
        frame.add(jButton);

        JLabel resultLabel = new JLabel("Converted Amount:");
        resultLabel.setBounds(60, 230, 250, 30);
        frame.add(resultLabel);

        // 🔥 ActionListener
        jButton.addActionListener(e -> {

            try {
                double amount = Double.parseDouble(textField1.getText());
                String from = countryBox1.getSelectedItem().toString();
                String to = countryBox2.getSelectedItem().toString();

                double inrAmount = convertToINR(from, amount);
                double finalAmount = convertFromINR(to, inrAmount);


                textField2.setText(String.valueOf(finalAmount));
                resultLabel.setText(String.valueOf("Convert Amount: "+finalAmount));


            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid number",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setSize(400, 320);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // Convert any currency to INR
    double convertToINR(String country, double amount) {
        switch (country) {
            case "USA": return amount * 83;
            case "UK": return amount * 105;
            case "UAE": return amount * 22.6;
            case "Japan": return amount * 0.56;
            case "India": return amount;
            default: return amount * 80; // approx
        }
    }

    // Convert INR to selected country
    double convertFromINR(String country, double amount) {
        switch (country) {
            case "USA": return amount / 83;
            case "UK": return amount / 105;
            case "UAE": return amount / 22.6;
            case "Japan": return amount / 0.56;
            case "India": return amount;
            default: return amount / 80;
        }
    }

    public static void main(String[] args) {
        new Courrancy_Convertor();
    }
}
