package tuan3.bai5;
/**
* @description: Test.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:40:49 
*/
import java.util.Arrays;

public class Test {
	public static void main(String[] args) {
		CD cd1 = new CD(120, "Title 1", 10, 130e3);
		CD cd2 = new CD(123, "Title 5", 10, 12e3);
		CD cd3 = new CD(110, "Title 8", 10, 120e3);
		CD cd4 = new CD(123, "Title 5", 10, 150e3);
		CD cd5 = new CD(111, "Title 7", 10, 140e3);
		
		CDManager manager = new CDManager();
		System.out.println(manager.add(cd1));
		System.out.println(manager.add(cd2));
		System.out.println(manager.add(cd3));
		System.out.println(manager.add(cd4));
		System.out.println(manager.add(cd5));

		System.out.println("------------\n" + manager.getSize());
		Arrays.asList(manager.sortByPriceInAscending()).forEach(cd -> System.out.println(cd));
		System.out.println("------------\n");
		Arrays.asList(manager.sortByTitleInAscending()).forEach(cd -> System.out.println(cd));
	}
}

