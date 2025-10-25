import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class Logout extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Kill the session
		HttpSession session = request.getSession(false); // false = don’t create if not exist
		if (session != null) {
			session.invalidate();
			System.out.println("Session killed successfully");
		}

		// Redirect to login page after logout
		response.sendRedirect(request.getContextPath() + "/login.jsp");
	}
}
