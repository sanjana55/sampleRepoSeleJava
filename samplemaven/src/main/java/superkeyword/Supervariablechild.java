package superkeyword;

public class Supervariablechild extends Supervariableparent {
String color="Red";
public void printcolor() 
{
	System.out.println(color);
	System.out.println(super.color);//parent value

}

public static void main(String[] args) {
		
	Supervariablechild objcolor=new Supervariablechild();
	objcolor.printcolor();
	}

}

