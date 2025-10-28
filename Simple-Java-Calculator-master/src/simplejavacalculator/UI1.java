package simplejavacalculator;

import javax.swing.*;
import java.awt.*;

public class UI1 {
    private final JFrame frame;

    private final JPanel panel;
    private JPanel panelSub1;
    private JPanel panelSub2;
    private JPanel panelSub3;
    private final JPanel panelSub4;
    private final JPanel panelSub5;
    private final JPanel panelSub6;
    private final JPanel panelSub7;
    private final JPanel panelSub8;

    private final JTextArea text;

    private final JButton but[], butAdd, butMinus, butMultiply, butDivide,
            butEqual, butCancel, butSquareRoot, butSquare, butOneDividedBy,
            butCos, butSin, butTan, butxpowerofy, butlog, butrate, butabs, butBinary, butln;
    private final Calculator calc;

    private final String[] buttonValue = {"0", "1", "2", "3", "4", "5", "6",
            "7", "8", "9"};


    private final Font font;
    private final Font textFont;
    private ImageIcon image;
    private BufferedImageCustom imageReturn;
    public void setFrame(){
        frame.setSize(450, 450);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setIconImage(image.getImage());
    }
    public void setPanel(){

    }
    public void setPanelSub1(){
        panelSub1 = new JPanel(new FlowLayout());
    }public void setPanelSub2(){
        panelSub2 = new JPanel(new FlowLayout());
    }public void setPanelSub3(){
        panelSub3 = new JPanel(new FlowLayout());
    }public void setPanelSub4(){

    }
    public void setPanelSub5(){

    }public void setPanelSub46(){

    }public void setPanelSub7(){

    }

    public String toString() {
        return "The UI was full complete";
    }
}
