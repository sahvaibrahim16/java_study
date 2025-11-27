package java_study;

public class billing {

	public static void main(String[] args) {
		
		String name ="soap";
		int quantity=4;
		float unit_price= 18.643634f;
		
		double total_cost=(double) quantity*unit_price;
		
		System.out.println("name:"+name);
		System.out.println("quantity:"+quantity);
		System.out.println("unit price:"+unit_price);
		System.out.println("total cost:"+total_cost);
		

	}

}
