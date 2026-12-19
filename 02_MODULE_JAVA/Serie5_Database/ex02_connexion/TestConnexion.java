package ex02_connexion;
import java.sql.* ;

public class TestConnexion {
    static final String url = "jdbc:mysql://localhost:3306/centre" ;
    static final String user = "root" ;
    static final String password = "1234" ;

    static void main(String[] args)  {
        Connection conn = null ;
        try{
            //  Class.forName("com.mysql.cj.jdbc.Driver") ;
        conn =  DriverManager.getConnection(url , user , password) ;
            System.out.println("connexion réussie");}
        catch (SQLException e) {
            throw new RuntimeException(e);
        }// catch (ClassNotFoundException e) System.out.println(e.getMessage());}
         finally {
            if(conn != null) {
                try{
                        conn.close();
                    System.out.println("connexion fermé");

                }catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
            }

        }
    }
}
