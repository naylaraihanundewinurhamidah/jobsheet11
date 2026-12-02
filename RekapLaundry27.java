import java.util.Scanner;

public class RekapLaundry27 {
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputDataCucian(int[][] data, String[] layanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s | %-10s | %-6s | %-6s | %-6s | %-6s | %-6s | %-6s\n",
                "Layanan", "Harga/kg", "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu");
        System.out.println("---------------------------------------------------------------------------------");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s | Rp%-8d | %-6d | %-6d | %-6d | %-6d | %-6d | %-6d\n", layanan[i], harga[i], data[i][0], data[i][1], data[i][2], data[i][3], data[i][4], data[i][5]);
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan berat tertinggi : " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungDanTampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatanLayanan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s : Rp%,d\n", layanan[i], pendapatanLayanan);
        }
        System.out.println("----------------------------------");
        System.out.printf("Total Pendapatan 6 Hari : Rp%,d\n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        int[][] data = new int[4][6];

        inputDataCucian(data, layanan, sc);
        tampilTabel(data, layanan, harga);
        tampilLayananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk                  : " + namaHari[idxSibuk]);

        hitungDanTampilPendapatan(data, layanan, harga);
        sc.close();
    }
}