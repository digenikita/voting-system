import java.sql.* ;
import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;

import com.ManageConnection;
@WebServlet("/voterlogincheck")
public class VoterLoginCheck extends HttpServlet
{
    protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
    throws ServletException , IOException
    
    {
    	Connection con = null;
        try
        {
        	
            response.setContentType ( "text/html" ) ;
            PrintWriter out = response.getWriter () ;
            con = ManageConnection.getConnection();
            String mail = request.getParameter ( "email" ) ;
            String pwd = request.getParameter ( "password" ) ;  
            request.setAttribute ( "mail" , mail ) ;
            Statement st = con.createStatement () ;
            boolean find = false ;
            ResultSet rs2 = st.executeQuery ( "SELECT email , password FROM voter" ) ; 
            while ( rs2.next () ) 
            {
                out.println ( "  dbmail : " + rs2.getString (1) + "  ipmail : " + mail + "  dbpwd : " + rs2.getString (2) + "  ippwd : " + pwd ) ;
                if ( ( rs2.getString (1).equals ( mail ) ) && ( rs2.getString (2).equals ( pwd ) ) )
                {
                    find = true ;
                    RequestDispatcher reqd = request.getRequestDispatcher ("loginotpemail") ;
                    reqd.forward ( request , response ) ;
                    break ;
                }
            } 
            if ( !find )
            {
                String votererror = "wrong" ;
                request.setAttribute ( "votererror" , votererror ) ;
                RequestDispatcher reqd = request.getRequestDispatcher ("/voterlogin.jsp") ;
                reqd.forward ( request , response ) ;
            }
            st.close () ;
            out.close () ;
        }
        catch ( Exception e ) 
        {
            
            e.printStackTrace () ; 
             
        }finally {
        	try {
        		if(con != null)
				con.close() ;
			} catch (SQLException e) {
				e.printStackTrace();
			}
        }
    }
}