package Assignment;

public class Persontest {

	public static void main(String[] args) {
		Person person1 = new Person();
		person1.name="Alice";
		person1.age=25;
		person1.city="New York";
		person1.height=1.65;
		Person.totalpeaple++;
	
		Person person2 = new Person();
		person2.name="Bob";
		person2.age=30;
		person2.city="London";
		person2.height=1.75;
		Person.totalpeaple++;
		
		Person person3 = new Person();
		person3.name="Mwizerwa";
		person3.age=22;
		person3.city="Pars";
		person3.height=0.0;
		Person.totalpeaple++;
		
		person1.displayInfo();
		person2.displayInfo();
		person3.displayInfo();	
		System.out.println("===== Setting Height ======= ");
		person1.setheight(1.68);
		person1.setheight(1.82);
		System.out.println();
		System.out.println("===== Birth Day Time! ======= ");
		person1.birthday();
		System.out.println();
		
		//loop for create 5 user  
		for (int i =1; i<=5; i++) {
			Person personv= new Person();
			personv.name = "Person " + i;
			personv.age=20 +i;
			personv.city = "city " + i;
			personv.height = 1.60 + (i * 0.02);
		    personv.totalpeaple++;
		    personv.displayInfo();
		    Person.showtotalpeaple();		
		}
		
		
		
	}

}
