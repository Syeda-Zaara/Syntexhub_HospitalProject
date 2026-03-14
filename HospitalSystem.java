import java.sql.*;
import java.util.Scanner;

public class HospitalSystem {
    static final String url = "jdbc:mysql://localhost:3306/hospital_db";
    static final String user = "root";
    static final String password = "Saif*123";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            while(true){
                System.out.println("\n1 Add Patient");
                System.out.println("2 View Patients");
                System.out.println("3 Update Patient");
                System.out.println("4 Delete Patient");
                System.out.println("5 Exit");
                int choice = sc.nextInt();
                switch(choice){
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        System.out.print("Enter Gender: ");
                        String gender = sc.next();
                        System.out.print("Enter Disease: ");
                        String disease = sc.next();
                        System.out.print("Enter Admission Date (YYYY-MM-DD): ");
                        String date = sc.next();
                        String insert = "INSERT INTO patient(name,age,gender,disease,admission_date) VALUES(?,?,?,?,?)";
                        PreparedStatement ps = con.prepareStatement(insert);
                        ps.setString(1,name);
                        ps.setInt(2,age);
                        ps.setString(3,gender);
                        ps.setString(4,disease);
                        ps.setString(5,date);
                        ps.executeUpdate();
                        System.out.println("Patient Added");
                        break;
                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM patient");
                        while(rs.next()){
                            System.out.println(
                            rs.getInt("patient_id")+" "+
                            rs.getString("name")+" "+
                            rs.getInt("age")+" "+
                            rs.getString("gender")+" "+
                            rs.getString("disease")+" "+
                            rs.getDate("admission_date"));
                        }
                        break;
                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter New Disease: ");
                        String newDisease = sc.next();
                        String update = "UPDATE patients SET disease=? WHERE patient_id=?";
                        PreparedStatement ps2 = con.prepareStatement(update);
                        ps2.setString(1,newDisease);
                        ps2.setInt(2,id);
                        ps2.executeUpdate();
                        System.out.println("Updated Successfully");
                        break;
                    case 4:
                        System.out.print("Enter Patient ID: ");
                        int pid = sc.nextInt();
                        String delete = "DELETE FROM patient WHERE patient_id=?";
                        PreparedStatement ps3 = con.prepareStatement(delete);
                        ps3.setInt(1,pid);
                        ps3.executeUpdate();
                        System.out.println("Deleted Successfully");
                        break;
                    case 5:
                        System.exit(0);
                }
            }
        } catch(Exception e){
            System.out.println(e);
        }
    }
}
