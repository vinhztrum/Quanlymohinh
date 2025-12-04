/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Mohinh;

/**
 *
 * @author ASUS
 */


import java.util.Scanner;
import java.util.Date;

public abstract class Mohinh {
    protected String maMohinh;
    protected String tenMohinh;
    protected String nhaXuatBan;
    protected double donGia;
    protected int soLuong;
    protected Date ngayNhap;

    public Mohinh() {}

    public Mohinh(String maMohinh, String tenMohinh, String nhaXuatBan, double donGia, int soLuong, Date ngayNhap) {
        this.maMohinh = maMohinh;
        this.tenMohinh = tenMohinh;
        this.nhaXuatBan = nhaXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.ngayNhap = ngayNhap;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mã sách: ");
        maMohinh = sc.nextLine();
        System.out.print("Tên sách: ");
        tenMohinh = sc.nextLine();
        System.out.print("Nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();
        System.out.print("Đơn giá: ");
        donGia = sc.nextDouble();
        System.out.print("Số lượng: ");
        soLuong = sc.nextInt();
        ngayNhap = new Date(); // tự gán ngày hiện tại
    }

    public void xuat() {
        System.out.println("Mã sách: " + maMohinh);
        System.out.println("Tên sách: " + tenMohinh);
        System.out.println("Nhà XB: " + nhaXuatBan);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Ngày nhập: " + ngayNhap);
    }

    public abstract double thanhTien();
}
