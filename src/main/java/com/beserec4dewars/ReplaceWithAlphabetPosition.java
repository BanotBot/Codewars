/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beserec4dewars;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Welcome.
    In this kata you are required to, given a string, replace every letter with its position in the alphabet.
    If anything in the text isn't a letter, ignore it and don't return it.
    "a" = 1, "b" = 2, etc.
    Example
    Input = "The sunset sets at twelve o' clock."
    Output = "20 8 5 19 21 14 19 5 20 19 5 20 19 1 20 20 23 5 12 22 5 15 3 12 15 3 11"
*/

public class ReplaceWithAlphabetPosition {
    
    public int[] returnList(String word){
        word.toLowerCase();
        
        int counter = 1;
        
       
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < word.length(); i++) {
            char w = word.charAt(i);
            
            counter = 1; // reset every alphabet
            
            // Get the alphabet
            for (char c = 'a'; c <= 'z'; c++) {
                if (w == c) {
                    list.add(counter);
                    break;
                }
                counter++;
            }
        }
        
        int[]result = new int[list.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }
        return result;
    }
    
    public static void main(String[] args) {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        
        try {
            System.out.print("Enter word : ");
            String word = input.readLine();
            ReplaceWithAlphabetPosition instance = new ReplaceWithAlphabetPosition();
            System.out.println("Word Position : " + Arrays.toString(instance.returnList(word)));

        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
}
