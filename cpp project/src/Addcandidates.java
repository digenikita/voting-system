import java.sql.* ;
import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;

import com.ManageConnection;
@WebServlet("/addcandidates")
public class Addcandidates extends HttpServlet
{
    protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
    throws ServletException , IOException
    {
        try
        {
            String fname = request.getParameter ( "fname" ) ;
            String lname = request.getParameter ( "lname" ) ;
            String mail = request.getParameter ( "mailid" ) ;
            String gen = request.getParameter ( "gender" ) ;
            Connection con = ManageConnection.getConnection();
            Statement st = con.createStatement () ;
            st.executeUpdate ( "INSERT INTO candidates ( firstname , lastname , email , gender ) VALUES ( '" + fname + "' , '" + lname +
                               "' , '" + mail + "' , '" + gen + "' )" ) ;
            RequestDispatcher reqd = request.getRequestDispatcher ( "adminloggedin" ) ;
            reqd.forward ( request , response ) ;
            st.close () ;
        }
        catch (Exception e) { e.printStackTrace () ; }
    }
}
