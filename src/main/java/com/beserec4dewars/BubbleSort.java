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

public class BubbleSort {
    
    public static void bubbleSort(int arr[]){
        boolean swapped;
        
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1]; // swap part
                    arr[j + 1 ] = temp;
                    swapped = true;
                }
            }
            
            if (!swapped) {
                break;
            }
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter list of array : ");
        int size = Integer.parseInt(input.readLine());

        int[] arr = new int[size];
        for (int i = 0; i < arr.length ; i++) {
            System.out.print("Enter number of array : ");
            arr[i] = Integer.parseInt(input.readLine());
        }
        
        bubbleSort(arr);
        
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
