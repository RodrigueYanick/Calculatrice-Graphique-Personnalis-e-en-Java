package calculatrice;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JFrame;
import javax.swing.JPanel;

import outils.MyButton;
import outils.MyPanel;
import outils.MyTextField;

public class Calculator extends JFrame {

    private double reponse ;
    private String elements = "";
    private double value;
    private boolean isoperation = false;
    private String operateur; 
    private MyPanel container;
    public Calculator(){
        this.setTitle("Ma Calculatrice");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(330, 430);
        this.setLocationRelativeTo(null);
        this.setUndecorated(true);
        this.setLayout(new BorderLayout());
        container = new MyPanel(30);
        container.setBackground(Color.decode("#fcfcfc"));
        container.setLayout(new BorderLayout());
        this.add(container, BorderLayout.CENTER);
        this.setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
        initComportment();
        this.setVisible(true);
    }

    public void initComportment(){
        
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setPreferredSize(new Dimension(100, 100));
        // topPanel.setLayout(new BorderLayout());
        topPanel.setBackground(Color.decode("#fcfcfc"));
        MyTextField field = new MyTextField(20, "");
        field.setFont(new Font("Arial", Font.PLAIN, 25));
        field.setHorizontalAlignment(MyTextField.RIGHT);
        field.setEditable(true);
        field.setOpaque(false);
        field.setBorder(null);
        field.setBackground(Color.decode("#ededeb"));
        field.setForeground(Color.black);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.anchor =GridBagConstraints.CENTER;
        topPanel.add(field, gbc);
        field.setPreferredSize(new Dimension(300, 50));

        container.add(topPanel, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);

        JPanel operationsPanel = new JPanel();
        operationsPanel.setOpaque(false);
        operationsPanel.setPreferredSize(new Dimension(300, 300));

        GridBagConstraints gbc1 = new GridBagConstraints();
        gbc1.gridx = 0;
        gbc1.gridy = 0;
        gbc1.weightx = 1;
        gbc1.weighty = 1;
        gbc1.anchor =GridBagConstraints.CENTER;
        bottomPanel.add(operationsPanel, gbc1);

        operationsPanel.setLayout(new GridLayout(5,4, 10, 10));

        MyButton bouton1 = new MyButton("7", 10);
        MyButton bouton2 = new MyButton("8", 10);
        MyButton bouton3 = new MyButton("9", 10);
        MyButton bouton4 = new MyButton("/", 10);
        MyButton bouton5 = new MyButton("4", 10);
        MyButton bouton6 = new MyButton("5", 10);
        MyButton bouton7 = new MyButton("6", 10);
        MyButton bouton8 = new MyButton("x", 10);
        MyButton bouton9 = new MyButton("1", 10);
        MyButton bouton10 = new MyButton("2", 10);
        MyButton bouton11 = new MyButton("3", 10);
        MyButton bouton12 = new MyButton("-", 10);
        MyButton bouton13 = new MyButton("0", 10);
        MyButton bouton14 = new MyButton("00", 10);
        MyButton bouton15 = new MyButton(".", 10);
        MyButton bouton16 = new MyButton("+", 10);
        MyButton bouton17 = new MyButton("C", 10);
        MyButton bouton18 = new MyButton("del", 10);
        MyButton bouton19 = new MyButton("(-)", 10);
        MyButton bouton20 = new MyButton("=", 10);

        MyButton[] boutons = {
            bouton1, bouton2, bouton3, bouton4, bouton5, bouton6, bouton7, bouton8, bouton9, bouton10,
            bouton11, bouton12, bouton13, bouton14, bouton15, bouton16, bouton17, bouton18, bouton19, bouton20
        };
        MyButton[] operations = {
            bouton4, bouton8, bouton12, bouton16, bouton17, bouton18, bouton19, bouton20
        };
        MyButton[] nombres = {
            bouton1, bouton2, bouton3, bouton5, bouton6, bouton7, bouton9, bouton10,
            bouton11, bouton13, bouton14, bouton15
        };

        for (MyButton button : operations) {
            button.setBackground(Color.decode("#fcaa36"));
            button.setForeground(Color.WHITE);
        }

        for (MyButton button : boutons) {
            operationsPanel.add(button);
        }

        container.add(bottomPanel, BorderLayout.CENTER);

        for (MyButton myButton : nombres) {
            myButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){
                    String value = (myButton.getText());
                    elements = elements + value;
                    field.setText(elements);
                }
            });
        }

        for (MyButton myButton : operations) {
            myButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String operation = myButton.getText();

                    // Gestion de C (clear)
                    if (operation.equals("C")) {
                        reponse = 0;
                        value = 0;
                        elements = "";
                        operateur = "";
                        isoperation = false;
                        field.setText("");
                        return;
                    }

                    // Gestion de del (supprimer dernier caractère)
                    if (operation.equals("del")) {
                        if (!elements.isEmpty()) {
                            elements = elements.substring(0, elements.length() - 1);
                            field.setText(elements);
                        }
                        return;
                    }

                    // Gestion de (-) pour inverser le signe
                    if (operation.equals("(-)")) {
                        if (!elements.isEmpty()) {
                            if (elements.startsWith("-")) {
                                elements = elements.substring(1);
                            } else {
                                elements = "-" + elements;
                            }
                            field.setText(elements);
                        }
                        return;
                    }

                    // Si l'utilisateur clique sur "="
                    if (operation.equals("=")) {
                        if (!elements.isEmpty() && isoperation) {
                            double currentValue = Double.parseDouble(elements);
                            switch (operateur) {
                                case "+":
                                    reponse += currentValue;
                                    break;
                                case "-":
                                    reponse -= currentValue;
                                    break;
                                case "x":
                                    reponse *= currentValue;
                                    break;
                                case "/":
                                    if (currentValue != 0) {
                                        reponse /= currentValue;
                                    } else {
                                        field.setText("Erreur");
                                        return;
                                    }
                                    break;
                            }
                            field.setText(String.valueOf(reponse));
                            // elements = String.valueOf(reponse);
                            isoperation = false;
                            operateur = "";
                        }
                        return;
                    }

                    // Si on clique sur une opération (+, -, x, /)
                    if (!elements.isEmpty()) {
                        value = Double.parseDouble(elements);
                        reponse = value;
                        operateur = operation;
                        elements = "";
                        isoperation = true;
                        field.setText(reponse+"");
                    }
                }
            });
        }

    }


}
