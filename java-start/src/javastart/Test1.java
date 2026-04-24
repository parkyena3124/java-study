package javastart;

class Person{
		String name;
		int age;
		
		Person(String name, int age){
			this.name= name;
			this.age =age;
		}


	void checkAdult(){
		System.out.println("이름: "+name+", "+"나이: "+age);
		
		if(age>=19) {
			System.out.println("성인입니다");
		}
		
		else if(age>=10&& age<19) {
		System.out.println("청소년입니다");
		}
		else if(age<10)
		System.out.println("소인입니다");
	}
}	

public class Test1 {
	public static void main(String[] args) {
		
		Person p = new Person("john", 19);
		
		p.checkAdult();
		
	}
}