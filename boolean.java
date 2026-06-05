import java.util.*;
public class boolean
{
	public static void main(String[] args) {
	    Scanner p = new Scanner(System.in);
		System.out.print("Enter the Size of Array: ");
		int n = p.nextInt();
		int a[]= new int[n];
		System.out.print("Enter the Number: ");
		for(int i=0;i<n;i++){
		    a[i]= p.nextInt();
		}
		boolean b = true;
		for(int i=0;i<n-1;i++){
		    b = true;
		    if(a[i]<a[i+1]){
		        b=false;
		        break;
		    }
		}
		if(b){
		System.out.print("The Array is Sorted");
		}
		else{
		    System.out.print("The Array is Unsorted");
		}
	}
}