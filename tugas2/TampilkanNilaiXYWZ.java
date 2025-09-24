package tugas2;

public class TampilkanNilaiXYWZ {
    static void penambahan(){
        int w,x,y,z;
        x = 5;
        w = 5;
        y = 8 - x++;
        z = 8 - ++w;

        System.out.println("Nilai w : " + w);
        System.out.println("Nilai x : " + x);
        System.out.println("Nilai y : " + y);
        System.out.println("Nilai z : " + z);
    }

    static void pengurangan(){
        int w,x,y,z;
        x = 5;
        w = 5;
        y = 8 -x--;
        z = 8 - --w;
        System.out.println("Nilai w : " + w);
        System.out.println("Nilai x : " + x);
        System.out.println("Nilai y : " + y);
        System.out.println("Nilai z : " + z);
    }

    public static void main(String[] args) {
        System.out.println("Menampilkan penambahan");
        penambahan();
        System.out.println("Menampilkan pengurangan");
        pengurangan();
    }
}
