import java.sql.*;
class All_Methods{

    public static Connection conn()throws Exception{
        Class.forName("com.mysql.jdbc.Driver");
        Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
        return conn;
    }

    public String AddUser(String name,String email,String qualification,String skills,String dob){
        try{

        String query="insert into user (name,email,qualification,skills,dob) value('"+name +"','"+email+"','"+qualification+"','"+skills+"','"+dob+"')";
       
        Statement st=this.conn().createStatement();
        st.executeUpdate(query);
       
        return "Record Added Successfull";
        
        }catch(Exception e){
            return "Something Went Wrong While adding Record"+e;
        }
    
    }

    public void UserRecords(){
        try{

            String sql="Select * From user";
           
            Statement st=this.conn().createStatement();
            ResultSet rs=st.executeQuery(sql);
           
            System.out.println("ID \t"+" Name \t\t"+" Email \t\t"+" Qualification \t"+" Skills \t\t\t"+" Date Of Birth");
           
            while(rs.next()){
                System.out.println(rs.getInt(1)+"\t "+rs.getString(2)+"\t"+rs.getString(3)+"\t "+rs.getString(4)+"\t "+rs.getString(5)+"\t "+rs.getString(6));
            }
        }
        catch(Exception e){
            System.out.print("Something Went Wrong" +e);
        }
    }

    public void update(int id,String name,String email,String qualification,String skills,String dob){
        try{

        String query="update user set name='"+name+"', email='"+email+"',qualification='"+qualification+"',skills='"+skills+"',dob='"+dob+"' where user_id='"+id+"'";
       
        Statement st=this.conn().createStatement();
        st.executeUpdate(query);

        System.out.println("Record Updated Successfully");
       
        }catch(Exception e){
            System.out.println(name + email+ qualification + skills + dob + id);
            System.out.println("Something Went Wrong" +e);
        }

    }

    public void deleteUser(int id){
        try{

        String query="delete from user where user_id='"+id+"'";

        Statement st=this.conn().createStatement();
        st.executeUpdate(query);

        System.out.println("Record Deleted SuccessFully");

        }catch(Exception e){
            System.out.println("Something Went Wrong" +e);
        }

    }
}