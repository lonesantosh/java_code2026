package string;

public class DivideStringIntoEqualsParts {
    static void main(String[] args) {
        /*
		 input=abcd
		 number of parts using input=2
		 output= ab cd
		 */
        String str="abcdgh";
        int n=2;// if i give 3 input then output is abc & dgh
        int len=str.length();
        int stringPart=len/n;

        String stringParts[]=new String[n];
        int temp=0;

        if(len%n !=0) {
            System.out.println("sorry, the string cannot be divided by zero "+n+" equals parts");
        }else
        {
            for(int i=0;i<len;i=i+stringPart) {
                String part=str.substring(i,i+stringPart);
                stringParts[temp]=part;
                temp++;
            }
        }
        for(int i=0;i<stringParts.length;i++) {
            System.out.println(stringParts[i]);
        }
    }
}
