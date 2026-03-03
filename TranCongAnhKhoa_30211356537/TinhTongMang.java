
package TranCongAnhKhoa_30211356537;

import java.util.Scanner;
public class TinhTongMang {
    public static void main(String[] args) {
        int[] Mang = {10,20,30,40,50};
        int sum =0;
        for (int x : Mang){
        sum += x;
        }
        System.out.println("Tong cac phan tu trong mang: "+sum);
    }
}
