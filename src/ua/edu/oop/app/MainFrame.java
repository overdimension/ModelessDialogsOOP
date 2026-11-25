package ua.edu.oop.app;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainFrame extends JFrame {
    private final JTextArea logArea;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public MainFrame() {
        super("Немодальні діалогові вікна");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null); //Центруємо на екрані

        //Ініціалізація текстового поля для журналу подій
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        logArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(logArea);
        add(scrollPane, BorderLayout.CENTER);

        //Створення головного меню
        initMenuBar();

        appendLog("Програму запущено. Оберіть потрібне вікно в меню \"Вікно\".");
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu windowMenu = new JMenu("Вікно");

        JMenuItem converterItem = new JMenuItem("Конвертер систем числення");
        converterItem.addActionListener(e ->
                appendLog("[Заглушка] Запит на створення: Конвертер систем числення"));

        JMenuItem geometryItem = new JMenuItem("Геометричний калькулятор");
        geometryItem.addActionListener(e ->
                appendLog("[Заглушка] Запит на створення: Геометричний калькулятор"));

        JMenuItem notesItem = new JMenuItem("Швидкі нотатки");
        notesItem.addActionListener(e ->
                appendLog("[Заглушка] Запит на створення: Швидкі нотатки"));

        JMenuItem closeAllItem = new JMenuItem("Закрити всі вікна");
        closeAllItem.addActionListener(e ->
                appendLog("[Заглушка] Запит на закриття всіх відкритих діалогів"));

        JMenuItem exitItem = new JMenuItem("Вихід");
        exitItem.addActionListener(e -> System.exit(0));

        windowMenu.add(converterItem);
        windowMenu.add(geometryItem);
        windowMenu.add(notesItem);
        windowMenu.addSeparator();
        windowMenu.add(closeAllItem);
        windowMenu.addSeparator();
        windowMenu.add(exitItem);

        menuBar.add(windowMenu);
        setJMenuBar(menuBar);
    }

    /**
     * Додає рядок із часовою міткою до журналу головного вікна
     */
    public void appendLog(String message) {
        String time = LocalTime.now().format(timeFormatter);
        logArea.append("[" + time + "] " + message + "\n");
        //Автопрокрутка до останнього рядка
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}