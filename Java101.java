Primitive Variables (Simple Values - Stored Directly in Memory)
  - int 
  - double 
  - boolean 
  - char 
  

Reference Variables (Complex Values - Stored in a Memory Address that points to a Heap - Multiple)
  - String 
  - Array 
  - Object 

  Steps for Every Variable 
  1. Declaration - int age; 
  2. Assignment - age = 29; 


  User Input (Scanner) 
  Scanner - Object that allows to accept user input 
  import java.util.Scanner - Top of File 
      util - Package 
      Scanner - Class 
  
Scanner scanner = new Scanner(System.in); - Creates a new scanner object to accept user input
scanner.close(); - closes the scanner object created above (at the end)

System.out.println("enter your name");
String name = scanner.nextLine();  - Declaration = Assignment  
System.out.print(name); 
    print(name); = Same Line 
    println(name); = Different Line 

System.out.println("enter your age");
int age = scanner.nextInt(); 
System.out.print(age);

System.out.println("enter your gpa");
double gpa = scanner.nextDouble();
System.out.print(gpa);

System.out.println("Are you Employed");
boolean isEmployed = scanner.nextBoolean();
System.out.println(isEmployed);

Problem & Solution:
If you do 2 Back to Back 'next methods to accept input' can sometimes not clear the previous assignment as expected, 
This is the solution to Make sure there is a buffer and the previous variable assignment is cleared 

System.out.println("enter your name");
String name = scanner.nextLine();  
scanner.nextLine(); -- Clears the Previous Variable Value Assigned to the Scanner Object so the next one can be used to Assign Name
    

System.out.println("enter your age");
int age = scanner.nextInt(); 

System.out.print(name + " " + age);
scanner.close(); 




Example: Making a Mad Libs Game with User Input 

import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
	
		Scanner scanner = new Scanner (System.in);
		
		String adjective1;
		String noun1;
		String adjective2;
		String verb1;
		String adjective3; 
		
		System.out.print("Enter an adjective (description):");
		adjective1 = scanner.nextLine();
		System.out.print("Enter an noun (animal or person):");
		noun1 = scanner.nextLine();
		System.out.print("Enter an adjective (description):");
		adjective2 = scanner.nextLine();
		System.out.print("Enter an verb (Ending with -ing:");
		verb1 = scanner.nextLine();
		System.out.print("Enter an adjective (description):");
		adjective3 = scanner.nextLine();
		
		System.out.println();
		System.out.println("Here is the Madlib Story:");
		System.out.println();
		System.out.println("Today I went to a " + adjective1 + " zoo");
	
		System.out.println("In an exhibit, I saw a " + noun1 + ".");
		
		System.out.println("The " + noun1 + " was " + adjective2 + " and " + verb1 + "!");
		
		System.out.println("It was " + adjective3 + "!");
		
		scanner.close();

	}


Arithmetic 
int x = 10
int y = 3

x = x + y
Another Way to Write: x += y 
x = 13

int - 10 / 3 = 3 (Does Not Store any Remainder) 
double - 10 / 3 = 3.33333333333 
remainder - 10 % 3 = 1 (Stores Remainder Only)

To Increment Variable by 1: 
  x++;
  Same as: x = x + 1;

Decrement Variable by 1: 
x--;
Same as: x = x-1;

Order of Operatios: 
PEMDAS 




Example: Shopping Cart Game 
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	

		Scanner scanner = new Scanner (System.in);
		
		String item;
		double price;
		int quantity; 
		char currency = '$';
		double total;
		
		System.out.print("What Item would you like to buy? ");
		item = scanner.nextLine();
		
		System.out.print("What is the price for each? ");
		price = scanner.nextDouble();
		
		System.out.print("How many would you like to buy? ");
		quantity = scanner.nextInt();
		
		total = price * quantity;
		
		System.out.println("Receipt: ");
		System.out.println("1 " + item + " $" + price + "  * " + quantity);
		System.out.println("Total: " + currency +  total);
		
		scanner.close();
	}
	


If Statement Example: 

int age = 12;

if (age >= 18){
System.out.println("You are an Adult");
} 
else if (age < 18) { 
System.out.println("You are a Child");
} else if (age == 1) { 
	== used for Exact Value 
} else (age < 0) { 
The Else statement is there to execute if Nothing else above is True 
You can add as many Else If Statements as You want 
	} 

String Example: if (name.isEmpty()) { 
	System.out.println("There is no name entered");

	



