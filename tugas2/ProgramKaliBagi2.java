package tugas2;

public class ProgramKaliBagi2 {
    static void perkalian(){
        int x = 24;
        int kali = x >> 2;
        System.out.println(x *= kali);

        int kali2 = x << 2;
        System.out.println(x *= kali2);
    }

    static void pembagian (){
        int x = 24;
        int bagi = x >> 2;
        System.out.println(x /= bagi);

        int bagi2 = x << 2;
        System.out.println(x /= bagi2);
    }
    public static void main(String[] args) {
        System.out.println("Menampilkan perkalian");
        perkalian();
        System.out.println("Menampilkan pembagian");
        pembagian();

    }
}
