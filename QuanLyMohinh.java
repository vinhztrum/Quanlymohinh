package Mohinh;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyMohinh {

    private ArrayList<Mohinh> dsMohinh;

    public QuanLyMohinh() {
        dsMohinh = new ArrayList<>();
    }

    // ============================
    // 1. Thêm mô hình
    // ============================
    public void themMohinh() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chọn loại Mô hình cần thêm:");
        System.out.println("1. Nhật");
        System.out.println("2. Trung");
        System.out.print("Lựa chọn: ");
        int loai = sc.nextInt();

        Mohinh s;

        switch (loai) {
            case 1:
                s = new MohinhNhat();
                break;
            case 2:
                s = new MohinhTrung();
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }

        s.nhap();
        dsMohinh.add(s);
        System.out.println(">> Đã thêm Mô hình thành công!");
    }

    // ============================
    // 2. Xuất danh sách
    // ============================
    public void xuatDanhSach() {
        System.out.println("\n====== DANH SÁCH MÔ HÌNH ======");
        for (Mohinh s : dsMohinh) {
            s.xuat();
            System.out.println("---------------------------");
        }
    }

    // ============================
    // 3. Tổng tiền Mô hình Nhật
    // ============================
    public double tongTienMHN() {
        double tong = 0;
        for (Mohinh s : dsMohinh) {
            if (s instanceof MohinhNhat) {
                tong += s.thanhTien();
            }
        }
        return tong;
    }

    // ============================
    // 4. Tổng tiền Mô hình Trung
    // ============================
    public double tongTienMHT() {
        double tong = 0;
        for (Mohinh s : dsMohinh) {
            if (s instanceof MohinhTrung) {
                tong += s.thanhTien();
            }
        }
        return tong;
    }

    // ============================
    // 5. Menu
    // ============================
    public void menu() {
        Scanner sc = new Scanner(System.in);
        int choose;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm Mô hình");
            System.out.println("2. Xuất danh sách");
            System.out.println("3. Tổng tiền Mô hình Nhật");
            System.out.println("4. Tổng tiền Mô hình Trung");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choose = sc.nextInt();

            switch (choose) {
                case 1:
                    themMohinh();
                    break;
                case 2:
                    xuatDanhSach();
                    break;
                case 3:
                    System.out.println("Tổng tiền MHN = " + tongTienMHN());
                    break;
                case 4:
                    System.out.println("Tổng tiền MHT = " + tongTienMHT());
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choose != 0);
    }
}
