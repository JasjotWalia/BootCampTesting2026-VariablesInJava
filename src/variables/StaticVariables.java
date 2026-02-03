package variables;

public class StaticVariables {
	
	private static int radius;
	private static final double pi=3.14;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		radius=3;
		System.out.print("Circumference of circle is: "+(2*pi*radius));
	}

}
