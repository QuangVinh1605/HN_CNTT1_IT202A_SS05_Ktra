package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Product {
   public int id;
   public String name;
   public double price;
   public int quantity;
   public String category;

    public Product(String name, int quantity, int id, String category) {
        this.name = name;
        this.quantity = quantity;
        this.id = id;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    @Override
    public String toString(){
        return "ID:"+id+"|  Name"+name+"| price:"+price+"| quantity:"+quantity+"| category:"+category;
    }

}
class InvalidProductException extends Exception{
    public InvalidProductException(String thongBao){
        super(thongBao);

    }
}

class ProductManage{
    public List<Product> danhSach=new ArrayList<>();

    public void themMoi(Product pd)throws InvalidProductException{
     boolean trungma=danhSach.stream().anyMatch(item->item.getId()==pd.getId());
     if (trungma) throw new InvalidProductException("Loi: id nay da ton tai");
     danhSach.add(pd);
    }
    public void hienThi(Product pd){
        if (danhSach.isEmpty()){
            System.out.printf("kho danh trong");
        }
        danhSach.forEach(System.out::println);
    }
    public void updatebyID(int ID,int SoLuongMoi)throws InvalidProductException{

    }
    public void xoaSanPham(){
danhSach=danhSach.stream().filter(p->p.getQuantity()>0).collect(Collectors.toList());
        System.out.println("da don dep kho hang");
    }

}
