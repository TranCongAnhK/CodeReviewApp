
package TranCongAnhKhoa_30211356537;
    import java.util.Scanner;
    import java.text.SimpleDateFormat;
public class NhapXuatThongTinSV {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.print("id: ");
        int id = Integer.parseInt(A.nextLine());
        System.out.print("Ho va ten: ");
        String name = A.nextLine();
        System.out.print("Nhap lop: ");
        String Class = A.nextLine();
        System.out.println("Nhap ngay sinh(dd/MM/yyyy): ");
        String day = A.nextLine();
        System.out.println("Nhap GPA: " );
        double gpa = A.nextDouble();
        
        System.out.println("id: "+id);
        System.out.println("Ho va ten: "+name);
        System.out.println("Lop: "+Class);
        System.out.println("Ngay sinh: "+day);
        System.out.println("GPA: "+gpa);
    }
} 
// jhkashjdhjgasdhjgas

