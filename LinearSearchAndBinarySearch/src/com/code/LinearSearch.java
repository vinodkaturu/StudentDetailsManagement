package com.code;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num[] = {5,7,9,11,15,17}; 
int target = 9;
int result = linearSearch(num ,target);

  if(result !=-1)
  {
	System.out.println("element fount at index : " + result);  
  }
  else
	  System.out.println("element not fount");

	}
	
	public static int linearSearch(int[] num , int target)
	{
		
		for(int i=0;i<num.length; i++)
		{
			
			if(num[i] == target)
			
				return i;
			
				
		}
		
		return-1;
	}
}
