package com.app.jdk8_lambda3;

public class Operations 
{
	public static void main(String[] args) 
	{
		Calculator add=(a,b)->
		{
			System.out.println("add()...");
			return a+b;
		};
		float sum =add.calculator(1.2f, 2.5f);
		System.out.println("sum:  "+sum);
		
		Calculator sub=(a,b)->
		{
			System.out.println("sub()...");
			return (a-b);
		};
		float subs = sub.calculator(22.22f,33.33f);
		System.out.println("sub:  "+subs);
		
		Calculator mul=(a,b)->
		{
			System.out.println("mul()...");
			return (a*b);
		};
		float mult = mul.calculator(20.5f, 10.5f);
		System.out.println("mul:  "+mult);
		
		Calculator div=(a,b)->
		{
			System.out.println("div()...");
			return(a/b);
		};
		float divs = div.calculator(30.5f, 60.5f);
		System.out.println("div:  "+divs);
		
			
			
		
		
		
		
		
		
		
		
	}
}
