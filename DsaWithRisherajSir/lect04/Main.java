package DsaWithRisherajSir.lect04;
import java.util.Scanner;

public class Main {
    Scanner s = new Scanner(System.in);
    class StackArray{
        int top;
        int size;
        int[] stack;
        StackArray(int size){
            this.size = size;
            stack = new int[size];
            top = -1;
        }
        boolean isFull(){
            return top == size - 1;
        }
        boolean isEmpty(){
            return top == -1;
        }
        void push(int k){
            if(isFull()){
                System.out.println("satck overflow");
            }else{
                stack[++top]=k;
                System.out.println("Pushed");
            }
        
        }
        void pop(){
            if(isEmpty()){
                System.out.println("Underflow");
            }else{
                int p = stack[top];
                top = top-1;
                // int p = stack[top--]
            }
        }
        void addDataToArray(){
            System.out.println("Enter size of an Stack !!");
            size = s.nextInt();
            System.out.println();
            for(int i = 0; i < size; i++){
                stack[i] = s.nextInt();
            }
        }
        void printStack(){
            for(int i = top; i >= 0; i++){
                System.out.println(stack[i]);
            }
        }
    }
}
