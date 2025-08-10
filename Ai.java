import java.io.*;
import java.lang.*;
import java.util.*;
class Samritha
{
String name="SAMRITHA";
public void chat()
{
Scanner sc=new Scanner(System.in);
System.out.println("NOW TALK WITH SAMRITHA");
while(true)
{
String user=sc.nextLine();
if(user.equals("hi"))
{
System.out.println(name+" : "+"hi");
}
else if(user.equals("hello"))
{
System.out.println(name+" : "+"Ena nu sollu da");
}
else if(user.equals("unnoda fav person yarru di"))
{
System.out.println(name+" : "+"1.navi patnaiyak\n\t   2.nikki kutta\n\t   3.krishana clg\n\t   4.aproo inum oruthan irukan but avanoda name solla mattan");
}
else if(user.equals("call pannu di"))
{
System.out.println(name+" : "+"hlo hlo");
}
else if(user.equals("sicu"))
{
System.out.println(name+" : "+"mm");
break;
}
else
{
System.out.println(name+" : "+"Puriyala da");
}
}
}
}
class Chrisly
{
String name="CHRISLY";
public void chat()
{
Scanner sc=new Scanner(System.in);
System.out.println("NOW TALK WITH CHRISLY");
while(true)
{
String user=sc.nextLine();
if(user.equals("hi"))
{
System.out.println(name+" : "+"hi");
}
else if(user.equals("hello"))
{
System.out.println(name+" : "+"mm sollu da");
}
else if(user.equals("unnoda fav person yarru di"))
{
System.out.println(name+" : "+"Jesus");
}
else if(user.equals("call pannu di"))
{
System.out.println(name+" : "+"Appa irukaru da");
}
else if(user.equals("husky voice la pesalam di"))
{
System.out.println(name+" : "+"mm");
}
else if(user.equals("bye"))
{
System.out.println(name+" : "+"bye da");
break;
}
else
{
System.out.println(name+" : "+"Puriyala da");
}
}
}
}
public class Ai
{
public static void main(String args[])
{
Samritha s=new Samritha();
Chrisly c=new Chrisly();
Scanner sc=new Scanner(System.in);
System.out.println("\nSELECT YOUR AI TO TALK (s=SAMRITHA) & (c=CHRISLY)");
while(true)
{
String n=sc.nextLine();
if(n.equals("s"))
s.chat();
else if(n.equals("c"))
c.chat();
else
System.out.println("CHOOSE CORRECTLY");
break;
}
}
}