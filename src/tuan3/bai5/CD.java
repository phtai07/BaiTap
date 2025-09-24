package tuan3.bai5;
/**
* @description: CD.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:39:41 
*/
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class CD {
	private int code;
	private String title;
	private int numSongs;
	private double price;
	
	public CD(int code, String title, int numSongs, double price) {
		setCode(code);
		setNumSongs(numSongs);
		setPrice(price);
		setTitle(title);
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		if(title == null || title.isEmpty()) {
			title = "Unidentified";
		}
		this.title = title;
	}

	public int getNumSongs() {
		return numSongs;
	}

	public void setNumSongs(int numSongs) {
		if(numSongs <= 0) {
			throw new IllegalArgumentException("Number of Songs > 0");
		}
		this.numSongs = numSongs;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		if(price <= 0.0) {
			throw new IllegalArgumentException("Price > 0");
		}
		this.price = price;
	}
	
	@Override
	public String toString() {
		Locale region = new Locale("vi","VN");
		NumberFormat nf = NumberFormat.getCurrencyInstance(region);
		return String.format("%s | %s | %s | %s", 
				code, 
				title, 
				numSongs, 
				nf.format(price)
		);
	}

	@Override
	public int hashCode() {
		return Objects.hash(code);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CD other = (CD) obj;
		return code == other.code;
	}

}

