public class StringDt{
    public static void main(String args[]){
/*
        String namea =new String("abc");
        String nameb =new String("abc");
        System.out.println(namea==nameb); // check for euality of reference
        String a = "3";
        String b = "3";
        System.out.println(a==b); //String literals in Java are stored in a special memory area called the String Pool, it means both pont to same memory location
        //? now a common doubt on changing a, b will also be change becaues both are pointing to same location
        // but answer is no, first of all strings are immutable and if we modify any one it will point to another memory location
        b="gaurav";
        System.out.println(b); // original string doesn't        
        // Compilation error: Strings don't allow changing characters like arrays
        // s.charAt(0) = 'H'; 
        
*/ 
        // String name="Abraham Lincon";
        // System.out.println(name);
        // all method in string
        // System.out.println(name.length());
        // System.out.println(name.toUpperCase());
        // System.out.println(name.toLowerCase());
        // System.out.println(name.charAt(0));
        // System.out.println(name.indexOf('a'));
        // System.out.println(name.indexOf('a',5)); // start seeing by 5

        // System.out.println(name.lastIndexOf('a'));
        // System.out.println(name.substring(2));
        // System.out.println(name.substring(2,4));
        // System.out.println(name.subSequence(2,4));
        // System.out.println(name.replace('a','b'));
        // System.out.println(name.equals("gaurav"));
        // System.out.println(name.equalsIgnoreCase("abraham lincon"));
        // System.out.println("   gaurav   ".trim());
        System.out.println("gaurav".contains("au"));
        // startsWith
        // endsWith
        // isEmpty : check if string is empty;
        // isBlank: it neglects whitespace;
        String str1="car";
        String str2="cap";
        int i=str1.compareTo(str2); // check for ascii return the diff of first unmatched character for this r-p
        // if one string get end and matched till that with other string then it returns -1;
        System.out.println(i);
        System.out.println("gaurav".compareToIgnoreCase("GAURAV"));
        
        int a =10;
        String p=String.valueOf(a);
        System.out.println(p);
    }
}