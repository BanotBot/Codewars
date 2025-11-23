/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beserec4dewars;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author Dell
 */
public class IsPalindrome {
   
    private String reverseString(String word){
        String reverse = "";
        
        for (int i = word.length() - 1 ; i >= 0 ; i--) {
            char c = word.charAt(i);
            reverse += c;
        }
        return reverse;
    }
    
    public static void main(String[] args) throws IOException {
        
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter word to see if palindrome : ");
        String word = input.readLine();
        IsPalindrome ispalindromeObj = new IsPalindrome();
        
        String reverse = ispalindromeObj.reverseString(word);
        
        if (reverse.equals(word)) {
            System.out.println("Palindrome");
        }else{
            System.out.println("Not palindrome");
        }
    }
}
