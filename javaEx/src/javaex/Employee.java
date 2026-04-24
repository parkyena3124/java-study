package javaex;

public class Employee {//캡슐화(묶어놓은 것)
	private String name; //정보은닉
	private int no;
	private int pay;
	
	public Employee(String name, int no, int pay){//초기값
		this.name=name;
		this.no=no;
		this.pay=pay;
	}
	public void print(){//기능
		System.out.println("이름: "+name+", "+"사번: "+no+", "+"급여: "+pay);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		//this.name = name;
		System.out.println("이름은 수정할 수 없습니다");
	}
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		//this.no = no;
		System.out.println("사원 번호를 수정할 수 없습니다");
	}
	
	public int getPay() {
		return pay;
	}
	public void setPay(int pay) {
		if(pay<220) {
			System.out.println("월급이 최저임금 미만입니다. 확인해보세요");
		}else {
			System.out.println("급여를 설정합니다.");
		
		this.pay = pay;
	}
	}
}
