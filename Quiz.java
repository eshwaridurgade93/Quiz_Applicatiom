package com.velocity.java;
import java.sql.*;
import java.util.*;

public class Quiz {
	
	Scanner sc = new Scanner(System.in);

public void Student_Registeration()
{
    System.out.println("Enter the first name : ");
    String first_name = sc.next();
    System.out.println("Enter the last name : ");
    String last_name = sc.next();
    System.out.println("Enter the username : ");
    String username = sc.next();
    System.out.println("Enter the password : ");
    String password = sc.next();
    System.out.println("Enter the city : ");
    String city = sc.next();
    System.out.println("Enter the mail id : ");
    String mail_id = sc.next();
    System.out.println("Enter the mobile number : ");
    long mobile_number = sc.nextLong();
    
    try {
        Connection c = getConnection();

        String sql = "INSERT INTO student "
                   + "(first_name, last_name, username, password, city, email, mobile) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = c.prepareStatement(sql);

        ps.setString(1, first_name);
        ps.setString(2, last_name);
        ps.setString(3, username);
        ps.setString(4, password);
        ps.setString(5, city);
        ps.setString(6, mail_id);
        ps.setLong(7, mobile_number);

        ps.executeUpdate();

        System.out.println("Student registered successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void Student_Login() 
{
	System.out.println("Enter the username : ");
    String username = sc.next();
    System.out.println("Enter the password : ");
    String password = sc.next();
   
        try {
            Connection c = getConnection();

            String sql = "SELECT * FROM student WHERE username=? AND password=?";
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login successful");
            } else {
                System.out.println("Invalid username or password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
}

public void Display_the_list_of_questions() 
{
	 System.out.println("------ Quiz Questions ------");

	    ArrayList<String> questions = new ArrayList<>();

	    questions.add("1.What type of programming language is java?\1.OOP\2.Procedural\3.Functional\4.None of the above");
	    questions.add("2.Who is called Father of Java?\1.Oracle\2.James Gosling\3.Sundar Pichai\4.Elon Musk");
	    questions.add("3.Which among the following is not an Builtin package in java?\1.lang \2.sql\3.util \4.MyClass");
	    questions.add("4.Which keyword is used to define a class in Java?\n1.class\n2.object\n3.define\n4.create");
	    questions.add("5.Which of the following is not an OOP'S concept?\1.Collection\2.Inheritance\3.Polymorphism\4.Encapsulation");
	    questions.add("6.Which of the following is not a method in Exception Handling?\1.try()\2.catch()\3.throw()\4.static()");
	    questions.add("7.Which of the following are primitive data types in java?\1.float\2.double\3.string\4.char");
	    questions.add("8.Which keyword is used to create object?\1.new\2.create\3.make\4.object");
	    questions.add("9.Which loop is used to repeat code?\1.if\2.for\3.switch\4.break");
	    questions.add("10.What are the types of Collection Framework in Java?\1.Set\2.Map\3.Array\4.Collection");

	    for (String q : questions) {
	        System.out.println(q);
	        System.out.print("Enter your choice: ");
	        sc.nextInt();   // only taking input
	        System.out.println("----------------------------");
	    }
}

public void Store_quiz_result_into_database()
{
	
	System.out.println("------ Store Quiz Result ------");

    System.out.print("Enter student id: ");
    int studentId = sc.nextInt();

    System.out.print("Enter score: ");
    int score = sc.nextInt();
    
    try {
        Connection c = getConnection();
        String sql = "INSERT INTO result(student_id, score) VALUES(?, ?)";
        PreparedStatement ps = c.prepareStatement(sql);

        ps.setInt(1, studentId);
        ps.setInt(2, score);

        ps.executeUpdate();

        System.out.println("Quiz result stored successfully");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void Display_Quiz_result() 
{
	System.out.println("------ Display Quiz Result ------");

    System.out.print("Enter student id: ");
    int studentId = sc.nextInt();

    try {
        Connection c = getConnection();
        String sql = "SELECT score FROM result WHERE student_id=?";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int score = rs.getInt("score");
            System.out.println("Your Quiz Score: " + score);
        } else {
            System.out.println("No result found for this student ID");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
	
public void Display_all_students_score_as_per_ascending_order() {

    System.out.println("------ All Students Scores (Ascending) ------");

    String sql =
        "SELECT s.first_name, s.last_name, r.score " +
        "FROM student s JOIN result r " +
        "ON s.student_id = r.student_id " +
        "ORDER BY r.score ASC";

    try {
        Connection c = getConnection();

        if (c == null) {
            System.out.println("Database connection failed");
            return;
        }

        PreparedStatement ps = c.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("First name>> " + rs.getString("first_name"));
            System.out.println("Last name>> " + rs.getString("last_name"));
            System.out.println("Score>> " + rs.getInt("score"));
            System.out.println("----------------------------");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void Fetch_student_score_by_using_id() {

    System.out.println("------ Fetch Student Score ------");
    System.out.print("Enter student id: ");
    int id = sc.nextInt();

    try {
        Connection c = getConnection();

        String sql = "SELECT score FROM result WHERE student_id=?";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Score is>> " + rs.getInt("score"));
        } else {
            System.out.println("Student ID not found");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

	    public void Add_question_with_4_options_into_database() {

	        System.out.println("------ Add Question ------");
	        sc.nextLine();

	        System.out.print("Enter question: ");
	        String question = sc.nextLine();

	        System.out.print("Option 1: ");
	        String option1 = sc.nextLine();
	        System.out.print("Option 2: ");
	        String option2 = sc.nextLine();
	        System.out.print("Option 3: ");
	        String option3 = sc.nextLine();
	        System.out.print("Option 4: ");
	        String option4 = sc.nextLine();

	        System.out.print("correct_option (1-4): ");
	        int correct = sc.nextInt();

	        try {
	            Connection c = getConnection();
	            String sql = "INSERT INTO question(question,option1,option2,opt3,opt4,correct_option) VALUES(?,?,?,?,?,?)";

	            PreparedStatement ps = c.prepareStatement(sql);
	            ps.setString(1, question);
	            ps.setString(2, option1);
	            ps.setString(3, option2);
	            ps.setString(4, option3);
	            ps.setString(5, option4);
	            ps.setInt(6, correct);

	            ps.executeUpdate();
	            System.out.println("Question added successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	
	
	public static Connection getConnection() {
	    Connection c = null;
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        c = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/quiz_app",
	            "root",
	            "Girish05"
	        );
	        System.out.println("Database connected successfully");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return c;
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Quiz q = new Quiz();
		
		System.out.println("1.Student Registeration");
		System.out.println("2.Student Login");
		System.out.println("3.Display the list of questions");
		System.out.println("4.Store quiz result into database");
		System.out.println("5.Dispaly Quiz result");
		System.out.println("6.Display all students score as per ascending order");
		System.out.println("7.Fetch student score by using id");
		System.out.println("8.Add question with 4 options into database");
		System.out.println("=============================================================================");
		
		
		System.out.println("Enter your choice-");
		int choice = sc.nextInt();
        switch(choice)
        {
        	case 1 : 
        		q.Student_Registeration();
        		break;
        	case 2 : 
        		q.Student_Login();
        		break;
        	case 3 : 
        		q.Display_the_list_of_questions();
        		break;
        	case 4 : 
        		q.Store_quiz_result_into_database();
        		break;
        	case 5 : 
        		q.Display_Quiz_result();
        		break;
        	case 6 : 
        		q.Display_all_students_score_as_per_ascending_order();
        		break;
        	case 7 : 
        		q.Fetch_student_score_by_using_id();
        		break;
        	case 8 : 
        		q.Add_question_with_4_options_into_database();
        		break;
    default : 
    	System.out.println("Invalid Choice");
    break;
        		}
       
        sc.close();
}

}