package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductManage pm=new ProductManage();
        Scanner nhap= new Scanner(System.in);
        int choice=0;
        while(choice!5){
            System.out.println("=======Product Management System======");
            System.out.println("1 Them san pham moi");
            System.out.println("2.hien thi danh sach san pham");
            System.out.println("3.cap nhat danh sach san pham");
            System.out.println("4.xoa san pham da het hang");
            System.out.println("5.thoat chuong trinh");
            System.out.printf("nhap lua chon cua ban:");
            choice=nhap.nextInt();
            try{
                if (choice==1){
                    System.out.println("ID");
                    int id=nhap.nextInt();
                    System.out.println();
                }
            }
        }
    }
}