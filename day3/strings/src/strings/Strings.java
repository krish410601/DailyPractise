package strings;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Krishnaveni";
		String s1=str.concat("chintala");
		System.out.println(s1);
		String s2=str.repeat(3);
		System.out.println(s2);
		String s3=str.indent(5);
		System.out.println(s3);
		String s4=str.replace('K','k');
		System.out.println(s4);
		String s5=str.substring(0, 6);
		System.out.println(s5);
		

	}

}
