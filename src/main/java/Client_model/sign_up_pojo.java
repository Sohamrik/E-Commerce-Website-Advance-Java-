package Client_model;

public class sign_up_pojo {
String name,address,email_id,user_name,pass_word;
long phn_no;
	public sign_up_pojo(String s1, String s2, String s3, long s4, String s5, String s6) {
		// TODO Auto-generated constructor stub
		name= s1;
		address= s2;
		email_id= s3;
		phn_no= s4;
		user_name= s5;
		pass_word= s6;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmail_id() {
		return email_id;
	}
	public void setEmail_id(String email_id) {
		this.email_id = email_id;
	}
	public String getUser_name() {
		return user_name;
	}
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	public String getPass_word() {
		return pass_word;
	}
	public void setPass_word(String pass_word) {
		this.pass_word = pass_word;
	}
	public long getPhn_no() {
		return phn_no;
	}
	public void setPhn_no(long phn_no) {
		this.phn_no = phn_no;
	}

}
