public class car2{
public static void main( String[]args){

 String s= "Amol";
String sub = s.substring(1,3);
String city="pune";  
String subcity=city.substring(1,3);
String pwd=sub.concat(subcity);

System.out.println(subcity);
System.out.println(sub);
System.out.println(pwd);

}
}