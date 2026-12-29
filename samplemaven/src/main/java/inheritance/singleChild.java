package inheritance;

public class singleChild extends singleParent {
public void print()
{
	System.out.println("Child class");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	singleChild objchild=new singleChild();
	objchild.display();
	objchild.print();
	}

}
