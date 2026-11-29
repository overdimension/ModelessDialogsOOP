package ua.edu.oop.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Менеджер керування немодальними діалоговими вікнами.
 * Відповідає за реєстрацію, обслуговування, контроль ліміту (до 10 вікон)
 * та коректне знищення екземплярів класів-спадкоємців MyDialog.
 */
public class DialogManager implements DialogEventListener {
    public static final int MAX_DIALOGS = 10;

    private final List<MyDialog> activeDialogs = new ArrayList<>();
    private final List<DialogEventListener> globalListeners = new ArrayList<>();
    private int nextDialogId = 1;

    /**
     * Генерує наступний унікальний ідентифікатор для нового вікна.
     */
    public int allocateNextId() {
        return nextDialogId++;
    }

    /**
     * Реєструє, ініціалізує та відображає немодальне діалогове вікно.
     *
     * @param dialog екземпляр класу-спадкоємця MyDialog
     * @throws DialogLimitExceededException якщо вже відкрито 10 вікон
     */
    public void registerAndShow(MyDialog dialog) throws DialogLimitExceededException {
        if (dialog == null) {
            throw new IllegalArgumentException("Об'єкт діалогового вікна не може бути null");
        }
        if (activeDialogs.size() >= MAX_DIALOGS) {
            // Знищуємо невідображений екземпляр, щоб не залишати витоків ресурсів
            dialog.dispose();
            throw new DialogLimitExceededException(MAX_DIALOGS);
        }

        activeDialogs.add(dialog);
        dialog.addDialogEventListener(this);
        dialog.initializeAndShow();

        notifyGlobalAction(dialog, "Вікно відкрито (активних вікон: " + activeDialogs.size() + "/" + MAX_DIALOGS + ")");
    }

    /**
     * Закриває та знищує всі відкриті немодальні діалогові вікна.
     */
    public void closeAll() {
        // Копіюємо список, оскільки closeDialog() викликає onDialogClosed(), який змінює activeDialogs
        List<MyDialog> copy = new ArrayList<>(activeDialogs);
        for (MyDialog dialog : copy) {
            dialog.closeDialog();
        }
    }

    /**
     * Повертає поточну кількість активних діалогових вікон.
     */
    public int getActiveCount() {
        return activeDialogs.size();
    }

    /**
     * Повертає незмінний список активних діалогових вікон.
     */
    public List<MyDialog> getActiveDialogs() {
        return Collections.unmodifiableList(activeDialogs);
    }

    public void addGlobalListener(DialogEventListener listener) {
        if (listener != null && !globalListeners.contains(listener)) {
            globalListeners.add(listener);
        }
    }

    public void removeGlobalListener(DialogEventListener listener) {
        globalListeners.remove(listener);
    }

    @Override
    public void onDialogAction(MyDialog source, String message) {
        notifyGlobalAction(source, message);
    }

    @Override
    public void onDialogClosed(MyDialog source) {
        activeDialogs.remove(source);
        source.removeDialogEventListener(this);
        for (DialogEventListener listener : new ArrayList<>(globalListeners)) {
            listener.onDialogClosed(source);
        }
    }

    private void notifyGlobalAction(MyDialog source, String message) {
        for (DialogEventListener listener : new ArrayList<>(globalListeners)) {
            listener.onDialogAction(source, message);
        }
    }
}