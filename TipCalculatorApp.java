
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class TipCalculatorApp extends JFrame {
    private final JTextField billField = new JTextField(14);
    private final JComboBox<String> tipCombo = new JComboBox<>(new String[]{"10%", "15%", "20%"});
    private final JTextField peopleField = new JTextField(14);
    private final JButton calculateButton = new JButton("Розрахувати");
    private final JButton clearButton = new JButton("Очистити");
    private final JLabel resultLabel = new JLabel(
            "Загальна сума: — | Сума на особу: —", SwingConstants.CENTER);

    public TipCalculatorApp() {
        super("Калькулятор чайових та розрахунку чека (Варіант 3)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel titleLabel = new JLabel("Калькулятор чайових та чека", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        rootPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Вхідні параметри"),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        formPanel.add(new JLabel("Сума чека:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(billField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        formPanel.add(new JLabel("Відсоток чайових:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(tipCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        formPanel.add(new JLabel("Кількість осіб:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        formPanel.add(peopleField, gbc);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        buttonsPanel.add(calculateButton);
        buttonsPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonsPanel, gbc);

        rootPanel.add(formPanel, BorderLayout.CENTER);

        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        resultLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 195)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        rootPanel.add(resultLabel, BorderLayout.SOUTH);

        add(rootPanel);

        calculateButton.addActionListener(e -> calculateTip());
        clearButton.addActionListener(e -> clearForm());
        peopleField.addActionListener(e -> calculateTip());

        setMinimumSize(new Dimension(430, 270));
        pack();
        setLocationRelativeTo(null);
    }

    private void calculateTip() {
        String billText = billField.getText().trim().replace(',', '.');
        String peopleText = peopleField.getText().trim();

        if (billText.isEmpty() || peopleText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Заповніть поля «Сума чека» та «Кількість осіб».",
                    "Помилка введення",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        double billAmount;
        int peopleCount;

        try {
            billAmount = Double.parseDouble(billText);
            peopleCount = Integer.parseInt(peopleText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Введіть коректні числові значення: сума чека — число, кількість осіб — ціле число.",
                    "Некоректний формат даних",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (Double.isNaN(billAmount) || Double.isInfinite(billAmount) || billAmount <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Сума чека має бути додатним числом (більшим за 0).",
                    "Помилка значення",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (peopleCount <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Кількість осіб має бути цілим додатним числом (≥ 1).",
                    "Помилка значення",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String selectedTip = (String) tipCombo.getSelectedItem();
        int tipPercent = Integer.parseInt(selectedTip.replace("%", ""));
        double tipAmount = billAmount * (tipPercent / 100.0);
        double totalAmount = billAmount + tipAmount;
        double perPersonAmount = totalAmount / peopleCount;

        resultLabel.setText(String.format(
                Locale.US,
                "Чайові (%d%%): %.2f | Загальна сума: %.2f | На особу: %.2f",
                tipPercent, tipAmount, totalAmount, perPersonAmount
        ));
    }

    private void clearForm() {
        billField.setText("");
        tipCombo.setSelectedIndex(0);
        peopleField.setText("");
        resultLabel.setText("Загальна сума: — | Сума на особу: —");
        billField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TipCalculatorApp().setVisible(true));
    }
}
