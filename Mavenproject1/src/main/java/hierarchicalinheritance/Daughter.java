package hierarchicalinheritance;

public class Daughter extends Father{
	public void substraction(int a, int b) {
	int sub = a - b;
	System.out.println(sub);
}

	public static void main(String[] args) {
		Daughter obj2 = new Daughter();
		obj2.substraction(7, 2);
		obj2.display(25, 5);
		
		// TODO Auto-generated method stub

	}

}
