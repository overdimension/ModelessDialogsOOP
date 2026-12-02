package ua.edu.oop.app;

import ua.edu.oop.library.MyDialog;

import javax.swing.*;
import java.awt.*;

/**
 * Конкретна реалізація немодального діалогового вікна (спадкоємець MyDialog).
 * Забезпечує ведення текстових нотаток та відправлення їх у журнал головного вікна.
 */
public class NotesDialog extends MyDialog {
    private JTextField topicField;
    private JTextArea noteArea;

    public NotesDialog(Frame owner, int dialogId) {
        super(owner, "Швидкі нотатки", dialogId);
    }

    @Override
    protected void initComponents() {
        JPanel container = new JPanel(new BorderLayout(8, 8));
        container.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        //Верхня панель із темою нотатки
        JPanel topPanel = new JPanel(new BorderLayout(8, 0));
        topPanel.add(new JLabel("Тема:"), BorderLayout.WEST);
        topicField = new JTextField("Нотатка #" + getDialogId(), 20);
        topPanel.add(topicField, BorderLayout.CENTER);
        container.add(topPanel, BorderLayout.NORTH);

        //Центральна багаторядкова область тексту
        noteArea = new JTextArea(6, 28);
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        noteArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(noteArea);
        container.add(scrollPane, BorderLayout.CENTER);

        //Нижня панель із кнопками керування
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        JButton sendBtn = new JButton("Записати в журнал");
        sendBtn.addActionListener(e -> sendNoteToLog());

        JButton clearBtn = new JButton("Очистити");
        clearBtn.addActionListener(e -> noteArea.setText(""));

        JButton closeBtn = new JButton("Закрити");
        closeBtn.addActionListener(e -> closeDialog());

        buttonPanel.add(sendBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(closeBtn);
        container.add(buttonPanel, BorderLayout.SOUTH);

        add(container, BorderLayout.CENTER);
    }

    private void sendNoteToLog() {
        String topic = topicField.getText().trim();
        String text = noteArea.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Текст нотатки порожній!", "Попередження", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String formattedTopic = topic.isEmpty() ? "Без теми" : topic;
        String singleLineText = text.replaceAll("\\s+", " ");
        notifyAction("Нотатка [" + formattedTopic + "]: " + singleLineText);
    }

    @Override
    protected void onCleanup() {
        noteArea.setText("");
    }
}