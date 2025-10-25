import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/Registration";
	String sqlUsername = "root";
	String sqlPassword = "Sumit@@sql2101";

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection con = DriverManager.getConnection(url, sqlUsername, sqlPassword)) {

				String query = "SELECT name from usersInfo where email=? AND password=?";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1, email);
				ps.setString(2, password);
				ResultSet rs = ps.executeQuery();
				if (rs.next()) {
					String name = rs.getString("name");
					HttpSession session = request.getSession();
					session.setAttribute("username", name);
					session.setAttribute("email", email);
					RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");
					rd.forward(request, response);

				} else {
					out.println("<h1 class=\"error\">username and password mismatch<h1>");
//					out.println("username and password mismatch");
					RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
					rd.include(request, response);
				}

			} catch (SQLException e) {
				out.println("Unable to connect with SQL");
				out.println("e.printStackTrace()");
			}

		} catch (Exception e) {
			out.println("Can't load Driver....");
			e.printStackTrace(out);
		}
	}

}
