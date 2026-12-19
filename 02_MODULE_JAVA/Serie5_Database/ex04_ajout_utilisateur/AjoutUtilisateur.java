package ex04_ajout_utilisateur;

import java.sql.*;

public class AjoutUtilisateur {
    static final String url = "jdbc:mysql://localhost:3306/centre" ;
    static final String user = "root" ;
    static final String pasword = "1234" ;

    static int ajouter(Connection c , String name , String pass) throws  SQLException{
        try(PreparedStatement stmt = c.prepareStatement("INSERT INTO users(username , password) VALUES(? , ?)"))
        {
        stmt.setString(1 , name);
        stmt.setString(2 , pass);
        return  stmt.executeUpdate() ;
    }
    }

    static void main(String[] args) {
        try(Connection c = DriverManager.getConnection(url , user , pasword)) {
            if(ajouter(c , "sara" , "abc123") == 1) {
                System.out.println("ligne ajouté");
            }else{
            }
        }catch(SQLIntegrityConstraintViolationException e){
            System.out.println("user name deja utilisé");
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }



}
