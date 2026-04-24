package test;

//부모/슈퍼클래스
public class AnimalParent{
	String name;
	int age;
	
	public void speak() {
		System.out.println(name+"가 소리를 냅니다");
	}
	public void info() {
		System.out.println("이름: "+ name+", "+"나이: "+age+"세");
	}


	AnimalParent(String name, int age){
		this.name=name;
		this.age=age;
	}
}