package chapter4;

public class ArgsTest01 {

	public static void main(String[] args) {
		int nums[] = new int[5];
		
		nums[0]=10;
		nums[1]=20;
		nums[2]=30;
		nums[3]=40;
		nums[4]=50;
		
		int len = nums.length;
		System.out.println("nums 배열의 길이: " + len);
		System.out.println();
		
		for(int i=0; i<len; i++) {
			System.out.println("nums[" + i + "]의 값: " + nums[i]);
		}

	}

}
