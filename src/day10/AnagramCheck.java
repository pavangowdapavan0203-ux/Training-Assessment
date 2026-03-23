package day10;


import java.util.*;
public class AnagramCheck {
    public static void main(String[] args) {
        String str1="Heart";
        String str2="Earth";
        //replace all removes all the white space, tab space and new line character
        str1=str1.toLowerCase().replaceAll("\\s","");
        str2=str2.toLowerCase().replaceAll("\\s","");
        //toCharArray converts entire strimng to an Array
        char []arr1=str1.toCharArray();
        char []arr2=str2.toCharArray();
        //sort the character Array
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if(Arrays.equals(arr1,arr2)){
            System.out.println("Anagram");
        }else {
            System.out.println("Not Anagram");
        }
    }

}
