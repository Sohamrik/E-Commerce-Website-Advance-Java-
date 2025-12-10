package Client_model;

import java.util.ArrayList;

public class cart_pojo {
String a5,a1,a3;
int a2,a4;
	public cart_pojo(String s5, String s1, int id, String qntity, int s4) {
		// TODO Auto-generated constructor stub
		a5=s5;
		a1=s1;
		a2=id;
		a3=qntity;
		a4=s4;
	}
	public String getA5() {
		return a5;
	}
	public void setA5(String a5) {
		this.a5 = a5;
	}
	public String getA1() {
		return a1;
	}
	public void setA1(String a1) {
		this.a1 = a1;
	}
	public String getA3() {
		return a3;
	}
	public void setA3(String a3) {
		this.a3 = a3;
	}
	public int getA2() {
		return a2;
	}
	public void setA2(int a2) {
		this.a2 = a2;
	}
	public int getA4() {
		return a4;
	}
	public void setA4(int a4) {
		this.a4 = a4;
	}
	
	public double getTotalPrice()
	{
		double tp=0;
		tp=(a4)*Integer.parseInt(a3);
		return tp;
	}
}
