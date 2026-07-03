package javabasics;

public class Decisionmaking {
	//if conditions

	public static void main(String[] args) {
	 int num =-23;
	 if(num>0){
		 System.out.println("positive");
		 
	 }
	 if(num % 2==0)
	 {
		 System.out.println("even");
	 }
	 else{
		 System.out.println("odd");
	 }
	 if(num<0)
	 {
		 System.out.println("negitive");
		 
	 }
	 else if(num==0)
	 {
		 System.out.println("Zero");
		 
	 }
	 else {
		 System.out.println("positive");
	 }
	 //switch case
	  int nooftasks = 2;
	  switch(nooftasks){
	  case 1:
		  System.out.println("20");
		  break;
	  case 2:
		  System.out.println("40");
		  break;
	  case 3:
		  System.out.println("65");
		  break;
	  case 4:
		  System.out.println("15");	
		  break;
	  
	  
	  }
	 
	  

	}

}

