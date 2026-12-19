package ex06_injection_sql;

import java.sql.*;

public class Injection {
    static final String url = "jdbc:mysql://localhost:3306/centre" ;
    static final String user = "root" ;
    static final String pass = "1234" ;

    static boolean connexionFaible(Connection c, String username , String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = '" + username + "' AND  password = '" + password + "'" ;
        try(Statement stmt = c.createStatement()) {
            ResultSet res = stmt.executeQuery(sql);
           return res.next() ;
        }
    }

    static boolean connexionSure(Connection c, String username , String password) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ? " ;
        try(PreparedStatement stmt = c.prepareStatement(sql)){
            stmt.setString(1 , username);
            stmt.setString(2 , password);
            ResultSet res = stmt.executeQuery();
            return res.next() ;
            }
        }

    static void main(String[] args) {
        try(Connection c = DriverManager.getConnection(url , user , pass)){
            if(connexionFaible(c , "aya" , "newPass")){
                System.out.println("Faible , bon mot de passe : true");
            }else{
                System.out.println("Faible , bon mot de passe : false");

            }
            if(connexionFaible( c, "aya" , "' OR '1'='1"))
            { System.out.println("Faible , saisi piege: true");
            }else{
                System.out.println("Faible , saisi piege : false");
            }

            if(connexionSure(c , "aya" , "newPass")){
                System.out.println("Sure , bon mot de passe : true");
            }else{
                System.out.println("Sure , bon mot de passe : false");

            }
            if(connexionSure( c, "aya" , "' OR '1' = '1' "))
            { System.out.println("Faible , saisi piege: true");
            }else{
                System.out.println("Faible , saisi piege : false");
            }
        }catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }
}
