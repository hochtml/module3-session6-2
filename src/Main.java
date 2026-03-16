import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String hoTen = "";
    static String email = "";
    static String dienThoai = "";
    static String matKhau = "";

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n************ QUẢN LÝ NGƯỜI DÙNG ************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    nhapThongTin();
                    break;

                case 2:
                    chuanHoaTen();
                    break;

                case 3:
                    kiemTraEmail();
                    break;

                case 4:
                    kiemTraSDT();
                    break;

                case 5:
                    kiemTraMatKhau();
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // 1. Nhập thông tin
    public static void nhapThongTin() {

        System.out.print("Nhập họ tên: ");
        hoTen = sc.nextLine();

        System.out.print("Nhập email: ");
        email = sc.nextLine();

        System.out.print("Nhập số điện thoại: ");
        dienThoai = sc.nextLine();

        System.out.print("Nhập mật khẩu: ");
        matKhau = sc.nextLine();
    }

    // 2. Chuẩn hóa họ tên
    public static void chuanHoaTen() {

        String[] words = hoTen.trim().toLowerCase().split("\\s+");
        String result = "";

        for (String w : words) {
            result += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
        }

        hoTen = result.trim();

        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
    }

    // 3. Kiểm tra email
    public static void kiemTraEmail() {

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (email.matches(regex)) {
            System.out.println("Email hợp lệ.");
        } else {
            System.out.println("Email không hợp lệ.");
        }
    }

    // 4. Kiểm tra số điện thoại VN
    public static void kiemTraSDT() {

        String regex = "^(03|05|07|08|09)\\d{8}$";

        if (dienThoai.matches(regex)) {
            System.out.println("Số điện thoại hợp lệ.");
        } else {
            System.out.println("Số điện thoại không hợp lệ.");
        }
    }

    // 5. Kiểm tra mật khẩu
    public static void kiemTraMatKhau() {

        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%!]).{8,}$";

        if (matKhau.matches(regex)) {
            System.out.println("Mật khẩu hợp lệ.");
        } else {
            System.out.println("Mật khẩu không hợp lệ.");
        }
    }
}