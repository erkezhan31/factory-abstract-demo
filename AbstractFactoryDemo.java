package abstractfactory;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        GUIFactory windowsUI = new WinFactory();
        windowsUI.createButton().paint();
        windowsUI.createCheckbox().paint();

        GUIFactory macUI = new MacFactory();
        macUI.createButton().paint();
        macUI.createCheckbox().paint();
    }
}
