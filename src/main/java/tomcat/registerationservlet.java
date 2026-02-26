package tomcat;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class registerationservlet extends HttpServlet{
	
	private static final String driver = "com.mysql.cj.jdbc.Driver";
	private static final String url = "jdbc:mysql://localhost:3306/tomcat";
	private static final String user = "root";
	private static final String pass = "root";
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String firstname = req.getParameter("firstname");
		String lastname = req.getParameter("lastname");
		String username = req.getParameter("username");
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		
		try {
			
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url, user, pass);
			String sql = "insert into registerationservlet(firstname, lastname, username, email, password) values(?,?,?,?,?)";
			PreparedStatement pmst = con.prepareStatement(sql);
			pmst.setString(1, firstname);
			pmst.setString(2, lastname);
			pmst.setString(3, username);
			pmst.setString(4, email);
			pmst.setString(5, password);

			int i = pmst.executeUpdate();
			if(i>0) {
				resp.sendRedirect("welcome.jsp");
			}
			else {
				resp.sendRedirect("register.jsp");
			}
			con.close();
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}