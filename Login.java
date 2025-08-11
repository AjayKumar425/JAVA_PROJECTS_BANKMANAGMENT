import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {
    JButton login , signup , clear;
    JTextField cardTextField;

    JPasswordField pinTextField;

    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
       ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("logo.png"));
       Image i2 = i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
       ImageIcon i3 = new ImageIcon(i2);
       JLabel label1 = new JLabel(i3);
       JLabel label  = new JLabel(i3);
       label.setBounds(70,10 , 100 ,100);
       add(label);


       JLabel text = new JLabel("WELCOME TO ATM");

       text.setBounds(200,40 ,400 ,40);
       
       text.setFont(new Font("oswals", Font.BOLD, 38));
       add(text);


       
       JLabel cardno = new JLabel("card no. ");

       cardno.setBounds(120, 150,150 ,30);
       
       cardno.setFont(new Font("Raleway", Font.BOLD, 28));
       add(cardno);


        cardTextField = new JTextField();
       cardTextField.setBounds(300, 150 , 230 , 30 );
       cardTextField.setFont(new Font("Arial" , Font.BOLD ,14 ));
       add(cardTextField);



       
       JLabel pin = new JLabel("pin");

       pin.setBounds(120,220 ,250 ,30);
       
       pin.setFont(new Font("Raleway", Font.BOLD, 28));
       add(pin);


      pinTextField = new JPasswordField();
       pinTextField.setBounds(300, 220 , 230 , 30 );
       pinTextField.setFont(new Font("arial" , Font.BOLD ,14 ));
       add(pinTextField);



        login = new JButton("SIGN IN");
       login.setBounds(300, 300 , 100 , 30 );
       login.setBackground(Color.BLACK);
       login.setForeground(Color.WHITE);
       login.addActionListener(this);
       add(login);


       
       clear = new JButton("CLEAR");
       clear.setBounds(430, 300 , 100 , 30 );
       clear.setBackground(Color.BLACK);
       clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
       add(clear);


     
        signup = new JButton("Sign Up");
       signup.setBounds(300, 350 , 230 , 30 );
       signup.setBackground(Color.BLACK);
       signup.setForeground(Color.WHITE);
    signup.addActionListener(this);
       add(signup);



       getContentPane().setBackground(Color.WHITE);



        setSize(800 , 480);
        setVisible(true);
        setLocation(350 ,200);

    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == clear){
            cardTextField.setText("");
            pinTextField.setText("");

        }else if( ae.getSource() == login){

        }else if( ae.getSource() == signup)
        {

        }
    }
            public static void main(String[] args){
      new Login();  
    }

}