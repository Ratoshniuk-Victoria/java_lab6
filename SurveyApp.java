
import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class SurveyApp extends JFrame {
    private final JRadioButton q1Opt1 = new JRadioButton("Java SE / Swing");
    private final JRadioButton q1Opt2 = new JRadioButton("JavaFX / Web");
    private final JRadioButton q1Opt3 = new JRadioButton("Системне / прикладне ПЗ");
    private final ButtonGroup q1Group = new ButtonGroup();

    private final JRadioButton q2Opt1 = new JRadioButton("Щодня");
    private final JRadioButton q2Opt2 = new JRadioButton("Кілька разів на тиждень");
    private final JRadioButton q2Opt3 = new JRadioButton("Лише під час лабораторних");
    private final ButtonGroup q2Group = new ButtonGroup();

    private final JCheckBox interestAlgo = new JCheckBox("Алгоритми та структури даних");
    private final JCheckBox interestGui = new JCheckBox("Графічні інтерфейси (GUI)");
    private final JCheckBox interestDb = new JCheckBox("Бази даних та мережі");
    private final JCheckBox interestTesting = new JCheckBox("Тестування та архітектура ПЗ");

    private final JTextArea reviewArea = new JTextArea(4, 28);
    private final JButton submitButton = new JButton("Надіслати");
    private final JButton resetButton = new JButton("Скинути");

    public SurveyApp() {
        super("Анкета опитування / Тестування (Варіант 3)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        q1Group.add(q1Opt1);
        q1Group.add(q1Opt2);
        q1Group.add(q1Opt3);

        q2Group.add(q2Opt1);
        q2Group.add(q2Opt2);
        q2Group.add(q2Opt3);

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel titleLabel = new JLabel("Анкета опитування студентів", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        rootPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JPanel q1Panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        q1Panel.setBorder(BorderFactory.createTitledBorder("1. Обов'язкове питання: Який напрям розробки вам ближчий?"));
        q1Panel.add(q1Opt1);
        q1Panel.add(q1Opt2);
        q1Panel.add(q1Opt3);
        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(q1Panel, gbc);

        JPanel q2Panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        q2Panel.setBorder(BorderFactory.createTitledBorder("2. Обов'язкове питання: Як часто ви практикуєте програмування на Java?"));
        q2Panel.add(q2Opt1);
        q2Panel.add(q2Opt2);
        q2Panel.add(q2Opt3);
        gbc.gridy = 1;
        centerPanel.add(q2Panel, gbc);

        JPanel interestsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        interestsPanel.setBorder(BorderFactory.createTitledBorder("3. Сфери інтересів"));
        interestsPanel.add(interestAlgo);
        interestsPanel.add(interestGui);
        interestsPanel.add(interestDb);
        interestsPanel.add(interestTesting);
        gbc.gridy = 2;
        centerPanel.add(interestsPanel, gbc);

        reviewArea.setLineWrap(true);
        reviewArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(reviewArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("4. Відгук або коментар"));
        gbc.gridy = 3;
        centerPanel.add(scrollPane, gbc);

        rootPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        bottomPanel.add(submitButton);
        bottomPanel.add(resetButton);
        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(rootPanel);

        submitButton.addActionListener(e -> handleSubmit());
        resetButton.addActionListener(e -> resetForm());

        setMinimumSize(new Dimension(560, 460));
        pack();
        setLocationRelativeTo(null);
    }

    private String getSelectedText(JRadioButton... buttons) {
        for (JRadioButton b : buttons) {
            if (b.isSelected()) {
                return b.getText();
            }
        }
        return null;
    }

    private void handleSubmit() {
        String ans1 = getSelectedText(q1Opt1, q1Opt2, q1Opt3);
        String ans2 = getSelectedText(q2Opt1, q2Opt2, q2Opt3);

        if (ans1 == null || ans2 == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Будь ласка, дайте відповідь на обидва обов'язкові запитання (пункти 1 та 2).",
                    "Неповна анкета",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<String> selectedInterests = new ArrayList<>();
        if (interestAlgo.isSelected()) selectedInterests.add(interestAlgo.getText());
        if (interestGui.isSelected()) selectedInterests.add(interestGui.getText());
        if (interestDb.isSelected()) selectedInterests.add(interestDb.getText());
        if (interestTesting.isSelected()) selectedInterests.add(interestTesting.getText());

        String interestsSummary = selectedInterests.isEmpty()
                ? "не обрано"
                : String.join(", ", selectedInterests) + " (обрано: " + selectedInterests.size() + " з 4)";

        String reviewText = reviewArea.getText().trim();
        if (reviewText.isEmpty()) {
            reviewText = "(відгук не додано)";
        }

        String stats = "=== СТАТИСТИКА ТА ПІДСУМОК АНКЕТИ ===\n\n"
                + "• Обов'язкові запитання виконано: 2 / 2 (100%)\n"
                + "• Відповідь на запитання 1: " + ans1 + "\n"
                + "• Відповідь на запитання 2: " + ans2 + "\n"
                + "• Сфери інтересів: " + interestsSummary + "\n"
                + "• Відгук: " + reviewText + "\n";

        showResultDialog(stats);
    }

    private void showResultDialog(String statsText) {
        JDialog dialog = new JDialog(this, "Статистика відповідей", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setLayout(new BorderLayout(10, 10));

        JTextArea area = new JTextArea(statsText, 12, 44);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JButton closeBtn = new JButton("Закрити");
        closeBtn.addActionListener(ev -> dialog.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(closeBtn);

        dialog.add(new JScrollPane(area), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void resetForm() {
        q1Group.clearSelection();
        q2Group.clearSelection();
        interestAlgo.setSelected(false);
        interestGui.setSelected(false);
        interestDb.setSelected(false);
        interestTesting.setSelected(false);
        reviewArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SurveyApp().setVisible(true));
    }
}
