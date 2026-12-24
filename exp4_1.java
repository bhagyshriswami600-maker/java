class exp4_1{
public static void main(String args[]){
String s="Experiment 4";
String s1="Java";
String s2="java";
String s3="java";

System.out.println(s.charAt(9));
System.out.println(s.toUpperCase());
System.out.println(s.toLowerCase());
System.out.println(s.concat(" Concat"));
System.out.println(s.replace('e','F'));
System.out.println(s.contains(" Concat"));
System.out.println(s1==s2);
System.out.println(s2==s3);
System.out.println(s1.equals(s2));
System.out.println(s2.equals(s3));
}
}