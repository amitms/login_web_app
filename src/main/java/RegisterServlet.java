//package servlet;

//import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.login.dto.CustomerDTO;
import com.login.service.CustomerService;
import com.login.service.CustomerServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
//    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

//        boolean success = userDAO.registerUser(username, password);
        
    	CustomerDTO customer = new CustomerDTO(123, "Lucy", 27, 'F', "USA", 3);
    	CustomerService customerService = new CustomerServiceImpl();

    	customerService.insert(customer);

//        if (success) {
            response.getWriter().println("<h1>Registration successful! Please login.</h1>");
//        } else {
            response.getWriter().println("<h1>Registration failed. User may already exist.</h1>");
//        }
    }
}
