package com.hjproject.helloworld;
import java.util.*;

public class InterviewQuestions {
    //In a list find of numbers,if the sum of before elements and sum of after elements are equal,return the index
    public int findIndex(int[] arr) {
        int arrLenght = arr.length;

        for (int i=0; i<arrLenght; i++) {
            System.out.println("Current index:" + i);
            int sumBefore = 0;
            int sumAfter = 0;
            for (int j=0; j<i; j++) {
                sumBefore += arr[j];
            }
            for (int k=arrLenght-1; k>i; k--) {
                sumAfter += arr[k];
            }

            System.out.println("Sum before:" + sumBefore);
            System.out.println("Sum after:" + sumAfter);
            if (sumBefore == sumAfter) {
                return i+1;
            }
        }
        return -1;
    }

    // In a array of number array them, if the adjusent number is smaller move it to the left and current to right. 
    //If arr is [1,2,3,4,6,7, 9, 8] = [2,1,4,3,7,6,9,8]
    public int[] sortArray(int[] arr) {
        int arrLenght = arr.length;

        for (int i=1; i<arrLenght; i++) {
            System.out.println("Current element:" + i);
            int currentIndex = i - 1;
            if (i % 2 == 0 && i != 1) { // check only the even elements
                System.out.println("Checking elements index:" + i + " and " + (i-1));
                if (arr[i] > arr[i-1]) {
                    System.out.println("Swapping:" + arr[currentIndex] + " with " + arr[currentIndex-1]);
                    //swap
                    int temp = arr[currentIndex];
                    arr[currentIndex] = arr[currentIndex-1];
                    arr[currentIndex-1] = temp;
                }
            } 
        }
        System.out.println("Sorted array:" + Arrays.toString(arr));
        return arr;
    }
}
