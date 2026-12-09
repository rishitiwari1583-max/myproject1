//*___________question-1_________________//*

 // class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10,i;
// 		for(i=1;i<=n;i++)
// 		{
// 			System.out.println(i);
// 		}
// 	}
// }

//*_____________question-2______________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10,i;
// 		for(i=10;i>=1;i--)
// 		{
// 			System.out.println(i);
// 		}
// 	}
// }

//*_____________question-3____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=20,i;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(i%2==0){
// 				System.out.println(i);
// 			}
// 		}			
// 	}
// }

//_____________question-4_____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=20,i;
// 		for(i=1;i<=n;i++)
//  		{
//  			if(i%2==1)
//  			{
//  				System.out.println(i);
//  			}
// 		}
// 	}
// }

//____________question-5___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=50,i;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(i%5==0)
// 			{
// 				System.out.println(i);
// 			}
// 		}
// 	}
// }

//____________question-6___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10,i,sum=0;
// 		for(i=1;i<=n;i++)
// 		{
// 			sum=sum+i;
// 		}
// 		System.out.println(sum);
// 	}
// }

//*__________question-7____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10,i,sum=0;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(i%2==0)
// 			{
// 				sum=sum+i;
// 			}
// 		}
// 		System.out.println(sum);
// 	}
// }

//*___________question-8-__________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10,i,sum=0;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(i%2==1)
// 			{
// 				sum=sum+i;
// 			}
// 		}
// 		System.out.println(sum);
// 	}
// }

//*__________question-9____________//*

//   class Test{
//     public static void main(String[] args) 
//     {      
//         int n = 7;

//         for (int i = 1; i <= 10; i++)
//          {
//             System.out.println(n + " x " + i + " = " + (n * i));
//         }
//     }
// }

//*___________question-10___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=5,i,f=1;
// 		for(i=1;i<=n;i++)
// 		{
// 			f=f*i;
// 		}
//         System.out.println(f);
// 	}
// }

//*_________question-11____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=45892,r,count=0;
// 		while(n!=0)
// 		{
// 			count++;
// 			r=n%10;
// 			n=n/10;
// 		}
// 		System.out.println(count);
// 	}
// }

//*_________question-12__________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=45892,r,sum=0;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			sum=sum+r;
// 			n=n/10;
// 		}
// 		System.out.println(sum);
// 	}
// }

// //__________question-13__________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=1234,r,product=1;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			product=product*r;
// 			n=n/10;
// 		}
// 		System.out.println(product);
// 	}
// }

//*__________question-14__________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=12345,r,c=0;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			c=c*10+r;
// 			n=n/10;
// 		}
// 		System.out.println(c);
// 	}
// }

//*_________question-15___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=12321,c=0,r,x;
// 		x=n;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			c=c*10+r;
// 			n=n/10;
// 		}
// 		System.out.println(c);
// 		if(c==x)
// 		{
// 			System.out.println("palindrome");
// 		}
// 		else{
// 			System.out.println("not palindrome");
// 		}

// 	}
// }

//___________question-16____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=5321,r,largest=0;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			n=n/10;
// 			if(r>largest)
// 			{
// 				largest=r;
// 			}
// 		}
// 		System.out.println(largest);

// 	}
// }

//___________question-17___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=23417,r,smallest=9;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			n=n/10;
// 			if(r<smallest)
// 			{
// 				smallest=r;
// 			}
// 		}
// 		System.out.println(smallest);
// 	}
// }

//*__________question-18_________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=12345678,even=0,odd=0,r;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			n=n/10;
// 			if(r%2==0)
// 			{
// 				even++;
// 			}
// 			else{
// 				odd++;
// 			}
// 		}
// 		System.out.println(even);
// 		System.out.println(odd);
// 	}
// }

//_________question-19___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=10203040,r,count=0;
// 		while(n!=0)
// 		{
// 			r=n%10;
// 			n=n/10;
// 			if(r==0)
// 			{
// 				count++;
// 			}
// 		}
// 		System.out.println(count);
// 	}
// }

//________question-20____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=12345;
// 		int last=n%10;
// 		int first=n;

// 		while(first>=10)
// 		{
// 			first=first/10;
// 		}

// 		System.out.println("first digit="+first);
// 		System.out.println("last digit="+last);
// 	}
// }

//*_________question-21______________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=24,i;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(n%i==0)
// 			{
// 			System.out.println(i);
// 		}
		
// 		}
// 	}
// }

//___________question-22___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=24,i,count=0;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(n%i==0)
// 			{
// 				count++;
// 			}
// 		}
// 		System.out.println(count);
// 	}
// }

//*__________question-23___________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=12,i,sum=0;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(n%i==0)
// 			{
// 				sum=sum+i;
// 			}
// 		}
// 		System.out.println(sum);
// 	}
// }

//_________question-24____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=17,count=0,i;
// 		for(i=1;i<=n;i++)
// 		{
// 			if(n%i==0)
// 			{
// 				count++;
// 			}
// 		}
// 		if(count==2)
// 		{
// 			System.out.println("prime number");
// 		}
// 		else{
// 			System.out.println("not prime");
// 		}
// 	}
// }
		
//*_____________question-25____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=30,i,j;
// 		for(i=1;i<n;i++)
// 		{
// 			for(j=2;j<i;j++)
// 			{
// 				if(i%j==0)
// 				{
// 					break;
// 				}
// 			}
// 			if(i==j)
// 			{
// 				System.out.println(j);
// 			}
// 		}
// 	}
// }

//___________question-26______________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=30,i,j,count=0;
// 		for(i=1;i<n;i++)
// 		{
// 			for(j=2;j<i;j++)
// 			{
// 				if(i%j==0)
// 				{
// 					break;
// 				}
// 			}
// 			if(i==j)
// 			{
// 				count++;
// 			}
// 		}
// 		System.out.println(count);
// 	}
// }

//*___________question-27____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=28,i,sum=0;
// 		for(i=1;i<=n/2;i++)
// 		{
// 			if(n%i==0)
// 			{
// 				sum=sum+i;
// 			}
// 		}
// 		if(n==sum)
// 		{
// 			System.out.println("perfect number");
// 		}
// 		else{
// 			System.out.println("not perfect number");
// 		}
// 	}
// }

//*___________question-28_____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n=153,x,y,sum=0,rishi;
// 		rishi=n;
// 		while(n!=0)
// 		{
//           x=n%10;
//           y=x*x*x;
//           sum=sum+y;
//           n=n/10;
//           System.out.println(sum);
// 		}
// 		if(rishi==sum)
// 		{
// 			System.out.println("perfect number");
// 		}
// 		else{
// 			System.out.println("not perfect number");
// 		}
// 	}
// }

//*____________question-29____________//*

// class Test {
//     public static void main(String[] args) {
//         int n, i, temp, rem, sum;

//         for (i = 1; i <= 500; i++) {
//             n = i;
//             temp = n;
//             sum = 0;

//             while (temp > 0) {
//                 rem = temp % 10;
//                 sum = sum + rem * rem * rem;
//                 temp = temp / 10;
//             }

//             if (sum == n) {
//                 System.out.println(n);
//             }
//         }
//     }
// }

//___________question-30_____________//*

// class Test {
//     public static void main(String[] args) {
//         int a=0,b=1,c,i;

//         for (i=1;i<=10;i++) {
//             System.out.print(a + " ");

//             c=a+b;
//             a=b;
//             b=c;
//         }
//     }
// }

//___________-question-31____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n1=36,n2=48,rem;
// 		while(n1%n2!=0)
// 		{
// 			rem=n1%n2;
// 			n1=n2;
// 			n2=rem;
// 		}
// 		System.out.println(n2);
// 	}
// }

//*__________question-32____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int num1=12,num2=18,num3=15,i;
// 		for(i=2; ;i++)
// 		{
// 			if(i%num1==0 && i%num2==0)
// 			{
// 				System.out.println(i);
// 				break;
// 			}
	// }

// 	}
// }

//___________question-33____________//*

// class Test{
// 	public static void main(String[]args)
// 	{
// 		int n1=8,n2=15
// 	

//___________________________________//


// class Test {
//     public static void main(String[] args) {
//         Child c = new Child(10);
//     }
// }
// class Parent {
//     Parent() {
//         System.out.println("Zero Argument Parent");
//     }

//     Parent(int a) {
//         System.out.println("Parameterized Parent");
//     }
// }

// class Child extends Parent {

//     Child() {
//         super(10);
//         System.out.println("Zero Argument Child");
//     }

//     Child(int a) {
//         super(a);
//         System.out.println("Parameterized Child");
//     }
// }









class Test
{
    public static void main(String[]args)
    {
      child c = new child();
       System.out.println(c.money);
       c.property();
    }
}
class Parent
{
    int money = 1000;
    void property()
    {
        System.out.println("Parent property");
    }
}
class child extends Parent
{

}