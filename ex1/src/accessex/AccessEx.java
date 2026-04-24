package accessex;
	class Sample{
		public int a;
		private int b;
		int c; //default 생략
		
		public void pri(){
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
	}
public class AccessEx {
	public static void main(String[] args) {
		Sample sample = new Sample();
		sample.a = 10;
		//sample.b = 10; //class Sample에 있는 b와 sample.b에 있는 b는 서로 다른 클래스
		sample.c = 10;
		
		
		sample.pri();
	}	
}
