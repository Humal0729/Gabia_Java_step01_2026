package chapter05;

public class Example03 {
	
	public static int findMax(int arr[]) {
		int max = 0;
		
		for(int i=0; i<arr.length; i++) {
			if(max<arr[i]) max=arr[i];
		}
		
		return max;
	}

	public static void main(String[] args) {
		int number[] = {1,5,4,2,8,4,7,10};
		int maxN = findMax(number);
		
		System.out.println("최대값: " + maxN);

	}

}
