package staticex;

//static 변수는 클래스가 메모리에 로딩될 때 생성
//모든 객체가 공유
//객체 없이 사용 가능(클래스 이름으로 접근)
//한 번만 생성됨(끝까지)

class Counter2{
	static int cnt = 0; //static 변수
	
	static void increase() { //static 메서드
		cnt++;
	}
}

public class StaticTest2 {
	public static void main(String[] args) {
		//객체 생성 X
		Counter2.increase(); //cnt=1
		Counter2.increase(); //cnt=2
		
		System.out.println("count: "+ Counter2.cnt); //2 	//(cnt+1)+(cnt+1)
	}
}
//객체 생성없이 되는 이유는 StaticTest1은 public인데, StaticTest2는 static이기때문에
//static은 특정 객체의 소유가 아니라 클래스 전체의 공유 자산, 누구의 것도 아니기에 누구든 이름을 부르면 대답함
//cnt는 static의 변수이기에 계산(cnt++)을 2번한게 그대로 cnt에 들어감
