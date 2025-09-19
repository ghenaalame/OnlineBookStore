package resource;

import dao.BookDao;
import jakarta.validation.constraints.Past;
import jakarta.ws.rs.Produces;
import model.Book;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

@Path("books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)


public class BookResource {
    private BookDao dao = new BookDao();

    @GET
    public List <Book> ListBooks() throws SQLException{
        return dao.findAll();
    }

    @POST
    public Response addBook(Book book){
        try{
            dao.save(book);
            return Response.status(Response.Status.CREATED).build();
        }catch (SQLException e){
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
}
