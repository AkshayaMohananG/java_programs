package multilevelinheritance;

public class Son extends Father {

	public void greet(String s) {
		System.out.println("Hello");	// TODO Auto-generated method stub

	}
	
    public static void main(String[] args) {
		Son obj = new Son();
		obj.show(2, 3);
		obj.display(4, 2);
		obj.greet(null);
	}
	

}
