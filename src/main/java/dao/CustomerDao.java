package dao;
import config.Database;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDao {
    public int addCustomer(Customer customer){
        int id = -1;
        try(Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO customers(name,email) VALUES (?,?)",Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1,customer.getName());
            stmt.setString(2, customer.getEmail());
            stmt.executeUpdate();

            ResultSet rs =stmt.getGeneratedKeys();
            if(rs.next()){
                id = rs.getInt(1);
                customer.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return id ;
    }

    public Customer getCustomerById(int id){
        try(Connection conn = Database.getConnection();
            PreparedStatement stmt =conn.prepareStatement("SELECT * FROM  customers WHERE id =?")){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Customer(rs.getInt("id"),rs.getString("name"),rs.getString("email"));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public List <Customer> getAllCustomers(){
        List<Customer> customers = new ArrayList<>();
        try(Connection conn = Database.getConnection();
            Statement stmt= conn.createStatement()){

            ResultSet rs= stmt.executeQuery("SELECT * FROM customers");
            while(rs.next()){
                customers.add(new Customer(rs.getInt("id"),
                                           rs.getString("name"),
                                           rs.getString("email")));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return customers;
    }
}
