import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        MesinKopi mesinKopi = new MesinKopi(
            1200,      // jumlah kopi awal = 1.2 kg
            790 , // jumlah susu awal = 790 ml
            1500,      // jumlah susu awal = 1.5 kg
            1800,  // jumlah air awal  = 1.8 kg atau 1.8 liter
            10  // jumlah siklus awal = 10 (jika nol perlu perawatan)  
        );
        
        Resep[] resep = {
            new Resep("A", 100, 100, 300, 10_000),
            new Resep("B", 100, 100, 300, 11_000),
            new Resep("C", 100, 100, 300, 12_000),
        };
        
        String namaKafe = "Cawan Pagi";
        Kafe kafe = new Kafe(namaKafe, mesinKopi, resep);

        int pilihan = 0;
        do {

            cetakPilihan(namaKafe);

            System.out.printf("Pilih: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();

            if(pilihan==0){
                System.out.println("Program dihentikan.");
                break;
            }

            switch (pilihan) {
                case 1:
                    kafe.buatPesanan(scanner);
                    cetakKonfirmasi(scanner);
                    break;
                case 2:
                    kafe.cetakAntrean();
                    cetakKonfirmasi(scanner);
                    break;
                case 3:
                    kafe.buatKopi(scanner);
                    cetakKonfirmasi(scanner);
                    break;
                case 4:
                    kafe.cetakLaporan();
                    cetakKonfirmasi(scanner);
                default:
                    System.out.println("Pilihan tidak dikenal");
                    break;
            }

        } while (pilihan!=0);

        scanner.close();
    }

    private static void cetakPilihan(String namaKafe){
        System.out.printf("[=== Cafe %s ===]\n", namaKafe);
        System.out.printf("1. Buat Pesanan\n");
        System.out.printf("2. Cetak Antrean\n");
        System.out.printf("3. Buat Kopi\n");
        System.out.printf("4. Cetak Laporan\n");
    }

    private static void cetakKonfirmasi(Scanner scanner){
        System.out.printf("\nTekan Enter untuk kembali...      ");
        scanner.nextLine();
        System.out.printf("\n");
    }

}
