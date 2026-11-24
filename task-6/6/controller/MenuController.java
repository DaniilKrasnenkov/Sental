package controller;

import view.Builder;
import view.Navigator;

import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuController {
    private Builder builder;
    private Navigator navigator;
    boolean work;
    private Scanner scanner;

    public MenuController(Navigator navigator) {
        this.navigator = navigator;
        this.work = true;
        this.scanner = new Scanner(System.in);
    }

    public int in() {
        int a = scanner.nextInt();
            return a;
    }

        public void start () {
            while (work) {
                navigator.printMenu();
                try {
                    int choice = in();

                    if (choice == 0) {
                        work = false;
                    } else if (choice >= 1 && choice <= navigator.getCurrentMenu().getMenuitems().size()) {
                        navigator.getCurrentMenu().getMenuitems().get(choice - 1).doAction();
                    } else {
                        System.out.println("Нет такого пункта");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка ввода: нужно ввести целое число");
                } catch (DateTimeParseException e) {
                    System.out.println("Ошибка ввода: введите дату в формате ГГГГ-ММ-ДД");
                } catch (RuntimeException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }

            }
        }
}