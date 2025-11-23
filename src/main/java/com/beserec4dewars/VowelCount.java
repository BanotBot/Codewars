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

public class VowelCount {
    
    public int vowelCount(String word){
        word.toLowerCase();
        String[] vowels = {"a","e","i","o","u"};
        
        int counter = 0;
        
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            for (String vowel : vowels) {
                if (String.valueOf(c).equals(vowel)) {
                    counter++;
                }
            }
        }
        return counter;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter word : ");
        String word = input.readLine();
        
        VowelCount vow = new VowelCount();
        System.out.println("Vowel Count : " + vow.vowelCount(word));
    }
  
}
