package com.codegnan.Patterns;

public class Pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int p=0;
for(int i=1;i<6;i++) {
for(int s=1;s<=p;s++) {
	System.out.print(" ");
}//System.out.println();
for(int j=5;j>=i;j--) {
	System.out.print("* ");
}p+=2;
System.out.println();
	}
}
}