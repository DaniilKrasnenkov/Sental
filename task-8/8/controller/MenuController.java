package controller;

import di.Inject;

import view.ConsoleInput;
import view.Navigator;

public class MenuController {

    @Inject
    private Navigator navigator;
    @Inject
    private ConsoleInput input;

    public void start() {
        while (true) {
            navigator.printMenu();

            if (!input.hasNextLine()) {
                System.out.println("\nВвод завершён");
                return;
            }

            try {
                int choice = input.readInt("");

                if (choice == 0) {
                    System.out.println("Программа завершена");
                    return;
                }

                int size = navigator.getCurrentMenu().getMenuitems().size();

                if (choice < 1 || choice > size) {
                    System.out.println("Такого пункта меню нет");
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
