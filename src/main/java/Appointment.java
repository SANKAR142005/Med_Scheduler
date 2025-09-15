import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Appointment")  // This makes your servlet accessible at /Appointment
public class Appointment extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Appointments</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background:#f9f9f9; }");
        out.println("table { border-collapse: collapse; width: 80%; margin: 20px auto; box-shadow:0 2px 6px rgba(0,0,0,0.1);}"); 
        out.println("th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }");
        out.println("th { background-color: #f2f2f2; }");
        out.println("h2 { text-align: center; margin-top: 30px; }");
        out.println("a { display: block; text-align: center; margin-top: 20px; text-decoration: none; color: blue; }");
        out.println("</style></head><body>");
        out.println("<h2>All Appointments</h2>");

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM appointments")) {

            out.println("<table>");
            out.println("<tr><th>Name</th><th>Email</th><th>Phone</th><th>Appointment Date/Time</th><th>Message</th></tr>");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("phone") + "</td>");
                out.println("<td>" + rs.getString("appointment_datetime") + "</td>");
                out.println("<td>" + rs.getString("message") + "</td>");
                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='5'>No appointments found</td></tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            out.println("<p style='color:red; text-align:center;'>❌ Error fetching appointments: " + e.getMessage() + "</p>");
            e.printStackTrace();
        }

        out.println("<a href='index.html'>⬅ Back to Home</a>");
        out.println("</body></html>");
    }
}
