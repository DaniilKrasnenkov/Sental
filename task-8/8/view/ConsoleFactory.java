package view;
public class ConsoleFactory implements UIFactory {
    @Override
    public Menu createMenu(String title){
        return new Menu(title);
    }

    @Override
    public MenuItem createMenuItem(IAction action, String title){
        return new MenuItem(action, title);
    }

}
