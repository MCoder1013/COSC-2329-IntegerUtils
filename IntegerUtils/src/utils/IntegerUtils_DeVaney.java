package utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public interface IntegerUtils_DeVaney {
	// isEven funciton checks whether int is even by seeing if its divisible by 2
	// Straightforward: isEven(4) = true 
	// extreme: isEven(-3) = false 
	// Bizotic: isEven(0) = true 
	public static boolean isEven(int k) { 
		return k % 2 == 0;
		 }
	// // isOdd function checks whether int is odd by seeing if its divisible by 2
		// Straightforward: isOdd(3) = true 
		// extreme: isOdd(.5) = nuclear broccoli
		// Bizotic: isOdd("word) = nuclear brocoli
	public static boolean isOdd(int k) { 
		return k % 2 != 0;
	}
	// isPrime first checks if the integer is in the range of a prime number
	// if it passes first test it then will move on to a for loop checking if it is divisble by any numbers 
	// in between two and itself. If it is then it will return false otherwise it is true
		// Straightforward: isPrime(3) = True  
		// extreme: isPrime(1) = false
		// Bizotic: isPrime("pickle.length()") = false
	public static boolean isPrime(int k)
	{
		if(k <= 1)
		{
			return false;
		} else {
			for(int i = 2; i < k; i++) 
			{
				if(k % i == 0) 
				{
					return false;
				}
			}
			return true;
		}
	}
	// greatestCommonFactor creates base GCF of 1. checks to see which int is larger m or n then whichever is smallest 
	//  it goes over a for loop that subtracts 1 from that value until it either reaches 1  or finds something that is a multiple of both
			// Straightforward: greatestCommonFactor(2, 4) = 2
			// extreme: greatestCommonFactor(-5, 7) = 1
			// Bizotic: (1051, 0) = 1051
	public static int greatestCommonFactor(int m, int n)
	{
		m = Math.abs(m); // takes absolute value of each variable to eliminate negative values since minimum GCF is 1
		n = Math.abs(n);
		if(m > n)
		{
			if(n == 0) {
				return m;
			}
			for(int i = n; i > 1; i--)
			{
				if(n % i == 0 && m % i == 0)
				{
					
					return i; 
				}
			}
		} else {
			if(m == 0) {
				return n;
			}
			for(int j = m; j > 1; j--)
			{
				if(n % j == 0 && m % j == 0)
				{
					return j;
				}
			}
			
		}
		return 1;
	}
	
		// Creates a base return of 1 as it is the lowest possible value
		// creates a for loop that starts at the maximum value and goes down and uses the % sign at every value of i until that 
		// value is divisible by k. it will then return the value of k that can do this 
				// Straightforward: getGreatestConstrainedMultiple(7, 50) = 49
				// extreme: getGreatestConstrainedMultiple(-100, 50) = 1
				// Bizotic: getGreatestConstrainedMultiple(1000, 100) = 1
	public static int getGreatestConstrainedMultiple(int k, int maximum)
	{
		k = Math.abs(k);
		maximum = Math.abs(maximum);
		
		
		
		for(int i = maximum; i > k; i--) 
		{
			if(i % k == 0) 
			{
				return i;
			}
		}
		return 1; 
		
	}
		// creates a maxVal from h_q_3 as H/3 must equal that. We then make sure the loop passes the base test like h_r_5 must be less than 10
		// we then enter a for if statment that runs if both values are greater than 0 or less than 0. 
		// then a for loop is ran that takes i = to the max value and runs until i / 3 is not h_q_3. if a number in that range is divisible by 5 it returns the value if not 
		// it returns -1. 
		
				// Straightforward: getIntegerH(3,4) = 9
				// extreme: getIntegerH(-7,-3) = -23
				// Bizotic: getIntegerH(-7, 3) = nuclear brocoli
	public static int getIntegerH(int h_q_3, int h_r_5)
	{
		int maxVal = h_q_3 * 3; 
		
		
		if(h_r_5 > 10)
		{
			return -1;
		}		
		
		if(h_q_3 >= 0 && h_r_5 >= 0)
		{
			for(int i = maxVal; i / 3 == h_q_3; i++)
			{
			
				
				if(((i - h_r_5) % 5) == 0)
				{
					return i;
				} 
			}
		}else if(h_q_3 <= 0 && h_r_5 <= 0)
		{
			for(int i = maxVal; i / 3 == h_q_3; i--)
			{
				if((i - h_r_5) % 5 == 0)
				{
					return i;
				} 
		}
		}
		return -1;
		
	}
	
	// turns the set into a list for easier iteration through each value
	// creates a max value = first index. for each index in the list if its value is greater then the max it replaces the max
	// goes through whole list and returns the max at the end
					// Straightforward: {10, 4, 5, 7, 0} = 10
					// extreme: {-48, -17, -18, -1, -22} = -1
					// Bizotic: {"pizza".length(), 17} = 17
	public static int getMaximum(Set<Integer> integerSet)
	{
		List<Integer> integerList = List.copyOf(integerSet);
		int max = integerList.get(0);
		for(int value = 0; value < integerList.size(); value++ )
		{
			
			if(integerList.get(value) > max)
			{
				max = integerList.get(value); 
			}
			
		}
		
		return max;
	}
	
		// creates a min value = first index. for each index in the list if its value is less then the min it replaces the min
		// goes through whole list and returns the min at the end
						// Straightforward: {1, 2, 3} = 1
						// extreme: { -1, 1, 0, 2, -5} = -5
						// Bizotic:{} = {}
	public static int getMinimum(int[] intArray)
	{
		int min = intArray[0];
		
		for(int i = 0; i < intArray.length; i++)
		{
			if(intArray[i] < min) 
			{
				min = intArray[i];
			}
		}
		return min;
	}
	
		// creates a current value = first index. for each index in the list if its value is less then the curr value it returns false
		// goes through whole list and returns true if no value is less than currVal
						// Straightforward: {1, 2, 3} = true
						// extreme: {-1, -5, 3} = false
						// Bizotic: {null} = nuclear broccoli
	public static boolean isSorted(int[] intArray)
	{
		int currVal = intArray[0]; 
		
		for(int i = 1; i < intArray.length; i++) 
		{
			if(intArray[i] < currVal)
			{
				return false; 
			}
			currVal = intArray[i];
		}
		return true;
	}
	
		// a for loop that iterates fo the intArray and checks if the current value = the target
		// if it equals the target it returns the index if no value is the target value it returns -1
						// Straightforward: ([1,2,3], 3) = 2
						// extreme: ([ 2, 4, 5, 8, -5, 7], 8) = -1
						// Bizotic: ([2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,,2,2,2,2,2,2,],2) = 0
	public static int getSmallestIndexOfMatch(int[] intArray, int target)
	{
		
		
		for(int i = 0; i < intArray.length; i++) 
		{
			if(intArray[i] == target)
			{
				return i;
			}
		}
		return -1; 
	}
	
	// turns both values into positives to eliminate negatives. creates empty sets for each integer. Two while loops iterate over the integers using the %
	// and takes the value recived and puts it in the Set for that integer. it then divides the integer by 10.
	// once the while loop conditon is over it uses retain all to the sets to get the common values and returns that final set
					// Straightforward: (123, 238) = {2,3}
					// extreme: (1000241, 1000241) = {1024}
					// Bizotic: (7, 7.5) = error
	public static Set<Integer> getCommonDecimalDigits(int a, int b)
	{
		// turns both integers into positives just in case as we dont need to worry about negative values
		a = Math.abs(a);
		b = Math.abs(b);
		//Creates sets for a and b values
		Set<Integer> aSet = new HashSet<Integer>();
		Set<Integer> bSet = new HashSet<Integer>();
		// uses the % to get the last value in the integer then adds it to the list. It then updates the integer value and repeats until there is nothing left
		while(a > 0) {
			int value = a % 10;
			a = a / 10; 
			aSet.add(value);

		}
		
		while(b > 0) {
			int value = b % 10;
			b = b / 10; 
			bSet.add(value);

		}
		// uses retain all to get all shared values
		aSet.retainAll(bSet);
		
		return aSet;
	}
	// creates a reversedNumber value to store the final answer. 
	//Using a while loop that goes until k < 0. it uses the modulus to take the last value from k out using k % 10
	// then divides k by 10 to remove the last value. 
	//It will then multiply reversed num by 10 to clear up the far right value and then adds the new value found from k % 10.
				// Straightforward: (29) = 92
				// extreme: ("superfastcarvroom".length()) = 71
				// Bizotic: (1234567891011121314151617) = error 
	public static int reverse(int k)
	{
		int reversedNumber = 0;
		
		if(k > 0)
		{
			return -1;
		}
		while(k > 0) 
		{
			int value = k % 10; 
			k = k / 10; 
			reversedNumber = (reversedNumber * 10) + value; 
		}
		
		
		return reversedNumber;
	}
	
	// creates a int total value to store the answer. checks to make sure value isnt negative if it is it returns -1
	// runs a while loop that goes until a break. uses the % to grab the last value and then adds it to the total
	// if the total is less then 10 it breaks and returns total. else it continues to run and stores the total in k and resets the total.
			// Straightforward: (7) = 7
			// extreme: (5124)  = 3 
			// Bizotic: (1547800124) = 5
	public static int sumthing(long k) {
		int total = 0;
		
		if(k < 0) 
		{
			return -1;
		}
		while(true) {
			if(k < 10)
			{
				total += k;
				return (int) total;
			
			}
		
			while(k > 0) 
			{
				int value = (int) (k % 10); 
				total += value; 
				k = k / 10; 
			}
			
			if(total > 10)
			{
				k = total; 
				total = 0;
			} else {
				break; 
			}
		} 
		return total;
	}
}
