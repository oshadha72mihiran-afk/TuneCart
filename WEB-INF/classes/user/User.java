package user;

import java.sql.Date;

public class User {
	 private String email;
	    private String password;
	    private String name;
	    private int age;
	    private String address;
	    private Date dob;
	    private String nic;
	    private int id;          // new
	    private String userType; // new
	    private String userName;
	  

	    public String getUserName() { return userName; }
	    public void setUserName(String userName) { this.userName = userName; }

	    



	    public User() {}

	    public User(String email, String password, String name, int age, String address, Date dob, String nic) {
	        this.email = email;
	        this.password = password;
	        this.name = name;
	        this.age = age;
	        this.address = address;
	        this.dob = dob;
	        this.nic = nic;
	    }
	 // Add to constructor
	    public User(int id, String email, String password, String name, int age, String address, Date dob, String nic, String userType) {
	        this.id = id;
	        this.email = email;
	        this.password = password;
	        this.name = name;
	        this.age = age;
	        this.address = address;
	        this.dob = dob;
	        this.nic = nic;
	        this.userType = userType;
	    }

	    // Getters
	    public int getId() { return id; }
	    public String getUserType() { return userType; }

	    // Setters
	    public void setId(int id) { this.id = id; }
	    public void setUserType(String userType) { this.userType = userType; }


	    // Getters
	    public String getEmail() { return email; }
	    public String getPassword() { return password; }
	    public String getName() { return name; }
	    public int getAge() { return age; }
	    public String getAddress() { return address; }
	    public Date getDob() { return dob; }
	    public String getNic() { return nic; }

	    // Setters
	    public void setEmail(String email) { this.email = email; }
	    public void setPassword(String password) { this.password = password; }
	    public void setName(String name) { this.name = name; }
	    public void setAge(int age) { this.age = age; }
	    public void setAddress(String address) { this.address = address; }
	    public void setDob(Date dob) { this.dob = dob; }
	    public void setNic(String nic) { this.nic = nic; }
	}