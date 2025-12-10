package Admin_model;

public class admin_pojo_product {
	String s1,s2,s5;
	int s3, s4;
	public admin_pojo_product(int pro_id, String pro_name, String pro_desp, int pro_price, String pro_img) {
		// TODO Auto-generated constructor stub
		s1=pro_name;
		s2=pro_desp;
		s3=pro_id;
		s4=pro_price;
		s5=pro_img;
		
	}
	public String getS1() {
		return s1;
	}
	public void setS1(String s1) {
		this.s1 = s1;
	}
	public String getS2() {
		return s2;
	}
	public void setS2(String s2) {
		this.s2 = s2;
	}
	public String getS5() {
		return s5;
	}
	public void setS5(String s5) {
		this.s5 = s5;
	}
	public int getS3() {
		return s3;
	}
	public void setS3(int s3) {
		this.s3 = s3;
	}
	public int getS4() {
		return s4;
	}
	public void setS4(int s4) {
		this.s4 = s4;
	}
	
	
}
