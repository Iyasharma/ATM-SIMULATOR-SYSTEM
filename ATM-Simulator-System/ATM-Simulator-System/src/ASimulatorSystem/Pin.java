package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Pin extends JFrame implements ActionListener{
    
    JPasswordField t1,t2;
    JButton b1,b2;                               
    JLabel l1,l2,l3;
    String pin;
    
    Pin(String pin){
        this.pin = pin;
        setTitle("PIN CHANGE");

        // 1. Main scrollable panel banaya aur background white rakha
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(Color.WHITE);
        // Panel ka height 900 rakha hai taaki scroll area ban sake
        mainPanel.setPreferredSize(new Dimension(850, 900)); 
        
        // ATM Image ko scale down kiya taaki screen se bahar na jaye (800x850)
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 850, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l4 = new JLabel(i3);
        l4.setBounds(0, 0, 800, 850);
        mainPanel.add(l4); // Image ko main panel mein add kiya
        
        l1 = new JLabel("CHANGE YOUR PIN");
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setForeground(Color.WHITE);
        
        l2 = new JLabel("New PIN:");
        l2.setFont(new Font("System", Font.BOLD, 14));
        l2.setForeground(Color.WHITE);
        
        l3 = new JLabel("Re-Enter PIN:");
        l3.setFont(new Font("System", Font.BOLD, 14));
        l3.setForeground(Color.WHITE);
        
        t1 = new JPasswordField();
        t1.setFont(new Font("Raleway", Font.BOLD, 22));
        
        t2 = new JPasswordField();
        t2.setFont(new Font("Raleway", Font.BOLD, 22));
        
        b1 = new JButton("CHANGE");
        b2 = new JButton("BACK");
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        
        // Naye scaled ATM Frame ke mutabik bounds adjust kiye hain
        l1.setBounds(230, 260, 800, 35);
        l4.add(l1);
        
        l2.setBounds(150, 310, 150, 35);
        l4.add(l2);
        
        l3.setBounds(150, 350, 200, 35);
        l4.add(l3);
        
        t1.setBounds(300, 315, 150, 25);
        l4.add(t1);
        
        t2.setBounds(300, 355, 150, 25);
        l4.add(t2);
        
        // Buttons ko ATM screen ke right side buttons se match karne ke liye scale kiya
        b1.setBounds(325, 433, 130, 26);
        l4.add(b1);
        
        b2.setBounds(325, 467, 130, 26);
        l4.add(b2);
        
        // 2. ScrollPane setup kiya
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
        
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        
        // Frame properties adjust ki (Aap chahein toh setUndecorated true bhee kar sakte hain)
        setSize(815, 800); 
        setLocationRelativeTo(null); // Screen ke center mein aayega
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        try{        
            String npin = t1.getText();
            String rpin = t2.getText();
            
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            
            if(ae.getSource()==b1){
                if (t1.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Enter New PIN");
                    return;
                }
                if (t2.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Re-Enter new PIN");
                    return;
                }
                
                Conn c1 = new Conn();
                String q1 = "update bank set pin = '"+rpin+"' where pin = '"+pin+"' ";
                String q2 = "update login set pin = '"+rpin+"' where pin = '"+pin+"' ";
                String q3 = "update signup3 set pin = '"+rpin+"' where pin = '"+pin+"' ";

                c1.s.executeUpdate(q1);
                c1.s.executeUpdate(q2);
                c1.s.executeUpdate(q3);

                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new Transactions(rpin).setVisible(true);
            
            }else if(ae.getSource()==b2){
                new Transactions(pin).setVisible(true);
                setVisible(false);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new Pin("").setVisible(true);
    }
}