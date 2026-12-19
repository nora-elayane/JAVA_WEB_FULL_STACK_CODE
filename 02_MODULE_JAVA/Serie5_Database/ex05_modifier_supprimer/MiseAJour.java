package ex05_modifier_supprimer;

import java.sql.*;

public class MiseAJour {
    static final String url = "jdbc:mysql://localhost:3306/centre" ;
    static final String user = "root" ;
    static final String password = "1234" ;

    static boolean changerMot(Connection c , int id , String newMot)throws SQLException{
        String sql = "UPDATE users SET password = ? WHERE id = ? " ;
        try(PreparedStatement stmt = c.prepareStatement(sql) ;
        ){
            stmt.setString(1 , newMot);
            stmt.setInt(2 , id);
           int res =  stmt.executeUpdate() ;
           if(res == 1) return true ;
        }
        return false ;
    }

    static boolean supprimerUser(Connection c , int id ) throws SQLException {
            String sql = "DELETE FROM users WHERE id = ?" ;
            try(PreparedStatement stmt = c.prepareStatement(sql)) {
                stmt.setInt(1 , id);
                int res = stmt.executeUpdate() ;
                if(res == 1) return true ;
            }
            return false ;
    }
    static void main(String[] args) {
        try(Connection c = DriverManager.getConnection(url , user , password);){
            if(changerMot(c , 1 , "newPass")){
                System.out.println("modifié : true");
            }else{
                System.out.println("non modifié");
            }
            if(supprimerUser(c , 2)) {
                System.out.println("supprime");
            }else{
                System.out.println("non supprimé"); }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
