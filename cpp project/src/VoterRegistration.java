import java.sql.* ;
import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;

import com.ManageConnection;
@WebServlet("/voterregistration")
public class VoterRegistration extends HttpServlet
{
    protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
    throws ServletException , IOException
    {
        try 
        {
            response.setContentType ( "text/html" ) ; 
            PrintWriter out = response.getWriter () ;
            Connection con = ManageConnection.getConnection();  
            Statement st = con.createStatement ();
            String fnm = request.getParameter ( "fname" ) ;
            String lnm = request.getParameter ( "lname" ) ;
            String dob = request.getParameter ( "dob" ) ;
            String gen = request.getParameter ( "gender" ) ;
            String mail = request.getParameter ( "mail" ) ;
            String dept = request.getParameter ( "dept" ) ;
            String pwd = request.getParameter ( "password" ) ;
            int check = 1;
            String regr = "" ;
            ResultSet rsv = st.executeQuery ( "SELECT email FROM voter" ) ;
            while ( rsv.next () )
            {
                if ( mail.equals ( rsv.getString (1) ) )
                {
                    check = 0 ;
                    break ;
                }
            }
            if ( check == 1 )
            {
                st.executeUpdate ( "INSERT INTO voter ( firstname , lastname , dob , gender , email , dept , password ) " + 
                                "VALUES ( '" + fnm + "' , '" + lnm + "' , '" + dob + "' , '" + gen + "' , '" + mail + "' , '" + dept + "' , '" + pwd + "' )" ) ;
                regr = "pass" ;
            }
            else
                regr = "fail";
            request.setAttribute ( "regr" , regr ) ;
            RequestDispatcher reqd = request.getRequestDispatcher("./voterlogin.jsp") ;
            reqd.forward ( request , response ) ;
            st.close () ;
            con.close () ;
        }
        catch (Exception e) { e.printStackTrace () ; }
   }
}