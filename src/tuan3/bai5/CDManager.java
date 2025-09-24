package tuan3.bai5;
/**
* @description: CDManager.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:40:23 
*/
import java.util.Arrays;

public class CDManager {
	private CD[] list;
	private int size = 0;
	
	public CDManager() {
		this(10);
	}
	
	
	public CDManager(int capacity) {
		if(capacity <= 0) {
			throw new IllegalArgumentException("Capacity of Array > 0");
		}
		this.list = new CD[capacity];
	}
	
	public CD add(CD cd) {
		if(Arrays.asList(list).contains(cd)) {
			return null;
		}
	
		if(list.length == size) {
			Arrays.copyOf(list, (int) (size * 1.2));
		}
		list[size++] = cd;
		return cd;
	}


	public CD[] getList() {
		return Arrays.copyOf(list, size);
	}


	public int getSize() {
		return size;
	}
	
	public double calculatePriceTotal(){
		
		return Arrays.asList(Arrays.copyOf(list, size))
				.stream()
				.mapToDouble(CD::getPrice)
				.sum();
	}
	
	public CD[] sortByTitleInAscending() {
		CD[] sorted = Arrays.copyOf(list, size);
		Arrays.sort(
				sorted,
				(x,y) -> x.getTitle().compareTo(y.getTitle())
		);
		return sorted;
	}
	
	public CD[] sortByPriceInAscending() {
		CD[] sorted = Arrays.copyOf(list, size);
		Arrays.sort(
				sorted,
				(x,y) -> Double.compare(y.getPrice(), x.getPrice())
		);
		return sorted;
	}
}

