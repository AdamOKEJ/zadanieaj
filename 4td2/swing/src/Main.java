import java.awt.EventQueue;

public class Main {
    public static void main(String[] args) {


        Hello hello = new Hello();

        {
            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    new Hello();
                }
            });
        }
        Layout layout = new Layout();
        JPanel jPanel = new JPanel();
        Images images = new Images();
        Keyboard keyboard = new Keyboard();
        Mouse mouse = new Mouse();
        Buttons buttons = new Buttons();
        InputText inputText = new InputText();
    }
    }



