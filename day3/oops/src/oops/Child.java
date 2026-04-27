package oops;

public class Child extends Parent{
	public Child() {
		System.out.println("calling child cls constructor while creating obj for child");
	}
	
	@Override
	public void m1() {
		super.m1();
		System.out.println("same m1() overriden from parent");
	}
	
	public void m2() {
		System.out.println("this belongs to child");
	}
}
