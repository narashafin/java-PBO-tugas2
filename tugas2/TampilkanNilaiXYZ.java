package tugas2;

public class TampilkanNilaiXYZ {
    public static void main(String[] args) {
        System.out.println("Menampilkan Penambahan");
        penambahan();
        System.out.println("Menampilkan Pengurangan");
        pengurangan();

    }

    static void penambahan (){
        int x,y,z;
        x = 42;
        y = x++;
        System.out.println("Nilai X : " + x);
        System.out.println("Nilai Y : " + y);
        z = ++x;
        System.out.println("Nilai X : " + x);
        System.out.println("Nilai Z : " + z);
    }

    static void pengurangan (){
        int x,y,z;
        x = 42;
        y = x--;
        System.out.println("Nilai X : " + x);
        System.out.println("Nilai Y : " + y);
        z = --x;
        System.out.println("Nilai X : " + x);
        System.out.println("Nilai Z : " + z);
    }
}
