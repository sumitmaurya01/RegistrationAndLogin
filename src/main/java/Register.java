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

@WebServlet("/register")
public class Register extends HttpServlet {
	static boolean isAvailable(Connection con, String email) throws SQLException {
		String query = "SELECT * FROM usersInfo WHERE email=?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, email);
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			return true;
		}
		return false;
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password"); // ideally hash this
		String gender = request.getParameter("gender");
		String city = request.getParameter("city");

		String url = "jdbc:mysql://localhost:3306/Registration";
		String sqlUsername = "root";
		String sqlPassword = "Sumit@@sql2101";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			// try-with-resources auto-closes Connection and PreparedStatement
			try {
				Connection con = DriverManager.getConnection(url, sqlUsername, sqlPassword);
				if (isAvailable(con, email)) {
					out.println("<h1>Email already registered...</h1>");
					RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
					rd.include(request, response);

				} else {
					PreparedStatement ps = con.prepareStatement(
							"INSERT INTO usersInfo (name, email, password, gender, city) VALUES (?, ?, ?, ?, ?)");

					ps.setString(1, name);
					ps.setString(2, email);
					ps.setString(3, password);
					ps.setString(4, gender);
					ps.setString(5, city);

					int i = ps.executeUpdate();
					if (i > 0) {
						out.println("<h3 class='success'>Registration Successful!</h3>");
						RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
						rd.include(request, response);
					} else {
						out.println("<h3 class='error'>Registration Failed!</h3>");
					}
				}

			} catch (Exception e) {
				out.println("<h3>Error connecting to database!</h3>");
				e.printStackTrace(out);

			}

		} catch (ClassNotFoundException e) {
			out.println("<h3>MySQL Driver not found!</h3>");
			e.printStackTrace(out);
		}
	}
}
