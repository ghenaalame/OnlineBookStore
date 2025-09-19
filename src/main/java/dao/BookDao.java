package dao;

import config.Database;
import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public List<Book> findAll () throws SQLException {
        List <Book> books = new ArrayList<>();
        try(Connection conn = Database.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("Select * from books")){
            while(rs.next()){
                books.add(new Book(
                        rs.getLong("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getBigDecimal("price"),
                        rs.getInt("stock")
                ));
            }
        }
        return books;
    }

    public void save(Book book) throws SQLException {
        try(Connection conn = Database.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO books(title,author,price,stock) VALUES (?,?,?,?)" )) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setBigDecimal(3, book.getPrice());
            stmt.setInt(4, book.getStock());
            stmt.executeUpdate();
        }
    }
}
