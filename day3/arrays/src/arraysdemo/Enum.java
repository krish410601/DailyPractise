package arraysdemo;

public enum Enum {
	JAN(30),FEB(25),DEC(45),OCT(34);
	
	int days;
	private Enum(int days) {
		this.days=days;
	}
}
