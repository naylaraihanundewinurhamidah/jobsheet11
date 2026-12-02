import java.util.Scanner;

public class HitungBalok27 {
    static int hitungLuas(int pjg, int lb) {
        return pjg * lb;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        return hitungLuas(a, b) * tinggi;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i + " ---");
            System.out.print("Masukkan panjang: ");
            int p = input.nextInt();
            System.out.print("Masukkan lebar  : ");
            int l = input.nextInt();
            System.out.print("Masukkan tinggi : ");
            int t = input.nextInt();

            System.out.println("Luas Permukaan Balok : " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume Balok         : " + hitungVolume(t, p, l));
        }
        input.close();
    }
}