package pakage2;

public class Demo2 {

	public static void main(String[] args) {
		StringBuffer str = new StringBuffer("Java");
		//append()
		
		str.append("Programing");
		System.out.println(str);
		//insert()
		
		str.insert(4,"Core");
		
		System.out.println(str);
		
		//replace
		
		str.replace(0, 4, "Advanced");
		System.out.println(str);
		
		//delete()
		str.delete(8, 11);
		System.out.println(str);
		
		//lenth()
		System.out.println(str.length());
		
		//capacity()
		
		System.out.println(str.capacity());
		
		//toString()
		str.toString();
		System.out.println(str);
		
		System.out.println("Hello world");

	}


	}


