package pack2;

import pack1.Parent; 
//public 클래스는 어느 곳에서나 객체 생성 가능, 다른 패키지 일 경우는 import 를 해야함

public class MainTest {
	
		public static void main(String[] args) {
			Parent pa = new Parent(); //다른 패키지라서 접근이 안됨
			Child ch = new Child();
			
			System.out.println("=== 일반 객체 접근 ===");
			System.out.println("public a = "+ pa.a);
			//System.out.println("protected b = "+ pa.b);
			//System.out.println("default c = "+ pa.c);
			//System.out.println("private d = "+ pa.d);
			
			//자식 클래스 접근
			ch.printChild();
		}
}
