/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hradminsystem;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;

/**
 *
 * @author nooha
 */
public class HRAdminSystemDriver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        SwingUtilities.invokeLater(HRAdminSystemDriver::new);
    }

    public HRAdminSystemDriver() {
        newWindow();
    }

    private JFrame frame = new JFrame();
    private GraphicsConfiguration configuration = frame.getGraphicsConfiguration();
    private Insets insets = Toolkit.getDefaultToolkit().getScreenInsets(configuration);
    private Dimension dimsize = Toolkit.getDefaultToolkit().getScreenSize();
    private Dimension newdimsize = new Dimension((int) (dimsize.getWidth() - insets.left - insets.right), (int) (dimsize.getHeight() - insets.bottom - insets.top));
    Dimension jpaneldim = new Dimension((int) ((dimsize.getWidth() - insets.left - insets.right) * 0.95), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.95));
    private CardLayout cardlayout = new CardLayout();
    private JPanel mainJPanel = new JPanel(cardlayout, true);
    private JScrollPane scroll;
    private GridBagLayout gbl;
    private GridBagConstraints gbc;
    private ArrayList<JComponent> list;
    private double inset;
    private int gridnum;

    private void newWindow() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("HR Admin System");

        list = new ArrayList<>();

        JButton b1 = newButton("Produce Pay Report", 1);
        list.add(b1);
        JButton b2 = newButton("Manage Departments", 2);
        list.add(b2);
        JButton b3 = newButton("Manage Employees", 2);
        list.add(b3);
        JButton b4 = newButton2("List Departments");
        list.add(b4);
        JButton b5 = newButton2("List Employees");
        list.add(b5);
        JButton b6 = newButton2("Add a Department");
        list.add(b6);
        JButton b7 = newButton2("Add an Employee");
        list.add(b7);
        JButton b8 = newButton2("Update a Department");
        list.add(b8);
        JButton b9 = newButton2("Update an Employee");
        list.add(b9);
        JButton b10 = newButton2("Delete a Department");
        list.add(b10);
        JButton b11 = newButton2("Delete an Employee");
        list.add(b11);
        JButton b12 = newButton3("Clean Start", 1);
        list.add(b12);
        JButton b13 = newButton3("Exit", 1);
        list.add(b13);

        mainJPanel.add(newPanel("Main Menu", list), "Main Menu");

        list = new ArrayList<>();

        JButton b14 = newButton3("Exit", 2);
        list.add(b14);
        JButton b15 = newButton("Main Menu", 3);
        list.add(b15);
        JLabel l1 = newLabel("Enter the department name:");
        list.add(l1);
        JTextField f1 = newField();
        list.add(f1);
        JLabel l2 = newLabel("Enter the department location:");
        list.add(l2);
        JTextField f2 = newField();
        list.add(f2);
        JButton b16 = newButton2("Click to Add");
        list.add(b16);

        mainJPanel.add(newPanel2("Add a Department", list, 0), "Add a Department");

        list = new ArrayList<>();

        JButton b17 = newButton3("Exit", 2);
        list.add(b17);
        JButton b18 = newButton("Main Menu", 3);
        list.add(b18);
        JLabel l3 = newLabel("Enter the department ID for the department to be updated:​");
        list.add(l3);
        JTextField f3 = newField();
        list.add(f3);
        JButton b19 = newButton2("Click to update");
        list.add(b19);

        mainJPanel.add(newPanel2("Update a Department", list, 0), "Update a Department");

        list = new ArrayList<>();

        JButton b20 = newButton3("Exit", 2);
        list.add(b20);
        JButton b21 = newButton("Main Menu", 3);
        list.add(b21);
        JLabel l4 = newLabel("Select a value to be updated:");
        list.add(l4);
        strlist = new String[3];
        strlist[0] = "Department Name";
        strlist[1] = "Department Location";
        strlist[2] = "Department Head ID";
        JComboBox box1 = newComboBox(strlist);
        list.add(box1);
        JLabel l5 = newLabel("Enter the new value:");
        list.add(l5);
        JTextField f4 = newField();
        list.add(f4);
        JButton b22 = newButton2("Click to save changes");
        list.add(b22);

        mainJPanel.add(newPanel2("Update a Department", list, 0), "Update a Department2");

        list = new ArrayList<>();

        JButton b23 = newButton3("Exit", 2);
        list.add(b23);
        JButton b24 = newButton("Main Menu", 3);
        list.add(b24);
        JLabel l6 = newLabel("Enter the department ID for the department to be deleted:");
        list.add(l6);
        JTextField f5 = newField();
        list.add(f5);
        JButton b25 = newButton3("Click to delete", 1);
        list.add(b25);

        mainJPanel.add(newPanel2("Delete a Department", list, 0), "Delete a Department");

        list = new ArrayList<>();

        JButton b26 = newButton3("Exit", 2);
        list.add(b26);
        JButton b27 = newButton("Main Menu", 3);
        list.add(b27);
        JLabel l7 = newLabel("Enter the path for your txt file:");
        list.add(l7);
        JTextField f6 = newField();
        list.add(f6);
        JButton b28 = newButton3("Clean Start", 1);
        list.add(b28);

        mainJPanel.add(newPanel2("Clean Start", list, 1), "Clean Start");

        list = new ArrayList<>();
        JButton b29 = newButton3("Exit", 2);
        list.add(b29);
        JButton b30 = newButton("Main Menu", 3);
        list.add(b30);
        JLabel l8 = newLabel("Enter the first name:");
        list.add(l8);
        JTextField f7 = newField();
        list.add(f7);
        JLabel l9 = newLabel("Enter the last name:");
        list.add(l9);
        JTextField f8 = newField();
        list.add(f8);
        JLabel l10 = newLabel("Select a gender:");
        list.add(l10);

        JRadioButton rb1 = newRadioButton("Male");
        JRadioButton rb2 = newRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);
        list.add(rb1);
        list.add(rb2);

        JLabel l11 = newLabel("Select a pay level:");
        list.add(l11);
        strlist = new String[8];
        strlist[0] = "1";
        strlist[1] = "2";
        strlist[2] = "3";
        strlist[3] = "4";
        strlist[4] = "5";
        strlist[5] = "6";
        strlist[6] = "7";
        strlist[7] = "8";
        JComboBox box3 = newComboBox(strlist);
        list.add(box3);
        JLabel l12 = newLabel("Enter the address:");
        list.add(l12);
        JTextField f9 = newField();
        list.add(f9);
        JButton b31 = newButton2("Click to Add");
        list.add(b31);

        mainJPanel.add(newPanel2("Add an Employee", list, 2), "Add an Employee");

        list = new ArrayList<>();

        JButton b32 = newButton3("Exit", 2);
        list.add(b32);
        JButton b33 = newButton("Main Menu", 3);
        list.add(b33);
        JLabel l13 = newLabel("Enter the employee ID for the employee to be updated​:");
        list.add(l13);
        JTextField f10 = newField();
        list.add(f10);
        JButton b34 = newButton2("Click to update");
        list.add(b34);

        mainJPanel.add(newPanel2("Update an Employee", list, 0), "Update an Employee");

        list = new ArrayList<>();

        JButton b35 = newButton3("Exit", 2);
        list.add(b35);
        JButton b36 = newButton("Main Menu", 3);
        list.add(b36);
        JLabel l14 = newLabel("Select a value to be updated:");
        list.add(l14);
        strlist = new String[4];
        strlist[0] = "Employee first name";
        strlist[1] = "Employee last name";
        strlist[2] = "Employee pay level";
        strlist[3] = "Employee address";
        JComboBox box4 = newComboBox(strlist);
        list.add(box4);
        JLabel l15 = newLabel("Enter the new value:");
        list.add(l15);
        JTextField f11 = newField();
        list.add(f11);
        JButton b37 = newButton2("Click to update");
        list.add(b37);

        mainJPanel.add(newPanel2("Update an Employee", list, 0), "Update an Employee2");

        list = new ArrayList<>();

        JButton b38 = newButton3("Exit", 2);
        list.add(b38);
        JButton b39 = newButton("Main Menu", 3);
        list.add(b39);
        JLabel l16 = newLabel("Enter the employee ID for the employee to be deleted:");
        list.add(l16);
        JTextField f12 = newField();
        list.add(f12);
        JButton b40 = newButton3("Click to delete", 1);
        list.add(b40);

        mainJPanel.add(newPanel2("Delete an Employee", list, 0), "Delete an Employee");

        list = new ArrayList<>();

        JButton b41 = newButton3("Exit", 2);
        list.add(b41);
        JButton b42 = newButton("Main Menu", 3);
        list.add(b42);
        JLabel l17 = newLabel("Enter the path where the txt file is to be added:");
        list.add(l17);
        JTextField f13 = newField();
        list.add(f13);
        JLabel l18 = newLabel("Enter the name for the txt file to be added:");
        list.add(l18);
        JTextField f14 = newField();
        list.add(f14);
        JButton b43 = newButton2("Click to produce");
        list.add(b43);

        mainJPanel.add(newPanel2("Produce Pay Report", list, 0), "Produce Pay Report");

        list = new ArrayList<>();

        JButton b44 = newButton3("Exit", 2);
        list.add(b44);
        JButton b45 = newButton("Main Menu", 3);
        list.add(b45);
        JLabel l19 = newLabel("Optional: Enter Department ID to search");
        list.add(l19);
        JTextField f15 = newField();
        list.add(f15);
        
        mainJPanel.add(newPanel2("List Departments", list, 0), "List Departments");

        list = new ArrayList<>();

        JButton b46 = newButton3("Exit", 2);
        list.add(b46);
        JButton b47 = newButton("Main Menu", 3);
        list.add(b47);
        JLabel l20 = newLabel("Optional: Enter Employee ID to search");
        list.add(l20);
        JTextField f16 = newField();
        list.add(f16);
        
        mainJPanel.add(newPanel2("List Employees", list, 0), "List Employees");

        b1.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Produce Pay Report");
        });
        b4.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "List Departments");
        });
        b5.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "List Employees");
        });
        b6.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Add a Department");
        });
        b7.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Add an Employee");
        });
        b8.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Update a Department");
        });
        b9.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Update an Employee");
        });
        b10.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Delete a Department");
        });
        b11.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Delete an Employee");
        });
        b12.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Clean Start");
        });
        b13.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b14.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b15.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b16.addActionListener((ActionEvent e) -> {

        });
        b17.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b18.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b19.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Update a Department2");
        });
        b20.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b21.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b22.addActionListener((ActionEvent e) -> {

        });
        b23.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b24.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b25.addActionListener((ActionEvent e) -> {

        });
        b26.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b27.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b28.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b29.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b30.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b31.addActionListener((ActionEvent e) -> {

        });
        b32.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b33.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b34.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Update an Employee2");
        });
        b35.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b36.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b37.addActionListener((ActionEvent e) -> {

        });
        b38.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b39.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b40.addActionListener((ActionEvent e) -> {
            
        });
        b41.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b42.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b43.addActionListener((ActionEvent e) -> {

        });
        b44.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b45.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });
        b46.addActionListener((ActionEvent e) -> {
            frame.dispose();
        });
        b47.addActionListener((ActionEvent e) -> {
            cardlayout.show(mainJPanel, "Main Menu");
        });

        frame.add(mainJPanel);
        frame.setPreferredSize(newdimsize);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private Color backgroundcolor = new Color(0, 153, 204);
    private int maintitlesize = (int) ((dimsize.getWidth() - insets.left - insets.right) / 20);
    private Font maintitlefont = new Font("Arial", Font.BOLD, maintitlesize);
    private int pagetitlesize = (int) ((dimsize.getWidth() - insets.left - insets.right) / 35);
    private Font pagetitlefont = new Font("Arial", Font.BOLD | Font.ITALIC, pagetitlesize);

    private JScrollPane newPanel(String text, ArrayList<JComponent> toadd) {
        JPanel jpanel = new JPanel(true);
        jpanel.setPreferredSize(jpaneldim);
        gbl = new GridBagLayout();
        jpanel.setLayout(gbl);
        jpanel.setBackground(backgroundcolor);

        JLabel maintitle = new JLabel("HR Admin System");
        maintitle.setForeground(Color.WHITE);
        maintitle.setFont(maintitlefont);
        toadd.add(0, maintitle);

        JLabel pagetitle = new JLabel(text);
        pagetitle.setForeground(Color.WHITE);
        pagetitle.setFont(pagetitlefont);
        toadd.add(1, pagetitle);

        gridnum = 3;

        for (int x = 0; x < toadd.size(); x++) {

            gbc = new GridBagConstraints();
            gbc.anchor = GridBagConstraints.NORTH;

            if (x < 3) {
                gbc.gridwidth = 2;
                gbc.gridy = x;
                gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
            } else if (x % 2 != 0) {
                gbc.gridx = 0;
                gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
            } else if (x % 2 == 0) {
                gbc.gridx = 1;
                gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), (int) ((dimsize.getWidth() - insets.bottom - insets.top) * 0.02), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
            }

            if (x > 2) {
                gbc.gridy = gridnum;
                if (x % 2 == 0) {
                    gridnum++;
                }
            }

            jpanel.add(toadd.get(x), gbc);

        }

        scroll = new JScrollPane(jpanel, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    private double pheight;

    private JScrollPane newPanel2(String text, ArrayList<JComponent> toadd, int fix) {
        JPanel jpanel = new JPanel(true);
        jpanel.setPreferredSize(jpaneldim);
        gbl = new GridBagLayout();
        jpanel.setLayout(gbl);
        jpanel.setBackground(backgroundcolor);

        JLabel maintitle = new JLabel("HR Admin System");
        maintitle.setForeground(Color.WHITE);
        maintitle.setFont(maintitlefont);
        toadd.add(0, maintitle);

        JLabel pagetitle = new JLabel(text);
        pagetitle.setForeground(Color.WHITE);
        pagetitle.setFont(pagetitlefont);
        pagetitle.setPreferredSize(buttondimsmall);
        toadd.add(1, pagetitle);

        inset = 0;
        pheight = (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.95) + toadd.get(2).getPreferredSize().getHeight() + toadd.get(3).getPreferredSize().getHeight();

        for (int x = 0; x < toadd.size(); x++) {

            gbc = new GridBagConstraints();
            gbc.weightx = 1;
            inset = inset + toadd.get(x).getPreferredSize().getHeight() - ((dimsize.getHeight() - insets.bottom - insets.top) * 0.04);
            pheight = pheight + toadd.get(x).getPreferredSize().getHeight() - ((dimsize.getHeight() - insets.bottom - insets.top) * 0.04);

            if (x == 0) {
                gbc.gridy = 0;
                gbc.gridx = 2;
                gbc.gridwidth = 2;
                gbc.anchor = GridBagConstraints.NORTH;
                gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
            } else if (x == 1) {
                gbc.gridy = 1;
                gbc.gridx = 2;
                gbc.gridwidth = 2;
                gbc.anchor = GridBagConstraints.NORTH;
                if (fix == 1) {
                    gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), (int) (((dimsize.getWidth() - insets.left - insets.right) * 0.95 - toadd.get(x).getPreferredSize().getWidth() - toadd.get(2).getPreferredSize().getWidth()) / 2), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
                } else if (fix == 2) {
                    gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.01), (int) (((dimsize.getWidth() - insets.left - insets.right) * 0.95 - toadd.get(x).getPreferredSize().getWidth() - toadd.get(0).getPreferredSize().getWidth()) / 2), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
                } else {
                    gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), (int) (((dimsize.getWidth() - insets.left - insets.right) * 0.95 - toadd.get(x).getPreferredSize().getWidth() - toadd.get(0).getPreferredSize().getWidth()) / 2), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), (int) ((dimsize.getWidth() - insets.left - insets.right) * 0.02));
                }
            } else if (x == 2) {
                gbc.gridy = 0;
                gbc.gridx = 3;
                gbc.gridwidth = 1;
                gbc.anchor = GridBagConstraints.NORTHEAST;
            } else if (x == 3) {
                gbc.gridy = 1;
                gbc.gridx = 3;
                gbc.gridwidth = 1;
                gbc.weighty = 1;
                inset = inset + jpanel.getPreferredSize().getHeight();
                gbc.insets = new Insets((int) (dimsize.getHeight() - insets.bottom - insets.top - inset), 0, 0, 0);
                gbc.anchor = GridBagConstraints.NORTHEAST;
            } else if (x == toadd.size() - 1) {
                gbc.gridy = x - 2;
                gbc.gridx = 2;
                gbc.gridwidth = 2;
                gbc.anchor = GridBagConstraints.NORTH;
                gbc.weighty = 1;
                if (fix == 2) {
                    gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
                    jpanel.setPreferredSize(new Dimension((int) ((dimsize.getWidth() - insets.left - insets.right) * 0.95), (int) pheight));
                } else {
                    inset = inset - toadd.get(2).getPreferredSize().getHeight() * 2 - ((dimsize.getHeight() - insets.bottom - insets.top) * 0.1);
                    gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) (dimsize.getHeight() - insets.bottom - insets.top - inset), 0);
                }
            } else {
                gbc.gridy = x - 2;
                gbc.gridwidth = 2;
                gbc.gridx = 2;
                gbc.anchor = GridBagConstraints.NORTH;
                gbc.insets = new Insets((int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0, (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.02), 0);
            }

            jpanel.add(toadd.get(x), gbc);

        }

        scroll = new JScrollPane(jpanel, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    private int buttonsize = (int) ((dimsize.getWidth() - insets.left - insets.right) / 45);
    private Font buttonfont = new Font("Arial", Font.BOLD, buttonsize);
    private Dimension buttondim = new Dimension((int) ((dimsize.getWidth() - insets.left - insets.right) * 0.7), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.06));
    private Dimension buttondimsmall = new Dimension((int) ((dimsize.getWidth() - insets.left - insets.right) * 0.34), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.06));
    private Dimension buttondimsmall2 = new Dimension((int) ((dimsize.getWidth() - insets.left - insets.right) * 0.24), (int) ((dimsize.getHeight() - insets.bottom - insets.top) * 0.06));

    private JButton newButton(String text, int size) {
        JButton jbutton = new JButton();
        jbutton.setFont(buttonfont);
        jbutton.setText(text);
        jbutton.setContentAreaFilled(false);
        jbutton.setFocusPainted(false);
        switch (size) {
            case 1 ->
                jbutton.setPreferredSize(buttondim);
            case 2 ->
                jbutton.setPreferredSize(buttondimsmall);
            case 3 ->
                jbutton.setPreferredSize(buttondimsmall2);
            default -> {
            }
        }

        jbutton.setBorder(new Border() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.BLACK);
                g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                FontMetrics metrics = g2.getFontMetrics(buttonfont);
                int textX = (width - metrics.stringWidth(text)) / 2;
                int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                g2.setColor(Color.WHITE);
                g2.setFont(buttonfont);
                g2.drawString(text, textX, textY);

                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(0, 0, 0, 0);
            }

            @Override
            public boolean isBorderOpaque() {
                return false;
            }

        });

        if (text.equals("Manage Departments") || text.equals("Manage Employees")) {
            return jbutton;
        }

        jbutton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {

                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.WHITE);
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(Color.BLACK);
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });

            }

            @Override
            public void mouseExited(MouseEvent e) {
                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.BLACK);
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(Color.WHITE);
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });
            }
        });

        return jbutton;
    }

    private JButton newButton2(String text) {
        JButton jbutton = new JButton();
        jbutton.setFont(buttonfont);
        jbutton.setText(text);
        jbutton.setContentAreaFilled(false);
        jbutton.setFocusPainted(false);
        jbutton.setPreferredSize(buttondimsmall);

        jbutton.setBorder(new Border() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 153, 51));
                g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                FontMetrics metrics = g2.getFontMetrics(buttonfont);
                int textX = (width - metrics.stringWidth(text)) / 2;
                int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                g2.setColor(Color.WHITE);
                g2.setFont(buttonfont);
                g2.drawString(text, textX, textY);

                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(0, 0, 0, 0);
            }

            @Override
            public boolean isBorderOpaque() {
                return false;
            }
        });

        jbutton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {

                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.WHITE);
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(new Color(0, 153, 51));
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });

            }

            @Override
            public void mouseExited(MouseEvent e) {
                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(new Color(0, 153, 51));
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(Color.WHITE);
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });
            }
        });

        return jbutton;
    }

    private JButton newButton3(String text, int size) {
        JButton jbutton = new JButton();
        jbutton.setFont(buttonfont);
        jbutton.setText(text);
        jbutton.setContentAreaFilled(false);
        jbutton.setFocusPainted(false);
        if (size == 1) {
            jbutton.setPreferredSize(buttondimsmall);
        } else if (size == 2) {
            jbutton.setPreferredSize(buttondimsmall2);
        }

        jbutton.setBorder(new Border() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.RED);
                g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                FontMetrics metrics = g2.getFontMetrics(buttonfont);
                int textX = (width - metrics.stringWidth(text)) / 2;
                int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                g2.setColor(Color.WHITE);
                g2.setFont(buttonfont);
                g2.drawString(text, textX, textY);

                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(0, 0, 0, 0);
            }

            @Override
            public boolean isBorderOpaque() {
                return false;
            }
        });

        jbutton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {

                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.WHITE);
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(Color.RED);
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });

            }

            @Override
            public void mouseExited(MouseEvent e) {
                jbutton.setBorder(new Border() {
                    @Override
                    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        g2.setColor(Color.RED);
                        g2.fillRoundRect(0, 0, width - 1, height - 1, 30, 30);
                        g2.drawRoundRect(0, 0, width - 1, height - 1, 30, 30);

                        FontMetrics metrics = g2.getFontMetrics(buttonfont);
                        int textX = (width - metrics.stringWidth(text)) / 2;
                        int textY = (height - metrics.getHeight()) / 2 + metrics.getAscent();
                        g2.setColor(Color.WHITE);
                        g2.setFont(buttonfont);
                        g2.drawString(text, textX, textY);

                        g2.dispose();
                    }

                    @Override
                    public Insets getBorderInsets(Component c) {
                        return new Insets(0, 0, 0, 0);
                    }

                    @Override
                    public boolean isBorderOpaque() {
                        return false;
                    }

                });
            }
        });

        return jbutton;
    }

    private int insize = (int) ((dimsize.getWidth() - insets.left - insets.right) / 45);
    private Font infont = new Font("Arial", Font.BOLD, insize);

    private JTextField newField() {
        JTextField jtextfield = new JTextField();
        jtextfield.setHorizontalAlignment(SwingConstants.CENTER);
        jtextfield.setFont(infont);
        jtextfield.setForeground(Color.BLACK);
        jtextfield.setPreferredSize(buttondim);

        return jtextfield;
    }

    private int labelsize = (int) ((dimsize.getWidth() - insets.left - insets.right) / 45);
    private Font labelfont = new Font("Arial", Font.BOLD, labelsize);

    private JLabel newLabel(String text) {
        JLabel jlabel = new JLabel(text);
        jlabel.setForeground(Color.WHITE);
        jlabel.setFont(labelfont);
        return jlabel;
    }

    private JComboBox combobox;
    String[] strlist;

    private JComboBox<String> newComboBox(String[] strlist) {
        combobox = new JComboBox<String>(strlist);
        combobox.setSelectedIndex(-1);
        combobox.setForeground(Color.BLACK);
        combobox.setFont(new Font("Arial", Font.BOLD, (int) ((dimsize.getWidth() - insets.left - insets.right) / 45)));

        return combobox;
    }

    private JRadioButton newRadioButton(String text) {
        JRadioButton radiobutton = new JRadioButton(text);
        radiobutton.setFocusPainted(false);
        radiobutton.setBackground(Color.WHITE);
        radiobutton.setForeground(Color.BLACK);
        radiobutton.setFont(infont);
        return radiobutton;
    }

}
