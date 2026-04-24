package javastart;

import java.util.Scanner;

class StudentP{
	String name;
	int score;
	
	StudentP(String name, int score){
		this.name = name;
		this.score = score;
	}
}

public class StudentScore {
	public static void main(String[] args) {
		Scanner sr = new Scanner(System.in);
		
		System.out.print("학생 수를 입력하세요: ");
		int cnt = sr.nextInt();
		//학생 수만큼 배열 객체 생성
		sr.nextLine();
		StudentP [] stu = new StudentP [cnt];

		//반복문을 통해서 배열 요소 객체 생성
		//값을 키보드로부터 입력받음
		for(int i=0; i<stu.length; i++) {
			System.out.print((i+1)+"번째 학생 이름: ");
			String name = sr.nextLine(); 
			System.out.print((i+1)+"번째 학생 점수: ");
			int score = sr.nextInt();
			sr.nextLine();
			
			stu[i] = new StudentP(name, score);
			}
		//이름 검색
		while(true) {
			System.out.print("검색할 이름: ");
			String sname =sr.nextLine();
			
			if(sname.equals("멈춰") ) break; //while문 탈출
			boolean bool = false; 
			for(int j=0; j<stu.length; j++) {
				if(stu[j].name.equals(sname)) {
					System.out.println(sname+"의 점수는: "+ stu[j].score);
					bool=true;
					break; //for문 탈출 //break는 가장 가까운 반복문을 탈출한다 (1번만)
				}//if
			}//for
			if(!bool) { //boolean은 기본이 true -> false이면 !(not)
				System.out.println("존재하지않는 이름입니다");
				}//if
			}//while
		sr.close();
		System.out.println("프로그램을 종료합니다");
		}//main
}//public class
