package Assignment;

public class Person {
	String name;
	int age;
	String city;
	double height;
	public static int totalpeaple=0;
	public void displayInfo() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("City:"+city);
		System.out.println("Height:"+height+"m");
		System.out.println(" ");
	}

	public void setheight(double height1) {
		double oldheight=height;
		height=height1;
		System.out.println("Height changed from "+oldheight+ "to"+height+"m");
    }
	public void  birthday() {
		age++;
		System.out.println(name +" had a birthday! Now"   + age + "  years old.");
	}
	public static void showtotalpeaple() {
	System.out.println("Total peaple "+totalpeaple);
	}
	}

