package javastart;

import java.util.Scanner; //Scanner 클래스 사용하기 위해서
//import는 ctrl+shift+o
public class ConvertType {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); //키보드로 입력 위해서
		//import java.util.Scanner
		Scanner scanner = new Scanner(System.in);
		
		//문자열 입력
		System.out.print("숫자를 문자로 입력하세요: ");
			String a = sc.nextLine(); //nextLine()는 문자열 1줄
		System.out.print("숫자(실수)를 문자로 입력하세요: ");
			String input = scanner.nextLine(); 
			
		//문자열 -> 숫자로 변환
			int num = Integer.parseInt(a); //a(문자) -> num(정수)
			//Integer(정수): Wrapper class(래퍼 클래스)
			//Wrapper class: 기본형을 객체로 감싸는 클래스
			//Integer.parseInt(a): 문자 -> 정수 변환
			double d = Double.parseDouble(input);
			
		//숫자 -> 문자열
			String s1 = Integer.toString(num); //toString(문자로 변환)
							//toString 앞에 타입 지정
			String s2 = String.valueOf(num); //valueOf(문자로 변환)
							//valueOf: 타입 관계없음
			
			String str1 = Double.toString(d);
			String str2 = String.valueOf(d);
			
		//출력
			System.out.println("입력 문자열: "+ a);
			System.out.println("숫자로 변환: "+ num);
			System.out.println("다시 문자열로 변환(toString): "+ s1);
			System.out.println("다시 문자열로 변환(valueOf): "+ s2);
			
			System.out.println("입력 문자열: "+ d);
			System.out.println("숫자로 변환: "+ input);
			System.out.println("다시 문자열로 변환(valueOf): "+ str1);
			System.out.println("다시 문자열로 변환(valueOf): "+ str2);
			
			sc.close();
			scanner.close();
	}
}
