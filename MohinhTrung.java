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

public class MohinhTrung extends Mohinh {
    private double thue;

    public MohinhTrung() {}

    @Override
    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Thuế: ");
        thue = sc.nextDouble();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thuế: " + thue);
        System.out.println("Thành tiền: " + thanhTien());
    }

    @Override
    public double thanhTien() {
        return donGia * soLuong + thue;
    }
}
