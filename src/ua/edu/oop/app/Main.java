package ua.edu.oop.app;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Встановлюємо системний стиль оформлення вікон (Windows/macOS/Linux)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}