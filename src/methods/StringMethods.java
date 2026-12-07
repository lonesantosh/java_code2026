package methods;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringMethods {

    static void main(String[] args) {
        String str="Java";
        String name="java";

        System.out.println("Length: "+str.length());
        System.out.println("Zero index character: "+str.charAt(0));
        System.out.println("Upper case: "+str.toUpperCase());
        System.out.println("Lower case: "+str.toLowerCase());
        System.out.println("Remove space: "+str.trim());
        System.out.println("String is empty or not: "+str.isEmpty());
        System.out.println("Single space mean string blank : "+name.isBlank());

        System.out.println("Strings are equals: "+str.equals(name));
        System.out.println("Equals ignore case: "+name.equalsIgnoreCase(str));

        System.out.println("String compare: "+str.compareTo(name));
        System.out.println("charcters contains: "+str.contains("Ja"));
        System.out.println("Start with: "+name.startsWith("j"));
        System.out.println("End with: "+str.endsWith("a"));
        System.out.println("matches: "+str.matches("[A-za-z]+"));

        System.out.println("first index of character : "+str.indexOf("Java"));
        System.out.println("Last index :"+str.lastIndexOf("Java"));
        System.out.println("Character index: "+str.indexOf('a'));
        System.out.println("Last index of character: "+str.lastIndexOf('j'));

        String s1="Hello SpringBoot";
        System.out.println("start with 3 character and remaining all: "+str.substring(3));
        System.out.println("Start and end letter:"+s1.substring(0,6));

        System.out.println(s1.replace("Hello","Angular"));
        System.out.println(s1.replaceAll("o","#"));
        System.out.println(s1.replaceFirst("o","k"));
        System.out.println(s1.concat(" application"));
        System.out.println("java ".repeat(4));

        int num=100;
        String value=String.valueOf(num);
        System.out.println(value);
        String name1="Santosh";
        char ch[]=name1.toCharArray();
        System.out.println(ch);

        String join=String.join("-","Java","Spring","Boot");
        System.out.println(join);

        String output=String.format("My age is %d",28);
        System.out.println(output);

        String s3=new String("Jitesh");
        String s4=s3.intern();
        String s5="Jitesh";

        System.out.println(s3==s4);// false because s3 heap obj & s4 is SCP obj
        System.out.println(s4==s5);

        String name2="Java\nSpring\nHibernate";
        System.out.println("return ascii value"+name2.codePointAt(0));
       //print every string in new line
        name2.lines().forEach(System.out::println);
        System.out.println("indent added space at begining of every line "+name2.indent(5));

        String S="    Java\n    Spring";
        System.out.println("Remove space\n"+S.indent(-3));

        String S1="    Java\n    Spring";
        System.out.println("Remove space from beginning \n"+S1.stripLeading());
        System.out.println("Remove space from end \n"+S1.stripTrailing());

        String S2="suhas";
        String result1=S2.transform(ss-> ss.toUpperCase());
        System.out.println(result1);

        String S3="lone atish";
        String result2= Arrays.stream(S3.split(" "))
                .map(word->word.substring(0,1).toUpperCase()+word.substring(1))
                .collect(Collectors.joining(" "));
        System.out.println("Every word first letter is capital: "+result2);
    }
}
