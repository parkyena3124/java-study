package pack1;

public class ParentTest {
	public static void main(String[] args) {
		Parent p = new Parent();
	
	System.out.println("=== 같은 패키지 테스트 ===");
	System.out.println("public a = " + p.a); //모든 패키지 다 접근 가능
	System.out.println("protected b = " + p.b); //동일 패키지면(상속 o) 접근 가능
	System.out.println("default c = " + p.c); //동일 패키지(상속 x)면 접근 가능
    //System.out.println("privated d = " + p.d); //d 변수: 다른 클래스이기 때문에 불가능
	//Parent 클래스의 d 변수: private -> 동일 클래스가 아니라서 접근 불가
	
	System.out.println("=== 메서드 호출 ===\n");
	p.show();
	}
}