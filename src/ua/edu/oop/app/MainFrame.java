package ua.edu.oop.app;

import ua.edu.oop.library.DialogEventListener;
import ua.edu.oop.library.DialogLimitExceededException;
import ua.edu.oop.library.DialogManager;
import ua.edu.oop.library.MyDialog;

import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainFrame extends JFrame implements DialogEventListener {
    private final JTextArea logArea;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final DialogManager dialogManager;

    public MainFrame() {
        super("Курсова робота ООП — Немодальні діалогові вікна (Java)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 480);
        setLocationRelativeTo(null);

        //Ініціалізуємо менеджер немодальних вікон з нашої бібліотеки
        dialogManager = new DialogManager();
        dialogManager.addGlobalListener(this);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        logArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(logArea);
        add(scrollPane, BorderLayout.CENTER);

        initMenuBar();

        appendLog("Програму запущено. Максимум одночасних вікон: " + DialogManager.MAX_DIALOGS);
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu windowMenu = new JMenu("Вікно");

        JMenuItem converterItem = new JMenuItem("Конвертер систем числення");
        converterItem.addActionListener(e -> openConverterDialog());

        JMenuItem geometryItem = new JMenuItem("Геометричний калькулятор");
        geometryItem.addActionListener(e -> openGeometryDialog());

        JMenuItem notesItem = new JMenuItem("Швидкі нотатки");
        notesItem.addActionListener(e -> openNotesDialog());

        JMenuItem closeAllItem = new JMenuItem("Закрити всі вікна");
        closeAllItem.addActionListener(e -> {
            int count = dialogManager.getActiveCount();
            if (count == 0) {
                appendLog("Немає відкритих діалогових вікон.");
            } else {
                dialogManager.closeAll();
                appendLog("Усі діалогові вікна (" + count + " шт.) закрито.");
            }
        });

        JMenuItem exitItem = new JMenuItem("Вихід");
        exitItem.addActionListener(e -> {
            dialogManager.closeAll();
            System.exit(0);
        });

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

    private void openConverterDialog() {
        int id = dialogManager.allocateNextId();
        openManagedDialog(new ConverterDialog(this, id));
    }

    private void openGeometryDialog() {
        int id = dialogManager.allocateNextId();
        openManagedDialog(new GeometryDialog(this, id));
    }

    private void openNotesDialog() {
        int id = dialogManager.allocateNextId();
        openManagedDialog(new NotesDialog(this, id));
    }

    private void openManagedDialog(MyDialog dialog) {
        try {
            dialogManager.registerAndShow(dialog);
        } catch (DialogLimitExceededException ex) {
            appendLog("[ПОМИЛКА ЛІМІТУ] " + ex.getMessage());
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Обмеження бібліотеки",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public void appendLog(String message) {
        String time = LocalTime.now().format(timeFormatter);
        logArea.append("[" + time + "] " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    @Override
    public void onDialogAction(MyDialog source, String message) {
        appendLog("[Вікно #" + source.getDialogId() + "] " + message);
    }

    @Override
    public void onDialogClosed(MyDialog source) {
        appendLog("[Вікно #" + source.getDialogId() + "] Закрито (залишилось активних: "
                + dialogManager.getActiveCount() + "/" + DialogManager.MAX_DIALOGS + ")");
    }
}