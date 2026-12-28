package com.practice;

public class Pattern {
	public static void main(String[] args) {
		int n=4;
		
		
		
		for (int i = 1; i <=n; i++) {
			char ch ='A';
			for (int j = 1; j <= n-i; j++) {
				System.out.print("   ");
			}
			
			for (int j = 1; j <=(i*2)-1; j++) {
				System.out.print(ch+"  ");
				ch++;
			}
			
			
			System.out.println();
		}
		
		for (int i = n-1;i>=1; i--) {
			char ch ='A';
			for (int j = 1; j <= n-i; j++) {
				System.out.print("   ");
			}
			
			for (int j = 1; j <=(i*2)-1; j++) {
				System.out.print(ch+"  ");
				ch++;
			}
			
			
			System.out.println();
		}
	}
}
