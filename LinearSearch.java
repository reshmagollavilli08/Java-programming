import java.util.*;
public class LinearSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the size of an array: ");
		int n =  sc.nextInt();
		
		int[] ar = new int[n];
		System.out.println("enter "+n" values:");
		for(int i=0;i<n;i++) {
			System.out.print("ar ["+i+"]= ");
			a[i] = sc.nextInt();
		}
		System.out.print("enter the value to search: ");
		int key = sc.nextInt();
		int pos = -1;
		
		for(int i=0; i<ar.length;i++)
		{
			if(ar[i]==key) {
				pos = i;
				Break;
			}
		}
		
		if(pos==-1)
		System.out.println(key + "not found");
		else
			System.out.println(key + "found at position "+pos);

	}

}