import javax.swing.*;
import java.sql.SQLException;

public class Confirmation {
    public static JFrame CFrame(){
        JFrame paymentFrame = new JFrame("Confirm Transaction");
        paymentFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        paymentFrame.setResizable(false);
        paymentFrame.setSize(300,300);
        paymentFrame.setLocationRelativeTo(null);
        paymentFrame.setLayout(null);

        JLabel title= new JLabel("Confirm Transaction!");
        String warning="<html>Are you sure you want to make a transaction of "+Registration.ticket * 300 + "ksh <br>on account number: "+Registration.paymentNumber+"</html>";
        JLabel message=new JLabel(warning);

        JButton confirm=new JButton("Yes");
        JButton cancel=new JButton("No");

        title.setBounds(85,20,200,50);
        message.setBounds(50,100,200,50);
        confirm.setBounds(50, 175, 75, 30);
        cancel.setBounds(175, 175, 75, 30);

        paymentFrame.add(confirm);
        paymentFrame.add(title);
        paymentFrame.add(message);
        paymentFrame.add(cancel);

        confirm.addActionListener(e -> {
            Queries.getBus();
            Queries.record(Registration.user_name,Registration.user_route,Registration.trip_time,Registration.trip_date);
            paymentFrame.dispose();
        });
        cancel.addActionListener(e -> {
            paymentFrame.dispose();
        });


        paymentFrame.setVisible(true);

        return paymentFrame;
    };
}
