package superkeyword;

public class Supermethodchild extends Supermethodparent {
	public void show() {
		System.out.println("supermethodchild print ");
		super.display();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Supermethodchild objnew= new Supermethodchild();
		objnew.show();
	}

}
