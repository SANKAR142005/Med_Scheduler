import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Booking extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String datetime = request.getParameter("datetime");
        String reason = request.getParameter("reason");

        try {
            // Establish DB connection
            Connection con = db.getConnection();

            // Prepare SQL Insert Statement
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO appointments (name, email, phone, appointment_datetime, message) VALUES (?, ?, ?, ?, ?)"
            );

            // Set values from form
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, datetime);
            ps.setString(5, reason);

            // Execute the insert
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect with success alert
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        out.println("<script>alert('Appointment booked successfully!'); window.location='index.html';</script>");
    }
}
