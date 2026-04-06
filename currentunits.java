import java.util.*;
 class Main
{
	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
	  System.out.println("Enter the  units : ");
	  float units = sc.nextInt();
	  if(units<=100){
		System.out.println("0");
	  }
		else if(units>100 && units<=200){
			System.out.println("your bill is : " + 0.8 * units);
		}
		else if (units >200 && units <= 300){
			System.out.println("your bill is : "+1.5 * units);
		}
		else{
		System.out.println("your bill is : "+3 * units);
		}

	  }
    
	}