package exceptionhandling;
import java.util.Scanner;
public class ExceptionHandling {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        try {
	            System.out.println("Enter first number:");
	            int a = sc.nextInt();
	            System.out.println("Enter second number:");
	            int b = sc.nextInt();
	            int result = a / b;   
	            System.out.println("Division Result: " + result);
	            int arr[] = {10, 20, 30};
	            System.out.println("Enter array index (0-2):");
	            int index = sc.nextInt();
	            System.out.println("Array Value: " + arr[index]);  
	        }
	        catch (ArithmeticException e) {
	            System.out.println("Cannot divide by zero");
	        }
	        catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Invalid array index");
	        }
	        catch (Exception e) {
	            System.out.println("Exception occurred");
	        }
	        finally {
	            System.out.println("Program executed successfully.");
	        }
	        sc.close();
	    }
	}


