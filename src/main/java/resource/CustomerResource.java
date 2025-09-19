package resource;

import dao.CustomerDao;   // import your real DAO
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import model.Customer;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    private CustomerDao customerDao = new CustomerDao();

    @POST
    public Response addCustomer(Customer customer) {
        int id = customerDao.addCustomer(customer);
        return Response.status(Response.Status.CREATED)
                .entity("{\"customerId\":" + id + "}")
                .build();
    }

    @GET
    public List<Customer> getAllCustomers() {
        return customerDao.getAllCustomers();
    }
}