import javax.swing.*;
import java.sql.*;

public class Queries {
    //We first need to find an available bus with the client's schedule
    static String bus = "";
    static String t_num = "";
    public static void getTicketNum(){
        String sql="select ticketNo From bookings where clientName=? and time=?";
        try {
            Connection con= Database.Connect();
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,Registration.user_name);
            st.setString(2,Registration.trip_time);

            ResultSet rs=st.executeQuery();
            if(rs.next()){
                t_num=rs.getString("ticketNo");
            }
        }
        catch (SQLException e)
        {
            JOptionPane.showMessageDialog(null, "The ticket does not exist");
        }

    }
    public static void getBus()
    {
        String sql="SELECT busno FROM bus_schedules Where time=? AND route= ? ";
        try {
            Connection con= Database.Connect();
            PreparedStatement st=con.prepareStatement(sql);
            st.setString(1,Registration.trip_time);
            st.setString(2,Registration.user_route);

            ResultSet rs=st.executeQuery();
            if(rs.next()){
                bus=rs.getString("busno");
            }
        }
        catch (SQLException e)
        {
            JOptionPane.showMessageDialog(null, "The selected bus schedule is not available");
        }

    }
    //now we insert all the user data into the bookings table
    public static void record(String name,String route,String time,String date)
    {
        String sql="Insert into bookings(clientName,date,time,route,busno) VALUES (?,?,?,?,?)";

        try{
            Connection con= Database.Connect();
            PreparedStatement st= con.prepareStatement(sql);
            st.setString(1,name);
            st.setString(2,date);
            st.setString(3,time);
            st.setString(4,route);
            st.setString(5,bus);
            st.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ticket Bought Successfully!");
            //we find the ticket number
            getTicketNum();
            //now we display the ticket
            Ticket.ticketFrame(t_num,bus,Registration.user_route,Registration.trip_time,Registration.trip_date,Registration.ticket,Registration.user_name);
        }
        catch (SQLException e)
        {
            JOptionPane.showMessageDialog(null, "The selected bus schedule is not available!");
        }
    }

}
