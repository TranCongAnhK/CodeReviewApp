/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TranCongAnhKhoa_30211356537;
    import java.util.*;
public class TimKiemPhanTu {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        ArrayList<String> DanhSach = new ArrayList<>();
        DanhSach.add("Toan");
        DanhSach.add("Ly");
        DanhSach.add("Hoa");
        System.out.println("Danh Sach cac mon: "+DanhSach);
        System.out.println("Nhap mon de tim: ");
        String a = A.nextLine();
        if (DanhSach.contains(a)){
            System.out.println("Tim thay");
        }else{
            System.out.println("Khong tim thay");
        }    
    }
}
