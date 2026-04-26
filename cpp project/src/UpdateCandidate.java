import java.sql.* ;
import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;

import com.ManageConnection;
@WebServlet("/updatecandidate")
public class UpdateCandidate extends HttpServlet
{
    protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
    throws ServletException , IOException
    {
        try
        {
            int cand = Integer.parseInt ( request.getParameter ( "candidate" ) ) ;
            String mail = request.getParameter ( "mail" ) ;
            String voted = request.getParameter ( "voted" ) ;
            PrintWriter out = response.getWriter () ;
            Connection con = ManageConnection.getConnection();
            Statement st = con.createStatement () ;
            if ( voted.equals ("no") )
            {
                st.executeUpdate ( "UPDATE candidates SET votes = ( votes + 1 ) WHERE id = " + cand ) ;
                st.executeUpdate ( "UPDATE voter SET votestatus = 'yes' WHERE email = '" + mail + "'" ) ;
            }
            response.sendRedirect ( "voterlogout" ) ; 
            st.close () ;
        }
        catch (Exception e) { e.printStackTrace () ; }
    }
}