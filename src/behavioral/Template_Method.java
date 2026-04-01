package behavioral;

import static sun.java2d.cmm.ProfileDataVerifier.verify;

//Процес оновлення macOS (Завантаження -> Перевірка -> Встановлення).

abstract class OSUpdate {
    final void update() { download(); verify(); install(); }

    private void verify() {
    }

    private void download() {
    }

    abstract void install(); // Кожна ОС встановлюється по-своєму
}