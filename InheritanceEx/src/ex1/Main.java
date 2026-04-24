package ex1;

public class Main {
	public static void main(String[] args) {
		
		Dog d = new Dog(); //자식 객체
		
		//Dog 위 Animal 이라는 부모 클래스 멤버변수 사용
		d.name="빠삐"; // name="강아지"(Main) -> Dog -> Animal 이동 후 저장
		d.age=2;
		d.color="흰색";
		
		System.out.println("이름: "+d.name);
		System.out.println("나이: "+d.age+"살");
		System.out.println("색깔: "+d.color);
		
		d.eat(); //부모
		d.sleep(); //부모
		//d.show(); //부모
		d.bark(); //자식
		d.run(); //자식
		//자식 클래스 메서드 호출
	}
}
