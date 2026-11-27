package ua.edu.oop.library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Базовий абстрактний клас немодального діалогового вікна бібліотеки.
 * Інкапсулює налаштування немодальності, управління життєвим циклом
 * та механізм сповіщення слухачів про події й закриття вікна.
 */
public abstract class MyDialog extends JDialog {
    private final int dialogId;
    private final List<DialogEventListener> listeners = new ArrayList<>();
    private boolean isClosed = false;

    /**
     * Конструктор немодального діалогового вікна.
     *
     * @param owner    батьківське вікно (Frame)
     * @param title    заголовок діалогового вікна
     * @param dialogId унікальний числовий ідентифікатор екземпляра вікна
     */
    public MyDialog(Frame owner, String title, int dialogId) {
        // ModalityType.MODELESS гарантує, що вікно не блокує роботу з іншими вікнами
        super(owner, title + " [#" + dialogId + "]", ModalityType.MODELESS);
        this.dialogId = dialogId;

        configureWindow();
    }

    /**
     * Базове налаштування параметрів вікна та перехоплення події закриття.
     */
    private void configureWindow() {
        // Вимикаємо автоматичне закриття, щоб централізовано пройти через closeDialog()
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                closeDialog();
            }
        });
    }

    /**
     * Шаблонний метод ініціалізації та відображення діалогового вікна.
     * Викликає абстрактний метод побудови елементів керування спадкоємця.
     */
    public final void initializeAndShow() {
        initComponents();
        pack();
        setMinimumSize(getSize());
        // Невелике зміщення кожного нового вікна каскадом, щоб вони не перекривали одне одного повністю
        int offset = (dialogId % 10) * 25;
        if (getOwner() != null) {
            Point ownerLoc = getOwner().getLocation();
            setLocation(ownerLoc.x + 50 + offset, ownerLoc.y + 50 + offset);
        } else {
            setLocationRelativeTo(null);
        }
        setVisible(true);
    }

    /**
     * Абстрактний метод, у якому класи-спадкоємці створюють та розміщують
     * свої елементи керування (кнопки, поля введення, мітки тощо).
     */
    protected abstract void initComponents();

    /**
     * Абстрактний метод для звільнення специфічних ресурсів спадкоємця перед знищенням.
     */
    protected abstract void onCleanup();

    /**
     * Коректне закриття та знищення немодального вікна.
     */
    public final void closeDialog() {
        if (isClosed) {
            return;
        }
        isClosed = true;
        onCleanup();
        notifyClosed();
        dispose(); // Звільняє ресурси графічної підсистеми ОС
    }

    public int getDialogId() {
        return dialogId;
    }

    public void addDialogEventListener(DialogEventListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeDialogEventListener(DialogEventListener listener) {
        listeners.remove(listener);
    }

    /**
     * Допоміжний метод для спадкоємців: передає результат роботи вікна всім підписникам.
     */
    protected void notifyAction(String message) {
        for (DialogEventListener listener : new ArrayList<>(listeners)) {
            listener.onDialogAction(this, message);
        }
    }

    private void notifyClosed() {
        for (DialogEventListener listener : new ArrayList<>(listeners)) {
            listener.onDialogClosed(this);
        }
    }
}