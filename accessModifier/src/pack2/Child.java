package pack2;

import pack1.Parent;

public class Child extends Parent{ //Parent 클래스에서 상속
		public void printChild() { //설계도의 메서드는 호출해야 실행
			System.out.println("=== 자식 클래스 접근 ===");
			System.out.println("public a = "+ a);
			System.out.println("protected b = "+ b);
			//System.out.println("default c = "+ c); //default: 동일 패키지만 접근 가능, 상속x
			//System.out.println("private d = "+ d); //동일 클래스에서만 접근 가능
		}
}
