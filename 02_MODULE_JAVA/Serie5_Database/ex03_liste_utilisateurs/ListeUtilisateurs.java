package ex03_liste_utilisateurs;

import java.sql.*;

public class ListeUtilisateurs {
    static final String url = "jdbc:mysql://localhost:3306/centre" ;
    static final String user = "root" ;
    static final String pasword = "1234" ;
    static Connection conn = null ;

    public static void getConnection(){
        try{
            conn = DriverManager.getConnection(url , user , pasword) ;
            System.out.println("connection reussite");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public static void closeConnection() {
        if(conn != null) {
            try{
                conn.close();
                System.out.println("connexion fermé !");
            }catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void main(String[] args) {
        getConnection();
        String sql = "SELECT * FROM users" ;
        try{
            Statement stmt = conn.createStatement();
            ResultSet res =  stmt.executeQuery(sql) ;
            Statement stmt2 = conn.createStatement() ;
            ResultSet to = stmt2.executeQuery("SELECT COUNT(*) AS total FROM users") ;
            while(res.next()) {
                System.out.println("ID : " + res.getInt("id")  + " , Username : " + res.getString("username") );
            }
            while(to.next()) {
                System.out.println("total : " + to.getInt("total"));
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        closeConnection();
    }
}
