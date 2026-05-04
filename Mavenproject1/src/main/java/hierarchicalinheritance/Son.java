package hierarchicalinheritance;

public class Son extends Father{
	public void show(int a, int b) {
		int sum = a+b;
		System.out.println(sum);
	}

	public static void main(String[] args) {
		Son obj = new Son();
		obj.display(10, 2);
		obj.show(5, 5);
		// TODO Auto-generated method stub

	}

}
