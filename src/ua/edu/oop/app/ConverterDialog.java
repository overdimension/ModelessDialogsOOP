package ua.edu.oop.app;

import ua.edu.oop.library.MyDialog;

import javax.swing.*;
import java.awt.*;

/**
 * Конкретна реалізація немодального діалогового вікна (спадкоємець MyDialog).
 * Виконує переведення цілого десяткового числа у двійкову, вісімкову та шістнадцяткову системи.
 */
public class ConverterDialog extends MyDialog {
    private JTextField inputField;
    private JLabel binResultLabel;
    private JLabel octResultLabel;
    private JLabel hexResultLabel;

    public ConverterDialog(Frame owner, int dialogId) {
        super(owner, "Конвертер систем числення", dialogId);
    }

    @Override
    protected void initComponents() {
        JPanel mainPanel = new JPanel(new GridLayout(5, 2, 10, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        mainPanel.add(new JLabel("Десяткове число (Dec):"));
        inputField = new JTextField("255", 12);
        mainPanel.add(inputField);

        mainPanel.add(new JLabel("Двійкова (Bin):"));
        binResultLabel = new JLabel("-");
        binResultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        mainPanel.add(binResultLabel);

        mainPanel.add(new JLabel("Вісімкова (Oct):"));
        octResultLabel = new JLabel("-");
        octResultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        mainPanel.add(octResultLabel);

        mainPanel.add(new JLabel("Шістнадцяткова (Hex):"));
        hexResultLabel = new JLabel("-");
        hexResultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        mainPanel.add(hexResultLabel);

        JButton convertBtn = new JButton("Конвертувати");
        convertBtn.addActionListener(e -> performConversion());

        JButton closeBtn = new JButton("Закрити");
        closeBtn.addActionListener(e -> closeDialog());

        mainPanel.add(convertBtn);
        mainPanel.add(closeBtn);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void performConversion() {
        String raw = inputField.getText().trim();
        try {
            int value = Integer.parseInt(raw);
            String bin = Integer.toBinaryString(value);
            String oct = Integer.toOctalString(value);
            String hex = Integer.toHexString(value).toUpperCase();

            binResultLabel.setText(bin);
            octResultLabel.setText(oct);
            hexResultLabel.setText("0x" + hex);

            //Передаємо результат у головне вікно через механізм подій бібліотеки
            notifyAction("Конвертація Dec=" + value + " -> Bin=" + bin + ", Hex=0x" + hex);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Введіть коректне ціле число!",
                    "Помилка введення",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    @Override
    protected void onCleanup() {
        //Специфічні ресурси не потребують додаткового звільнення
    }
}