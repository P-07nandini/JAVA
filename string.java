public class string{
    public static void main(String[]args){
        String a="hello";
        String n="HELLO";
        // string length
        System.out.println(a.length());
        // upper case
        System.out.println(a.toUpperCase());
    // lowercase
        System.out.println(n.toLowerCase());
        // char at index
        System.out.println(n.charAt(0));
        // compare two strings
        System.out.println(a.equals(n));
        // concatenate two strings
        String c="Oyeeeee";
        String d="babuuuu";
        System.out.println(c+ " "+d);
        // concat() method
        System.out.println(c.concat(d));
        // removing white spaces
        String e="   hiiii  ";
        System.out.println(e.trim());
        // replace() method 
        String g="java is a programming language";
        System.out.println(g.replace("a","A"));
        // substring() method
        String H="Apples";
        System.out.println(H.substring(2,5));
        // special characters
        String S="Apple \"are good\" for heal\'th";
        System.out.println(S);


    }
}
