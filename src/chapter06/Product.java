package chapter06;

public class Product {
	String name;
	int price;
	double discountRate;
	
	public Product() {
		
	}
	
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	public Product(String name, int price, double discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	public int DisPrice() {
		return (int)(price - (price * discountRate));
	}
	
	public void showInfo() {
		System.out.printf("상품명: " + name + " | 원가: " + price + " | 할인율: %.2f", discountRate);
		System.out.println(" | 할인가: " + DisPrice());
	}
	

}
