package project1;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
                public class Start {

                    JFrame frame = new JFrame(); // the main window
                    RoundedTextField field = new RoundedTextField(0, 20); // label style field
                    RoundedTextField nameField = new RoundedTextField(20, 20); // input field
                    JButton start = new JButton(); // start button

                    public Start(){
                        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // close app on exit
                        frame.setSize(650 ,650); // window size
                        frame.getContentPane().setBackground(new Color(48, 25, 52)); // background color
                        frame.setLayout(null); // no layout manager
                        frame.setResizable(false); // fixed size

                        // title label
                        JLabel title = new JLabel("Quiz Game"); // title text
                        title.setForeground(new Color(236, 240, 241)); // title color
                        title.setFont(new Font("Arial", Font.BOLD, 36)); // title font
                        title.setHorizontalAlignment(SwingConstants.CENTER); // center title
                        title.setBounds(0, 20, 650, 40); // title position
                        frame.add(title); // add title

                        // field as prompt
                        field.setBounds(115 , 80 , 420 , 64 ); // prompt position
                        field.setBackground(new Color(68, 45, 74)); // prompt bg
                        field.setBorderColor(new Color(231, 76, 60)); // prompt border
                        field.setStrokeSize(2); // prompt border size
                        field.setForeground(new Color(236, 240, 241)); // text color
                        field.setCaretColor(new Color(236, 240, 241)); // caret color
                        field.setFont(new Font("Arial", Font.PLAIN, 24)); // font
                        field.setEditable(false); // not editable
                        field.setHorizontalAlignment(JTextField.CENTER); // center text
                        field.setFocusable(false); // no focus
                        field.setText("Enter your name:"); // prompt text
                        frame.add(field); // add prompt

                        final String placeholder = "Your name..."; // placeholder text

                        // name input
                        nameField.setBounds(125, 170, 400, 56); // input position
                        nameField.setBackground(new Color(236, 240, 241)); // input bg
                        nameField.setForeground(new Color(150, 150, 150)); // placeholder color
                        nameField.setCaretColor(new Color(231, 76, 60)); // caret color
                        nameField.setFont(new Font("Arial", Font.PLAIN, 22)); // font
                        nameField.setBorderColor(new Color(231, 76, 60)); // border color
                        nameField.setStrokeSize(2); // border size
                        nameField.setText(placeholder); // set placeholder
                        nameField.addFocusListener(new FocusAdapter() { // focus behavior
                            @Override
                            public void focusGained(FocusEvent e) {
                                if (nameField.getText().equals(placeholder)) { // if placeholder shown
                                    nameField.setText(""); // clear text
                                    nameField.setForeground(new Color(48, 25, 52)); // normal text color
                                }
                            }

                            @Override
                            public void focusLost(FocusEvent e) {
                                if (nameField.getText().trim().isEmpty()) { // if empty
                                    nameField.setText(placeholder); // restore placeholder
                                    nameField.setForeground(new Color(150, 150, 150)); // placeholder color
                                }
                            }
                        });
                        frame.add(nameField); // add input

                        // start button
                        start.setBounds(225, 240, 200, 52); // button position
                        start.setText("Start"); // button text
                        start.setFont(new Font("Arial", Font.BOLD, 18)); // font
                        start.setBackground(new Color(26, 188, 156)); // bg color
                        start.setForeground(Color.WHITE); // text color
                        start.setFocusPainted(false); // no focus paint
                        start.setCursor(new Cursor(Cursor.HAND_CURSOR)); // hand cursor

                        start.addMouseListener(new java.awt.event.MouseAdapter() { // hover effect
                            @Override
                            public void mouseEntered(java.awt.event.MouseEvent evt) {
                                start.setBackground(new Color(22, 160, 133)); // hover color
                            }

                            @Override
                            public void mouseExited(java.awt.event.MouseEvent evt) {
                                start.setBackground(new Color(26, 188, 156)); // normal color
                            }
                        });
                        start.addActionListener(new ActionListener() { // click action
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                String userName = nameField.getText().trim(); // read name
                                if (userName.isEmpty() || userName.equals(placeholder)) { // check name
                                    JOptionPane.showMessageDialog(frame, "Please enter your name.", "Name required", JOptionPane.WARNING_MESSAGE); // show error
                                    return; // stop here
                                }
                                if (ProgressManager.hasProgress(userName)) {
                                    int option = JOptionPane.showConfirmDialog(frame, "Progress found for " + userName + ". Do you want to restart from the beginning?", "Restart Quiz", JOptionPane.YES_NO_OPTION);
                                    if (option == JOptionPane.YES_OPTION) {
                                        ProgressManager.resetProgress(userName);
                                    }
                                }
                                new Quiz(userName); // open quiz with name
                                frame.dispose(); // close this window
                            }
                        });
                        frame.getRootPane().setDefaultButton(start); // Enter key triggers start
                        frame.add(start); // add button

                        // quit button
                        JButton quit = new JButton("Quit"); // quit button
                        quit.setBounds(560, 560, 70, 30); // position
                        quit.setBackground(new Color(189, 195, 199)); // bg color
                        quit.setForeground(new Color(48, 25, 52)); // text color
                        quit.setFocusPainted(false); // no focus paint
                        quit.addActionListener(ev -> System.exit(0)); // exit on click
                        frame.add(quit); // add quit

                        // footer
                        JLabel footer = new JLabel("Good luck!"); // footer text
                        footer.setForeground(new Color(189, 195, 199)); // footer color
                        footer.setFont(new Font("Arial", Font.ITALIC, 12)); // footer font
                        footer.setBounds(10, 560, 200, 20); // position
                        frame.add(footer); // add footer

                        frame.setLocationRelativeTo(null); // center window on screen
                        frame.setVisible(true); // show window
                    }

                }
