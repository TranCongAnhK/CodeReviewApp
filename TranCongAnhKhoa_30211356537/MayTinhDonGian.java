
package TranCongAnhKhoa_30211356537;
    import java.util.*;
public class MayTinhDonGian {
    public static void main(String[] args) {
        Scanner A = new Scanner (System.in);
        
        System.out.print("Nhap so thu 1: ");
        int a1 = A.nextInt();
        
        System.out.print("Nhap so thu 2:");
        int a2 = A.nextInt();
        A.nextLine();
        System.out.print("Nhap toan tu (+,-,*,/): ");
        String a3 = A.nextLine();
        
        switch (a3){
            case "+":
                int tong = a1+a2;
                System.out.println("Tong: "+tong);
                break;
            case "-": 
                int hieu = a1-a2;
                System.out.println("Hieu: "+hieu);
                break;
            case "*":
                int nhan = a1*a2;
                System.out.println("Nhan: "+nhan);
                break;
            case "/":
                if (a2 !=0){
                                    double chia = a1/a2;

                    System.out.println("Chia: "+chia);
                }else{
                    System.out.println("Khong the thuc hien phep tinh");
                }
                break;
            default:
        }
    }
}
