package inheritance;

public class MultilevelChild extends MultilevelParent {
	public void Child()
	{
		System.out.println("Child class");
		}
	public static void main(String[] args) {
		MultilevelChild obj=new MultilevelChild();
		obj.grandParent();
		obj.parent();
		obj.Child();

	}

}
