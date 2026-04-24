package javastart;

import java.util.Scanner;

class BookA{
	String title;
	int price;
	
	BookA(String title, int price){
		this.title=title;
		this.price=price;
	}
}

public class BookArray {
	public static void main(String[] args) {
		 
		 BookA [] d = new BookA[3];
		 Scanner sr = new Scanner(System.in);
		 
		 for(int i=0; i<d.length; i++) {
			 System.out.print("제목을 입력하세요: ");
			 String title = sr.nextLine();
			 System.out.print("가격을 입력하세요: ");
			 int price = sr.nextInt();
			 sr.nextLine();
			 
			 d[i] = new BookA(title, price); //배열 요소 객체 생성
		 }
		 
		 for(int j=0; j<d.length; j++) {
			 System.out.println("제목은: "+ d[j].title +", " + "가격은: "+d[j].price);
		 }
		 sr.close();
	}
}
