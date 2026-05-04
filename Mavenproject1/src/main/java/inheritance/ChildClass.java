package inheritance;

public class ChildClass extends ParentClass { 

	public static void main(String[] args) {
		ChildClass obj1 = new ChildClass();
		obj1.show();
		obj1.instmethod(3, 2);
		// TODO Auto-generated method stub

	}
public void show() {
	System.out.println("Hii");
}
}