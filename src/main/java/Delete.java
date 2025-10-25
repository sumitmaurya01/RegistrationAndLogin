import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/delete")
public class Delete extends HttpServlet {
	static boolean removeFromDataBase(Connection con, String email) throws SQLException {
		String query = "DELETE FROM usersInfo where email=?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, email);
		int i = ps.executeUpdate();
		if (i > 0) {
			return true;
		}
		return false;
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		PrintWriter out = response.getWriter();
		String email = (String) session.getAttribute("email");
		System.out.println(email);
		if (email == null || email.trim().isEmpty()) {
			response.setContentType("text/html");
			out.println("<h1 class='error'>Nothing to delete , Login first</h1>");
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.include(request, response);

		} else {
			try {
				String url = "jdbc:mysql://localhost:3306/Registration";
				String sqlUsername = "root";
				String sqlPassword = "Sumit@@sql2101";
				Class.forName("com.mysql.cj.jdbc.Driver");
				try (Connection con = DriverManager.getConnection(url, sqlUsername, sqlPassword)) {
					if (removeFromDataBase(con, email)) {
						out.println("<h1>Successfully Deleted</h1>");

					} else {
						out.println("<h1>Deletion failed</h1>");
					}
					RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
					rd.include(request, response);
				} catch (Exception e) {
					out.println("<h1>Can't connect to databse</h1>");
					out.println(e.getMessage());
				}

			} catch (Exception e) {
				out.print("Can't load Driver");
				out.print(e.getMessage());
			}

		}
	}

}
