import javax.swing.*;
public class Registration {
    public static String user_name ;
    public static String trip_date ;
    public static String trip_time ;
    public static String user_route;
    public static int paymentNumber;
    public static int ticket;

    public JFrame frame() {

        //Creating the frame
        JFrame frame = new JFrame("Tickets Booking");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(null);

        //creating the tags and textboxes


        JLabel title = new JLabel("Bus Bookings");
        JLabel label1 = new JLabel("Names:");
        JLabel label2 = new JLabel("Date(yyyy-mm-dd):");
        JLabel label3 = new JLabel("Time:");
        JLabel label4 = new JLabel("Route:");
        JLabel method = new JLabel("Select Payment Method");
        JLabel paynum = new JLabel("Enter Payment Number:");
        JLabel numTick = new JLabel("N0 of tickets:");
        JComboBox<String> routes = new JComboBox<>(Constants.route);
        JComboBox<String> times = new JComboBox<>(Constants.time);
        JComboBox<String> tickets= new JComboBox<>(Constants.numTickets);
        JRadioButton Cash= new JRadioButton("M-pesa");
        JRadioButton Card= new JRadioButton("Visa/Mastercard");

        JTextField name = new JTextField();
        JTextField date = new JTextField();
        JButton submit = new JButton("Proceed");
        JButton cancel = new JButton("Erase");
        JTextField number= new JTextField();


        //Defining where they appear
        title.setBounds(200, 10, 100, 30);
        label1.setBounds(100, 80, 50, 20);
        label4.setBounds(100, 160, 200, 20);
        label2.setBounds(100, 120, 200, 20);
        label3.setBounds(100, 200, 200, 20);
        numTick.setBounds(100, 260, 200, 20);
        method.setBounds(175, 300, 200, 30);

        Cash.setBounds(100, 325, 175, 30);
        Card.setBounds(300, 325, 175, 30);
        paynum.setBounds(75, 375, 200, 30);
        number.setBounds(225, 375, 200, 30);
        name.setBounds(220, 80, 200, 20);
        routes.setBounds(220, 160, 200, 20);
        times.setBounds(220, 200, 200, 20);
        tickets.setBounds(220, 260, 200, 20);
        date.setBounds(220, 120, 200, 20);

        submit.setBounds(80, 420, 120, 20);
        cancel.setBounds(270, 420, 120, 20);

        frame.add(title);
        frame.add(label1);
        frame.add(label2);
        frame.add(label3);
        frame.add(label4);
        frame.add(name);
        frame.add(date);
        frame.add(routes);
        frame.add(times);
        frame.add(submit);
        frame.add(cancel);
        frame.add(method);
        frame.add(Cash);
        frame.add(Card);
        frame.add(paynum);
        frame.add(number);
        frame.add(tickets);
        frame.add(numTick);

        ButtonGroup payment=new ButtonGroup();
        payment.add(Cash);
        payment.add(Card);

        //recording values
        submit.addActionListener(e -> {
            //these variables help us check if the fields are blank and the payment number is valid

            boolean blank=true;
            boolean valid=false;

            try{
                user_name = name.getText();
                trip_date = date.getText();
                trip_time = times.getSelectedItem().toString();
                user_route = routes.getSelectedItem().toString();
                ticket=Integer.parseInt(tickets.getSelectedItem().toString());
                if (user_name == null || user_name.trim().isEmpty() || trip_date == null || trip_date.trim().isEmpty() || trip_time == null || trip_time.trim().isEmpty() || user_route == null || user_route.trim().isEmpty()) {
                    throw new IllegalArgumentException("Field(s) cannot be blank!");}
                blank=false;
            }catch(IllegalArgumentException ex){
                JOptionPane.showMessageDialog(frame, "No field should be left blank");
            }

            try{
                paymentNumber=Integer.parseInt(number.getText());
                valid=true;
            }
            catch(NumberFormatException f){
                JOptionPane.showMessageDialog(null, "Please enter a valid Payment number");
            }
            if (valid && !blank) {
                Confirmation.CFrame();
            }

        });
        cancel.addActionListener(e -> {
            name.setText("");
            date.setText("");
            times.setSelectedIndex(0);
            routes.setSelectedIndex(0);
            number.setText("");
            tickets.setSelectedIndex(0);
        });


        frame.setVisible(true);

        return frame;

    }

}
