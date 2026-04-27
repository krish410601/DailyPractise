package arraysdemo;
import java.util.*;

public class Arrays {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		int len=sc.nextInt();
		int arr[]=new int[len];
		for(int i=0;i<len;i++) {
			arr[i]=sc.nextInt();
		}
		for(int ele:arr)
			System.out.print(ele+"");
		
		
		System.out.println(Enum.OCT);
		System.out.print(Enum.JAN.days);
		
		
	}
	
}
