// //_______________string index hatana_________________________//

// class Rishist{
// 	public static void main(String[]args)
// 	{
//  		String s="hello hi how are you?";
// 		String s1=s.substring (15);

//  		System.out.println(s1); 	
//   }
//  }

//**____string print karna___________________________________________**

// class Rishist{
// 	public static void main(String[]args)
// 	{
// 		String s="hello hi";
// 		System.out.println(s);
// 	}
// }

// //_________string reverse -1_____________________________**

// class Rishist{
// 	public static void main(String[]args)
// 	{
// 		String s ="hello hi how are you?";
// 		char ch[] = s.toCharArray();
// 		int si=0;
// 		int li = ch.length-1;
// 		while(si<li) 
// 		{
// 			char c = ch[si];
// 			ch[si] = ch[li];
// 			ch[li] = c;
// 			si++;
// 			li--;
// 		}
// 		s=new String(ch);
// 		System.out.println(s);
// 	}
// }

// // //______________replace string____________//

// // class Rishist{
// // 	public static void main(String[]args)
// // 	{
// // 		String s="hallo hi how are you";
// // 		System.out.println(s);\
// // 		s=s.replace("hallo","Hello");
// // 		System.out.println(s);
// // 	}
// // }

// //_______one char find karna____________________________________///**

class Rishist {
    public static void main(String[] args) 
    {
        String s = "i  you rishi";

        char ch = s.charAt(5);
        System.out.println(ch);
    }
}

//_________string mai char count karna ___________________________//

// // class Rishist{
// // 	public static void main(String[]args)
// // 	{
// // 		String s="hello hi";

// // 		System.out.println(s.length());
// // 	}
// // }


// // //____________string reverse karna-2______________//

// // class Rishist{
// // 	public static void main(String[]args)
// // 	{
// // 		String s="hello hi how are you";
// // 		String s1="";

// // 		for(int i=0;i<s.length();i++)
// // 		{
// // 			s1 = s.charAt(i)+""+s1;
// // 		}

// // 		System.out.println(s1);
// // 	}
// // }


// // //___________string reverse karna-3_________________//

// // class Rishist{
// // 	public static void main(String[]args)
// // 	{
// // 		String s ="hello hi how are you";
// // 		String s1 ="";
// // 		for(int i=0;i<s.length();i++)
// // 		{
// // 			s1=s.substring(i,i+1)+""+s1;
// // 		}
// // 		System.out.println(s1);
// // 	}
// // }

// //________________string ko char by char reverse karna________________//


// //         class Rishist {
// //   public static {
// void main(String[] args) {

// //          String s ="i love you rishi";

// //         System.out.println(s);
// //         s = revWord(s);

// //         System.out.println(s);
// //     }
// //     public static String revWord(String str) {
// //         String s[]=str.split(" ");

// //         int si=0,li=s.length - 1;

// //         while(si<li) // //             String t=s[si];
// //             s[si]=s[li];
// //             s[li]=t;

// //             si++;
// //             li--;
// //         }
// //         String s1="";
// //         for (int i=0;i<s.length;i++) {
// //             s1=s1+s[i]+(i<s.length-1?" ":"");
// //         }
// //             return s1;
// //     }
// // }

// //_____________string mai vowel count karna _____________//**

 //     class Rishist {
 //    public static void main(String[] args) 
 //    {
 //        int v=0,c=0,s=0;
 //        String str="hello hi how are you";
 //        String si=str.toLowerCase();

 //        for(int i=0;i<si.length();i++)
 //        {
 //            if(si.charAt(i)=='a'||si.charAt(i)=='e'||si.charAt(i)=='i'||si.charAt(i)=='o'||si.charAt(i)=='u')
 //                v++;

 //            else if(si.charAt(i)>=97 && si.charAt(i)<=122)
 //                c++;

 //            else
 //                s++;
 //        }



 //        System.out.println("vowel:"+v);

 //        System.out.println("constant:"+c);

 //        System.out.println("symbol:"+s);
 //    }
 // }

// //*_______________string mai only vowel count karna_____________//

// class Rishist{
//     public static void main(String[]args)
//     {
//         int v=0;
//         String str="hello hi";
//         String si=str.toLowerCase();
//         for(int i=0;i<si.length();i++)
//         {
//             if(si.charAt(i)=='a'||si.charAt(i)=='e'||si.charAt(i)=='i'||si.charAt(i)=='o'||si.charAt(i)=='u')
//             {
//                 v++;
//             }
//         }
//         System.out.println("vowel:"+v);
//     }
// }