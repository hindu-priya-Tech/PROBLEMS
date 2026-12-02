package Sorting;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {

		int[] arr= {4,5,1,2,3};
		selectionSort(arr);
		System.out.println(Arrays.toString(arr));
	}
	
	static void selectionSort(int[] arr)
	{
		for(int i=0;i < arr.length;i++)
		{
			//find the max element in the remaining array and swap with correct index
			int last=arr.length - i -1;
			int maxindex=getMaxIndex(arr,0,last);
			swap(arr,maxindex,last);
		}
	}
	
	static void swap(int[] arr, int maxindex, int last)
	{
		int temp=arr[maxindex];
		arr[maxindex]=arr[last];
		arr[last]=temp;
	}

    static int getMaxIndex(int[] arr, int start, int end) {
		
		int max=start;
		
		for(int i=start;i<=end;i++)
		{
			if(arr[max] < arr[i])
			{
				max=i;
			}
		}
		
		return max;
	}

}
