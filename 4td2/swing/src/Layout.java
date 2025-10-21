import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Layout extends JFrame {

    public Layout() {
        super( "Not Hello World" );
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 300);
        setLocation(50,50);
        setLayout(new FlowLayout());

        for(int i=0; i<10; i++)
            add(new JButton("baton"+(i+1)));

        setVisible(true);
    }

}
