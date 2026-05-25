package Checkbox;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CheckBoxDemo extends JFrame implements ItemListener {

    private final JTextField field;
    private final JCheckBox bold, italic, pink;

    public CheckBoxDemo() {

        super("Check Box Demo");

        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 20));

        
        field = new JTextField("", 30);
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        field.setBackground(Color.WHITE);
        add(field);

       
        bold = new JCheckBox("Bold");
        italic = new JCheckBox("Italic");
        pink = new JCheckBox("Pink BG");

        Font cbFont = new Font("Times new roman", Font.BOLD, 14);
        bold.setFont(cbFont);
        italic.setFont(cbFont);
        pink.setFont(cbFont);

        add(bold);
        add(italic);
        add(pink);

        bold.addItemListener(this);
        italic.addItemListener(this);
        pink.addItemListener(this);

        
        setSize(400, 200);

     
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {

        int style = Font.PLAIN;

        if (bold.isSelected())
            style += Font.BOLD;

        if (italic.isSelected())
            style += Font.ITALIC;

        field.setFont(new Font("Serif", style, 16));

        if (pink.isSelected())
            field.setBackground(Color.PINK);
        else
            field.setBackground(Color.WHITE);
    }

    public static void main(String[] args) {
        new CheckBoxDemo();
    }
}