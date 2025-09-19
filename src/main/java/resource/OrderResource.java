package resource;

import dto.OrderRequest;
import model.Order;
import dao.OrderDao;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import javax.security.auth.login.CredentialException;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class OrderResource {
    private OrderDao orderDao = new OrderDao();

    @POST
    public Response placeOrder(Order order){
        int orderID = orderDao.placeOrder(order);
        return Response.status(Response.Status.CREATED)
                .entity("{\"orderId\":" +orderID +"}")
                .build();
    }

    @GET
    @Path("/{id}")
    public Response getOrder(@PathParam("id") int id){
        Order order = orderDao.getOrderById(id);
        if(order==null){
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(order).build();
    }
}
