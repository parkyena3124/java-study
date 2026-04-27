package staticex;

	class Counter{
	int cnt = 0; //일반 변수
	
	void increase() {
		cnt++;
	}
}

public class StaticTest1 {
	public static void main(String[] args) {
		Counter c1 = new Counter(); //객체 생성1
		Counter c2 = new Counter(); //객체 생성2
		
		c1.increase(); //객체1에 +1
		c2.increase(); //객체2에 +1
		//일반 변수는 객체마다 각각의 기억장소가 생성된다
		System.out.println("c1: "+c1.cnt); //1 	//(cnt+1)
		System.out.println("c2: "+c2.cnt); //1 	//(cnt+1)
	}
}
//StaticTest1: 각자 한 번씩 불려져서 각각 1씩 더해져서 1,1
//StaticTest2: 하나에 2번이 불려져서 2가 더해져 2
