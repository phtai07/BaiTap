package tuan3.bai4;
/**
* @description: AccountStatus.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:31:59 
*/
public enum AccountStatus {
	ACTIVE ("Dang hoat dong"),
	INACTIVE ("Tam khoa"),
	CLOSED ("Da dong");
	
	private String value;
	
	private AccountStatus(String value) {
		this.value = value;
	}
	
	@Override
	public String toString() {
		
		return value;
	}
}

