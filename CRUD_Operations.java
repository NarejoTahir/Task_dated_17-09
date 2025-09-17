import java.util.*;
class CRUD_Operations{
    
    public static void main(String [] arg){
        Scanner sc=new Scanner(System.in);
        All_Methods ob=new All_Methods();


        

        System.out.println("\n=================++++++++=============");
		System.out.println("   Welcome To Simple CRUD Operations    ");
		System.out.println("========================================");
       
       
        System.out.println("Press 1 For Fetch Record \nPress 2 For Add Record \nPress 3 For Update Record \nPress 4 For Delete Record \nPress 5 For Exit");
        int choise =sc.nextInt();

        

        switch(choise){
            case 1:
                ob.UserRecords();
                break;
            case 2:
                System.out.println("Enter User Name ");
                String name=sc.nextLine();
                System.out.println("Enter User Email ");
                String email=sc.nextLine();
                System.out.println("Enter User Qualification ");
                String q=sc.nextLine();
                System.out.println("Enter User Skills ");
                String skills=sc.nextLine();
                System.out.println("Enter User Date of Birth ");
                String dob=sc.nextLine();
                System.out.println(ob.AddUser(name,email,q,skills,dob));
                break;
            case 3:
                ob.UserRecords();
                System.out.println("Enter User Id");
                int id=sc.nextInt();
                System.out.println("Enter User Name ");
                String name1=sc.nextLine();
                System.out.println("Enter User Email ");
                String email1=sc.nextLine();
                System.out.println("Enter User Qualification ");
                String q1=sc.nextLine();
                System.out.println("Enter User Skills ");
                String skills1=sc.nextLine();
                System.out.println("Enter User Date of Birth ");
                String dob1=sc.nextLine();
                ob.update(id,name1,email1,q1,skills1,dob1);
                break;
            case 4:
                ob.UserRecords();
                System.out.println("Enter User Id");
                int id1=sc.nextInt();
                ob.deleteUser(id1);
                break;
            case 5:
                System.exit(0);
                break;
            default:
                System.out.println("Kindly Press A Valid No");
                System.exit(0);

        }

    }
}