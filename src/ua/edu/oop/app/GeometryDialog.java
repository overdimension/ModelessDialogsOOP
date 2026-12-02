package ua.edu.oop.app;

import ua.edu.oop.library.MyDialog;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;

/**
 * Конкретна реалізація немодального діалогового вікна (спадкоємець MyDialog).
 * Виконує обчислення площі та периметра обраної геометричної фігури.
 */
public class GeometryDialog extends MyDialog {
    private JComboBox<String> shapeComboBox;
    private JLabel param1Label;
    private JLabel param2Label;
    private JTextField param1Field;
    private JTextField param2Field;
    private JLabel areaResultLabel;
    private JLabel perimeterResultLabel;

    public GeometryDialog(Frame owner, int dialogId) {
        super(owner, "Геометричний калькулятор", dialogId);
    }

    @Override
    protected void initComponents() {
        JPanel mainPanel = new JPanel(new GridLayout(6, 2, 10, 8));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        mainPanel.add(new JLabel("Фігура:"));
        String[] shapes = {"Коло", "Прямокутник", "Прямокутний трикутник"};
        shapeComboBox = new JComboBox<>(shapes);
        shapeComboBox.addActionListener(e -> updateInputFields());
        mainPanel.add(shapeComboBox);

        param1Label = new JLabel("Радіус (R):");
        mainPanel.add(param1Label);
        param1Field = new JTextField("5", 10);
        mainPanel.add(param1Field);

        param2Label = new JLabel("Параметр 2:");
        mainPanel.add(param2Label);
        param2Field = new JTextField("10", 10);
        mainPanel.add(param2Field);

        mainPanel.add(new JLabel("Площа (S):"));
        areaResultLabel = new JLabel("-");
        areaResultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        mainPanel.add(areaResultLabel);

        mainPanel.add(new JLabel("Периметр / Довжина (P):"));
        perimeterResultLabel = new JLabel("-");
        perimeterResultLabel.setFont(new Font("Consolas", Font.BOLD, 13));
        mainPanel.add(perimeterResultLabel);

        JButton calcBtn = new JButton("Обчислити");
        calcBtn.addActionListener(e -> calculate());

        JButton closeBtn = new JButton("Закрити");
        closeBtn.addActionListener(e -> closeDialog());

        mainPanel.add(calcBtn);
        mainPanel.add(closeBtn);

        add(mainPanel, BorderLayout.CENTER);
        updateInputFields();
    }

    private void updateInputFields() {
        int index = shapeComboBox.getSelectedIndex();
        if (index == 0) { //Коло
            param1Label.setText("Радіус (R):");
            param2Label.setText("Не використовується:");
            param2Field.setEnabled(false);
        } else if (index == 1) { //Прямокутник
            param1Label.setText("Ширина (a):");
            param2Label.setText("Висота (b):");
            param2Field.setEnabled(true);
        } else { //Прямокутний трикутник
            param1Label.setText("Катет (a):");
            param2Label.setText("Катет (b):");
            param2Field.setEnabled(true);
        }
        areaResultLabel.setText("-");
        perimeterResultLabel.setText("-");
    }

    private void calculate() {
        try {
            int index = shapeComboBox.getSelectedIndex();
            double p1 = Double.parseDouble(param1Field.getText().trim().replace(',', '.'));
            if (p1 <= 0) {
                throw new IllegalArgumentException("Значення мають бути додатними.");
            }

            double area;
            double perimeter;
            String description;

            if (index == 0) { //Коло
                area = Math.PI * p1 * p1;
                perimeter = 2 * Math.PI * p1;
                description = String.format(Locale.US, "Коло (R=%.2f): S=%.2f, L=%.2f", p1, area, perimeter);
            } else {
                double p2 = Double.parseDouble(param2Field.getText().trim().replace(',', '.'));
                if (p2 <= 0) {
                    throw new IllegalArgumentException("Значення мають бути додатними.");
                }
                if (index == 1) { //Прямокутник
                    area = p1 * p2;
                    perimeter = 2 * (p1 + p2);
                    description = String.format(Locale.US, "Прямокутник (%.2f x %.2f): S=%.2f, P=%.2f", p1, p2, area, perimeter);
                } else { //Прямокутний трикутник
                    area = 0.5 * p1 * p2;
                    double hypotenuse = Math.hypot(p1, p2);
                    perimeter = p1 + p2 + hypotenuse;
                    description = String.format(Locale.US, "Прямок. трикутник (a=%.2f, b=%.2f): S=%.2f, P=%.2f", p1, p2, area, perimeter);
                }
            }

            areaResultLabel.setText(String.format(Locale.US, "%.4f", area));
            perimeterResultLabel.setText(String.format(Locale.US, "%.4f", perimeter));
            notifyAction(description);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введіть коректні числові параметри!", "Помилка введення", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Помилка даних", JOptionPane.WARNING_MESSAGE);
        }
    }

    @Override
    protected void onCleanup() {
        //Специфічні ресурси не потребують звільнення
    }
}