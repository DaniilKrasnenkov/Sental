package view;

public class Navigator {
    private Menu currentMenu;
    public void printMenu() {
        System.out.println("\n " + this.currentMenu.getName() + "  ");
        int i = 1;
        for (MenuItem menuitem : this.currentMenu.getMenuitems()) {
            System.out.println(i++ + ". " + menuitem.getTitle());
        }
        System.out.println("0. Выход из программы");
        System.out.print("Выберите пункт: ");
    }

    public void navigate(Menu menu) {
        setCurrentMenu(menu);
    }

    public void setCurrentMenu(Menu m) {
        this.currentMenu = m;
    }

    public Menu getCurrentMenu() {
        return currentMenu;
    }
}
