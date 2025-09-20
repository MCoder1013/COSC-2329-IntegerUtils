package utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class IntegerUtilsTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		test_isEven();
//		System.out.println();
//		test_isOdd();
//		System.out.println();
//		test_isPrime();
//		System.out.println();
//		test_greatestFactor();
//		System.out.println();
//		test_greatestConstrained();
//		System.out.println();
//		test_getMaximum();
//		System.out.println();
//		test_getMinimum();
//		System.out.println();
//		test_isSorted();
//		System.out.println();
//		test_smallestIndex();
//		System.out.println();
//		test_commonDec();
		System.out.println();
		test_reverse();
//		System.out.println();
//		test_sumthing();
//		System.out.println();
//		test_getH();
	}
	
	private static void test_isEven()
	{
		int input = -3;
		boolean expectedRV = false;
		System.out.println("IU.isEven(" + input +") = " +
							IntegerUtils_DeVaney.isEven(input) + ": " +
							"should equal " + expectedRV);
		input = 2;
		expectedRV = true;
		System.out.println("IU.isEven(" + input +") = " +
				IntegerUtils_DeVaney.isEven(input) + ": " +
							"should equal " + expectedRV);
		input = 5;
		expectedRV = false;
		System.out.println("IU.isEven(" + input +") = "
							+ IntegerUtils_DeVaney.isEven(input) + ": " +
							"should equal " + expectedRV);
	}

	private static void test_isOdd()
	{
		int input = "car".length();
		boolean expectedRV = true;
		System.out.println("IU.isOdd(" + input +") = " +
							IntegerUtils_DeVaney.isOdd(input) + ": " +
							"should equal " + expectedRV);
		input = 2;
		expectedRV = false;
		System.out.println("IU.isOdd(" + input +") = " +
				IntegerUtils_DeVaney.isOdd(input) + ": " +
							"should equal " + expectedRV);
		input = 5;
		expectedRV = true;
		System.out.println("IU.isOdd(" + input +") = "
							+ IntegerUtils_DeVaney.isOdd(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_isPrime()
	{
		int input = 51;
		boolean expectedRV = false;
		System.out.println("IU.isPrime(" + input +") = " +
							IntegerUtils_DeVaney.isPrime(input) + ": " +
							"should equal " + expectedRV);
		input = "pickle".length();
		expectedRV = true;
		System.out.println("IU.isPrime(" + input +") = " +
				IntegerUtils_DeVaney.isPrime(input) + ": " +
							"should equal " + expectedRV);
		input = 5;
		expectedRV = true;
		System.out.println("IU.isPrime(" + input +") = "
							+ IntegerUtils_DeVaney.isPrime(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_greatestFactor()
	{
		int input = -5;
		int input2 = 7;
		int expectedRV = 7;
		System.out.println("IU.greatestCommonFactor(int m, int n)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.greatestCommonFactor(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 1059;
		input2 = 0;
		expectedRV = 1059;
		System.out.println("IU.greatestCommonFactor(int m, int n)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.greatestCommonFactor(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 51;
		input2 = 17;
		expectedRV = 100;
		System.out.println("IU.greatestCommonFactor(int m, int n)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.greatestCommonFactor(input, input2) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_greatestConstrained()
	{
		int input = -100;
		int input2 = 50;
		int expectedRV = 7;
		System.out.println("IU.greatestgetGreatestConstrainedMultiple(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getGreatestConstrainedMultiple(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 1000;
		input2 = 100;
		expectedRV = 100;
		System.out.println("IU.getGreatestConstrainedMultiple(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getGreatestConstrainedMultiple(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 3 ;
		input2 = 19;
		expectedRV = 18;
		System.out.println("IU.getGreatestConstrainedMultiple(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getGreatestConstrainedMultiple(input, input2) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_getMaximum()
	{
		Set<Integer> input = Set.of(0, 5, 7, 10, 4);
		int expectedRV = 10;
		System.out.println("IU.getMaximum(" + input +") = " +
							IntegerUtils_DeVaney.getMaximum(input) + ": " +
							"should equal " + expectedRV);
		input = Set.of(-48, -17, -22,-18, -1) ;
		expectedRV = -1;
		System.out.println("IU.getMaximum(" + input +") = " +
							IntegerUtils_DeVaney.getMaximum(input) + ": " +
							"should equal " + expectedRV);
		input = Set.of(0);
		expectedRV = 0;
		System.out.println("IU.getMaximum(" + input +") = " +
							IntegerUtils_DeVaney.getMaximum(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_getMinimum()
	{
		int[] input = {1,17,-22,14,48,19};
		int expectedRV = 1;
		System.out.println("IU.getMinimum(" + input +") = " +
							IntegerUtils_DeVaney.getMinimum(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_isSorted()
	{
		int[] input = {0,1,2,3,4};
		boolean expectedRV = true;
		System.out.println("IU.isSorted" + input +") = " +
							IntegerUtils_DeVaney.isSorted(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_smallestIndex()
	{
		int[] intArray = {0,1,6,3,4};
		int target = 6;
		int expectedRV = 2;
		System.out.println("IU.getSmallestIndexOfMatch" + intArray + " " + target +") = " +
							IntegerUtils_DeVaney.getSmallestIndexOfMatch(intArray, target) + ": " +
							"should equal " + expectedRV);
	}
	
	
	private static void test_commonDec()
	{
		int input = 1000241;
		int input2 = 1000241;
		Set<Integer> expectedRV = Set.of(2);
		System.out.println("IU.commonDec(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getCommonDecimalDigits(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 1582;
		input2 = 582;
		expectedRV = Set.of(5,8,2);
		System.out.println("IU.commonDec(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getCommonDecimalDigits(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 10023;
		input2 = 544;
		expectedRV = Set.of();
		System.out.println("IU.commonDec(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getCommonDecimalDigits(input, input2) + ": " +
							"should equal " + expectedRV);
	}
	
	
	private static void test_reverse()
	{
		int input = 51;
		int expectedRV = 15;
		System.out.println("IU.reverse(" + input +") = " +
							IntegerUtils_DeVaney.reverse(input) + ": " +
							"should equal " + expectedRV);
		input = 7501;
		expectedRV = 1057;
		System.out.println("IU.reverse(" + input +") = " +
				IntegerUtils_DeVaney.reverse(input) + ": " +
							"should equal " + expectedRV);
		input = -5;
		expectedRV = 5;
		System.out.println("IU.reverse(" + input +") = "
							+ IntegerUtils_DeVaney.reverse(input) + ": " +
							"should equal " + expectedRV);
	}
	private static void test_sumthing()
	{
		long input = -51;
		int expectedRV = 6;
		System.out.println("IU.sumthing(" + input +") = " +
							IntegerUtils_DeVaney.sumthing(input) + ": " +
							"should equal " + expectedRV);
		input = 1547800124;
		expectedRV = 2;
		System.out.println("IU.sumthing(" + input +") = " +
							IntegerUtils_DeVaney.sumthing(input) + ": " +
							"should equal " + expectedRV);
		input = 5124;
		expectedRV = 3;
		System.out.println("IU.sumthing(" + input +") = " +
							IntegerUtils_DeVaney.sumthing(input) + ": " +
							"should equal " + expectedRV);
	}
	
	private static void test_getH()
	{
		int input = 15;
		int input2 = 0;
		int expectedRV = 9;
		System.out.println("IU.getIntegerH(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getIntegerH(input, input2) + ": " +
							"should equal " + expectedRV);
		input = 1500;
		input2 = 300;
		expectedRV = -1;
		System.out.println("IU.getIntegerH(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getIntegerH(input, input2) + ": " +
							"should equal " + expectedRV);
		input = -7;
		input2 = -3;
		expectedRV = 9;
		System.out.println("IU.getIntegerH(int k, int maximum)(" + input + "," + input2 +") = " +
							IntegerUtils_DeVaney.getIntegerH(input, input2) + ": " +
							"should equal " + expectedRV);
	}


}
