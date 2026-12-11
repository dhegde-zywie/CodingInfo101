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

