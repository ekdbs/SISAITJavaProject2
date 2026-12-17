package db;

import java.sql.*;

public class OracleInsert {
    public static void main(String[] args){
        String driver = "oracle.jdbc.driver.OracleDriver";
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "c##sisait";
        String password = "sisait1234";

        try{
            Class.forName(driver);
            System.out.println("jdbc driver loading success.");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("oracle connection success. \n");
            Statement stmt = conn.createStatement();

            String sql3 = "SELECT MAX(deptno) FROM dept";
            ResultSet rs3 = stmt.executeQuery(sql3);
            rs3.next();
            String max = rs3.getString("MAX(deptno)");
            int dno = Integer.parseInt(max) + 1;

            String ideptno = String.valueOf(dno), sdname = "IT", sloc = "SEOUL";
            String sql = "INSERT INTO dept VALUES ('"+ ideptno + "','" + sdname + "','" + sloc + "')";
            boolean b = stmt.execute(sql);
            if(!b) {
                System.out.println("Insert success. \n");
            } else{
                System.out.println("Insert fail. \n");
            }


            String sql2 = "SELECT * FROM dept ORDER BY deptno";
            ResultSet rs2 = stmt.executeQuery(sql2);
            while(rs2.next()){
                System.out.print(rs2.getString("deptno") + " ");
                System.out.print(rs2.getString("dname") + " ");
                System.out.println(rs2.getString("loc" ) + " ");
            }
        } catch ( Exception e){
            e.printStackTrace();
        }
//
//        catch(ClassNotFoundException e){
//            System.out.println("jdbc driver loading fail.");
//        }catch(SQLException e){
//            System.out.println("oracle connection fail.");
//        }
    }
}
