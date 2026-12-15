package controller;

import view.ConsoleInput;
import view.Navigator;

public class MenuController {

    private final Navigator navigator;
    private final ConsoleInput input;

    public MenuController(Navigator navigator, ConsoleInput input) {
        this.navigator = navigator;
        this.input = input;
    }

    public void start() {
        while (true) {
            navigator.printMenu();

            if (!input.hasNextLine()) {
                System.out.println("\nВвод завершён.");
                return;
            }

            try {
                int choice = input.readInt("");

                if (choice == 0) {
                    System.out.println("Программа завершена.");
                    return;
                }

                int size = navigator.getCurrentMenu().getMenuitems().size();

                if (choice < 1 || choice > size) {
                    System.out.println("Такого пункта меню нет.");
                    continue;
                }

                navigator.getCurrentMenu()
                        .getMenuitems()
                        .get(choice - 1)
                        .doAction();

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}