/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mohinh;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class MohinhNhat extends Mohinh {
    private String tinhTrang; // mới / cũ

    public MohinhNhat() {}

    @Override
    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Tình trạng (moi/cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tình trạng: " + tinhTrang);
        System.out.println("Thành tiền: " + thanhTien());
    }

    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi"))
            return donGia * soLuong;
        else
            return donGia * soLuong * 0.5;
    }
}
