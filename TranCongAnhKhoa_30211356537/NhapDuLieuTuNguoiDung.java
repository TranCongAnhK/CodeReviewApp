/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TranCongAnhKhoa_30211356537;
    import java.util.Scanner;
public class NhapDuLieuTuNguoiDung {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        System.out.print("- Ban muon nhap bao nhieu ten ?");
        int n = A.nextInt();
        A.nextLine();
        String[] Mang = new String[n];
        
        for (int i =0; i<n; i++){
            System.out.print("- Nhap ten thu "+(i+1)+":");
            Mang[i] = A.nextLine();
        }
        System.out.print("Danh sach ten da nhap: ");
        for (int i =0; i<n; i++){
            System.out.println(Mang[i]);
        }
    }
}
