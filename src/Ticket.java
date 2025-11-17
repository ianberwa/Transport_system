import javax.swing.*;
import java.awt.*;

public class Ticket {
    public static JFrame ticketFrame(String tNum,String bNum,String tRoute,String tTime,String tDate,int nSeats,String pName){
        JFrame frame = new JFrame();
        frame.setTitle("Ticket");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800,300);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel label1= new JLabel("Ticket N0:");
        JLabel label2= new JLabel("Bus N0:");
        JLabel label3= new JLabel("Passenger Name:");
        JLabel label4= new JLabel("Departure:");
        JLabel label5= new JLabel("Route:");
        JLabel label6= new JLabel("Date:");
        JLabel label7= new JLabel("N0 of seats:");

        JLabel ticketNum= new JLabel("T-0"+tNum);
        ticketNum.setFont(new Font("Times New Roman", Font.BOLD, 30));
        JLabel busNum= new JLabel(bNum);
        busNum.setFont(new Font("Arial", Font.BOLD, 25));
        JLabel name= new JLabel(pName);
        name.setFont(new Font("Times New Roman", Font.BOLD, 18));
        JLabel dep= new JLabel(tTime);
        dep.setFont(new Font("Arial", Font.ITALIC, 12));
        JLabel date= new JLabel(tDate);
        date.setFont(new Font("Arial", Font.ITALIC, 12));
        JLabel rout= new JLabel(tRoute);
        rout.setFont(new Font("Arial", Font.ITALIC, 12));
        JLabel numSeats= new JLabel(String.valueOf(nSeats));
        numSeats.setFont(new Font("Arial", Font.ITALIC, 12));

        label1.setBounds(10,10,100,50);
        label2.setBounds(30,70,100,20);
        label3.setBounds(600,80,150,20);
        label4.setBounds(30,190,80,10);
        label5.setBounds(600,180,100,20);
        label6.setBounds(30,140,80,20);
        label7.setBounds(600,130,100,20);

        ticketNum.setBounds(105,10,200,50);
        date.setBounds(100,140,100,20);
        dep.setBounds(100,190,60,10);
        busNum.setBounds(30,95,100,20);
        numSeats.setBounds(600,150,100,20);
        name.setBounds(600,100,150,20);
        rout.setBounds(600,200,150,20);

        frame.add(label1);
        frame.add(label2);
        frame.add(label3);
        frame.add(label4);
        frame.add(label5);
        frame.add(label6);
        frame.add(label7);
        frame.add(ticketNum);
        frame.add(busNum);
        frame.add(name);
        frame.add(dep);
        frame.add(date);
        frame.add(rout);
        frame.add(numSeats);

        frame.setVisible(true);
        return frame;
    };
}
