package dao;

import config.Database;
import model.OrderItem;
import model.Order;

import javax.xml.crypto.Data;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    public int placeOrder(Order order){
        int orderId = -1;
        try(Connection conn = Database.getConnection()){
            conn.setAutoCommit(false);

            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO orders(customer_id) VALUES (?)",
                         Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1,order.getCustomerId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()){
                orderId=rs.getInt(1);
                order.setId(orderId);
            }

            for(OrderItem item : order.getItems()){
                PreparedStatement itemStmt = conn.prepareStatement(
                        "INSERT INTO order_items(order_id,book_id,quantity) VALUES(?,?,?)");
                itemStmt.setInt(1,orderId);
                itemStmt.setInt(2,item.getBookId());
                itemStmt.setInt(3,item.getQuantity());
                itemStmt.executeUpdate();
            }

            conn.commit();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return orderId;
    }
    public Order getOrderById(int id){
        Order order = null;
        try(Connection conn = Database.getConnection()){
            PreparedStatement stmt= conn.prepareStatement("SELECT * FROM orders WHERE id = ?");
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                order = new Order();
                order.setId(rs.getInt("id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setItems(getOrderItems(conn,id));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return order;
    }

    private List<OrderItem> getOrderItems(Connection conn, int orderId) throws SQLException{
        List<OrderItem> items= new ArrayList<>();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM order_items WHERE order_id =?");
        stmt.setInt(1,orderId);
        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            OrderItem item = new OrderItem();
            item.setId(rs.getInt("id"));
            item.setBookId(rs.getInt("book_id"));
            item.setQuantity(rs.getInt("quantity"));
            items.add(item);
        }
        return items;
    }
}
