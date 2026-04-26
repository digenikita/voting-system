import java.util.* ;
import java.sql.* ;
import java.io.* ;
import javax.servlet.* ;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.* ;
@WebServlet("/registerotpemail")
public class RegisterOtpEmail extends HttpServlet
{
   protected void doPost ( HttpServletRequest request , HttpServletResponse response ) 
   throws ServletException , IOException
   {
      try
      {
         HttpSession session = request.getSession () ;
         String fnm = request.getParameter ( "fname" ) ;
         String lnm = request.getParameter ( "lname" ) ;
         String dob = request.getParameter ( "dob" ) ;
         String gen = request.getParameter ( "gender" ) ;
         String dept = request.getParameter ( "dept" ) ;
         String pwd = request.getParameter ( "password" ) ;
         String to = request.getParameter ( "email" ).toString () ;
         String from = "adpelectionvotingsystem@gmail.com" ;
         String password = "evoting123" ;
         Random rand = new Random () ;
         int otp = rand.nextInt ( 1000000 ) ;

         Properties props = new Properties();
         props.setProperty ( "mail.smtp.auth" , "true" );
         props.setProperty ( "mail.smtp.starttls.enable" , "true" );
         props.setProperty ( "mail.smtp.host" , "smtp.gmail.com" );
         props.setProperty ( "mail.smtp.port" , "587" ) ;

         request.setAttribute ( "otp" , otp ) ;
         request.setAttribute ( "mail" , to ) ;
         request.setAttribute ( "fname" , fnm ) ;
         request.setAttribute ( "lname" , lnm ) ;
         request.setAttribute ( "dob" , dob ) ;
         request.setAttribute ( "gender" , gen ) ;
         request.setAttribute ( "dept" , dept ) ;
         request.setAttribute ( "password" , pwd ) ;
         RequestDispatcher reqd = request.getRequestDispatcher ("/registerotpverify.jsp") ;
         reqd.forward ( request , response ) ;
      } 
      catch ( Exception e ) { throw new RuntimeException (e) ; }
   }
}