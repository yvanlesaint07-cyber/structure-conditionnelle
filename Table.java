package file;
import java.util.Scanner;
import java.util.*;
public class Table {

	public static void main(String[] args) {
		
		System.out.println("saisir une valeur :");
		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		if(N>0) {
			System.out.println("la valeur est positive :");
		}
		else if(N<0) {
			System.out.println("la valeur est negative :");
		}
		else {
			System.out.println("la valeur est nulle:");
		}
		
	}

}
