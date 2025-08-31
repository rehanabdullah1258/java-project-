import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.Scanner;

public class Interfaces {
    public static void main(String[] args) {
//        //        Code
//
//        //ادخال اسم المستخدم و كلمة السر
//        Scanner in = new Scanner(System.in);
//        //b
//            String   NamePharmacist = in.nextLine();
//            int  PasswordPharmacist = in.nextInt();
//            Pharmacist pharmacist =new Pharmacist(PasswordPharmacist, NamePharmacist);
//            //Files
//            if (PasswordPharmacist == pharmacist.getId() && NamePharmacist == pharmacist.getPharmacistName())
//            {
//                //the password true
//                //نافذة اخرى
//                //a
//                int choice = in.nextInt();
//                switch (choice)
//                {
//                    case 1:
//                        //  Sell&Buy
//                        break;
//                    case 2:
//                        // Manage
//                        break;
//                    default:
//                        System.out.println("Input error!\nPlease try again.");
//                        //a
//
//                }
//            }
//            else{
//                   //b
//                System.out.println("you press than 3!");
//                System.exit(0);
//            }
        //نافذة اخرى
        //the password false
        //رسالة الخطأ
JOptionPane.showMessageDialog(null,"Error input","Error Message",JOptionPane.WARNING_MESSAGE);

//GUI
        //النافذة الرئيسية تحتوي على اسم الصيدلي و كلمة المرور الخاصة به
        JFrame frame=new JFrame("Pharmacy");
        frame.setSize(1000,700);
        frame.setLocation(250,90);
        ImageIcon img = new ImageIcon("C:\\Users\\IT-Support\\Desktop\\Basma\\Term 3\\java\\prooog\\p.png");
        frame.setIconImage(img.getImage());
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //تغيير نوع الخط وحجمه
        Font newFont = new Font("Times New Roman", Font.BOLD, 20);

        //خلفية

        //القسم الخاص باسم الصيدلي
        JTextField textPharmacist = new JTextField();
        textPharmacist.setBounds(430, 200, 250, 30);
        JLabel labelName = new JLabel(" User Name: ");
        labelName.setBounds(300, 200, 200, 30);
        labelName.setFont(newFont);
        textPharmacist.setBackground(new Color(0xB8E2F1));
        frame.add(labelName);
        frame.add(textPharmacist);

        //القسم الخاص بكلمة المرور
        frame.setLayout(null);
        JPasswordField passwordPharmacist = new JPasswordField();
        passwordPharmacist.setBounds(430, 300,250,30);
        JLabel labelPass = new JLabel("Password: ");
        labelPass.setBounds(300, 300, 200, 30);
        labelPass.setFont(newFont);
        passwordPharmacist.setBackground(new Color(0xB8E2F1));

        JCheckBox checkBox = new JCheckBox("Show characters");
        checkBox.setBounds(300, 400, 200, 30);
        checkBox.setFont(newFont);
        frame.add(checkBox);
        checkBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if(checkBox.isSelected())
                    passwordPharmacist.setEchoChar('\0');
                else
                    passwordPharmacist.setEchoChar('•');
            }
        });

        frame.add(passwordPharmacist);
        frame.add(labelPass);
        frame.setVisible(true);
    }
}