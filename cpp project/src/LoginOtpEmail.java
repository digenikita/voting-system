import java.util.* ;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.sql.* ;
import java.io.* ;
import java.net.Authenticator;

@WebServlet("/loginotpemail")
public class LoginOtpEmail extends HttpServlet
{
   protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
   throws ServletException , IOException
   {
      try
      {
         HttpSession session = request.getSession () ;
         String to = request.getAttribute ( "mail" ).toString () ;
         String from = "adpelectionvotingsystem@gmail.com" ;
         String password = "evoting123" ;
         Random rand = new Random () ;
         int otp = rand.nextInt ( 1000000 ) ;

                  request.setAttribute ( "otp" , otp ) ;
         request.setAttribute ( "mail" , to ) ;
         RequestDispatcher reqd = request.getRequestDispatcher ("/loginotpverify.jsp");
         reqd.forward ( request , response ) ;
      } 
      catch ( Exception e ) { throw new RuntimeException (e) ; }
   }
}