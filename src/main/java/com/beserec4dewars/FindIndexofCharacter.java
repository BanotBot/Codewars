/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beserec4dewars;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dell
 */
public class FindIndexofCharacter {
    
    public List<Integer> indexofChar(String word, char character){
        
        List<Integer> list = new ArrayList<>();
        int counter = 0;
        
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            
            if (c == character) {
                list.add(counter);
            }
            counter++;
        }
        return list;
    } 
    
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        FindIndexofCharacter j = new FindIndexofCharacter();
        
        System.out.print("Enter word : ");
        String word = input.readLine();
        
        System.out.print("Enter character [c] : ");
        String c = input.readLine();
       
        char toFindChar = c.charAt(0);
        
        System.out.println("Character is inside of the index of : " + j.indexofChar(word, toFindChar));
        
        
        
    }
            
    
}
