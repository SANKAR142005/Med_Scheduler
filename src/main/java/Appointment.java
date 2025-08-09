import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Appointment extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection con = db.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM appointments");

            out.println("<html><body><h2>All Appointments</h2><table border='1'>");
            out.println("<tr><th>Name</th><th>Email</th><th>Phone</th><th>DateTime</th><th>Reason</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("name") + "</td><td>" +
                            rs.getString("email") + "</td><td>" +
                            rs.getString("phone") + "</td><td>" +
                            rs.getString("datetime") + "</td><td>" +
                            rs.getString("reason") + "</td></tr>");
            }

            out.println("</table><br><a href='index.html'>Back to Home</a></body></html>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error loading appointments.</p>");
        }
    }
}
