import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;
@WebServlet("/voterlogout")
public class VoterLogout extends HttpServlet
{
    protected void doGet ( HttpServletRequest request , HttpServletResponse response ) 
    throws ServletException , IOException
    {
        try
        {
            HttpSession session = request.getSession () ;
            session.invalidate () ;
            response.sendRedirect ( "./voterlogin.jsp" ) ;
        }
        catch (Exception e) { e.printStackTrace () ; }
    }
}