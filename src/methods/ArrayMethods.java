package methods;

import java.util.Arrays;
import java.util.List;

public class ArrayMethods {
    static void main(String[] args) {
// all methods of array is present in Arrays
        int arr[]={2,33,5,7,11,3,44,26};

        Arrays.sort(arr);
        System.out.println("Arrays.toString()-- Converts an array into a readable String");
        System.out.println(Arrays.toString(arr));

        int a[]={10,20,30};
        int b[]={10,30,20};
// true after sort Arrays.sort(a); Arrays.sort(b);
        System.out.println("false because array compares without sort that why false & True after sort compare");
        System.out.println(Arrays.equals(a,b));

        System.out.println("copyOf()-- copy all element upto length 5 when length 5 missing then add '0' to complete length");
       int copy[]=Arrays.copyOf(a,5);
       System.out.println(Arrays.toString(copy));

        int cop1[]={10,20,30,40,50,60,70};
        System.out.println("copyOfRange() copy from index 1 to 4 ... 20,30,40");
        int copyofRange[]=Arrays.copyOfRange(cop1,1,4);
        System.out.println(Arrays.toString(copyofRange));

      int cp[]=new int[5];
        System.out.println("fill() add 6(passed value) 5 times upto given length");
      Arrays.fill(cp,6);
        System.out.println(Arrays.toString(cp));

        int array[]={1,2,3,4,5};
        String str="Java";
        System.out.println(array.length);
        System.out.println(str.length());

        System.out.println("setAll() modify array with given condition and print");
        int arr2[]=new int[5];
        Arrays.setAll(arr2,i-> i*3);
        System.out.println(Arrays.toString(arr2));


        int arr3[]={10,20,30,40};
        int sum=Arrays.stream(arr3).sum();
        System.out.println(sum);
        int arr4[]={10,20,50,40};
        System.out.println(Arrays.compare(arr3,arr4));
        System.out.println(Arrays.mismatch(arr3,arr4));// return 1st index of miss-match element
        System.out.println(Arrays.hashCode(arr3));

        System.out.println("deepToString() like flatMap to convert into single array");
        int arr5[][]={{1,2,3},{4,5,6}};
        System.out.println(Arrays.deepToString(arr5));

        String s1[]={"Java","SQL","Angular"};
        List<String> list=Arrays.asList(s1);
        System.out.println(list);

        byte s2[]={-1};
        byte s3[]={1};
        System.out.println(Arrays.compareUnsigned(s2,s3));

    }
}
