
//import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
//    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
//
//        if (userDAO.validateUser(username, password)) {
//            userDAO.updateLastLogin(username);
            response.getWriter().println("<h1>Welcome, " + username + "!</h1>");
//        } else {
            response.getWriter().println("<h1>Invalid login. Try again.</h1>");
//        }
    }
}
