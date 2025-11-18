
import javax.swing.*;
import java.awt.event.*;


public class Formularz {
    public static void main(String[] args) {

        JFrame okno = new JFrame("Formularz");
        okno.setSize(250, 150);
        okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        okno.setLayout(null);
        JTextField poleWiek = new JTextField();
        poleWiek.setBounds(20, 20, 80, 25);
        JCheckBox zgoda = new JCheckBox("Akceptuję");
        zgoda.setBounds(20, 50, 150, 25);

        JButton przycisk = new JButton("Zatwierdź");
        przycisk.setBounds(20, 80, 100, 25);


        okno.add(poleWiek);

        okno.add(zgoda);
        okno.add(przycisk);

        przycisk.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                    int wiek = Integer.parseInt(poleWiek.getText());
                    if (wiek >= 18 && zgoda.isSelected()) {
                        JOptionPane.showMessageDialog(okno, "Rejestracja pomyślna!");
                    }
                    else {
                        JOptionPane.showMessageDialog(okno, "Wymagany wiek 18+ i akceptacja regulaminu!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(okno, "Wpisz poprawny wiek!");}
            }
         });

        okno.setVisible(true);
    }

}


