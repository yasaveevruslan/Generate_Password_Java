package RoboSimJava;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("генератор паролей");
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.CYAN);


        JTextField lengthPassword = new JTextField();
        lengthPassword.setBounds(150, 50, 300, 70);
        frame.add(lengthPassword);

        JLabel name = new JLabel("Длина пароля");
        name.setBounds(20, 50, 120, 70);
        frame.add(name);

        JTextField password = new JTextField();
        password.setBounds(150, 220, 300, 70);
        frame.add(password);

        JButton generate = new JButton("Сгенерировать пароль");
        generate.setBounds(150, 320, 300, 70);
        frame.add(generate);

        generate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                password.setText(generatePassword(Integer.parseInt(lengthPassword.getText())));
            }
        });


        frame.setVisible(true);
    }


    private static String generatePassword(int length) {
        String[] elements = new String[]{"q", "w", "e", "r", "t", "y", "u", "i", "o", "p",
                "a", "s", "d", "f", "g", "h", "j", "k", "l",
                "z", "x", "c", "v", "b", "n", "m",
                "1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};

        String password = "";

        for (int i = 0; i < length; i++) {
            password += elements[(int) (Math.random() * elements.length)];
        }

        return password;
    }
}