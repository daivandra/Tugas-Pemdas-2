import java.util.Scanner;

public class tugaspemdas {
  public static void main(String[]args) {
    Scanner input = new Scanner(System.in);
    boolean loop;

    while(loop=true){
      System.out.println("Mau Menghitung luas apa?");
      System.out.println("1. Luas persegi");
      System.out.println("2. Luas persegi panjang");
      System.out.println("3. Luas segitiga");
      System.out.println("4. Luas lingkaran");
      System.out.print("Masukan Pilihan : ");
      int pilihan=input.nextInt();

      switch(pilihan){
        case 1:
          luasPersegi(pilihan);
          break;
        case 2:
          luasPersegiPanjang(pilihan, pilihan);
          break;
        case 3:
          luasSegitiga(pilihan, pilihan);
          break;
        case 4:
          luasLingkaran(pilihan);
          break;
        default:
          break;
      }
      input.nextLine();
      System.out.print("Apakah anda Ingin Mengulang?(yes/no) : ");
      String jwb = input.nextLine();
      
      if (jwb.equalsIgnoreCase("yes")) {
        loop=true;
      } else if (jwb.equalsIgnoreCase("no")){
        loop=false;break;
      }
      System.out.println();
    }
  }

  public static void luasPersegi(int s){
    Scanner input = new Scanner(System.in);

    System.out.print("Masukan sisi : ");
    s = input.nextInt();

    int luas= s*s;
    System.out.println("Luas Persegi : "+ luas);
  }

  public static void luasPersegiPanjang(int p,int l){
    Scanner input = new Scanner(System.in);

    System.out.print("Masukan Panjang : ");
    p = input.nextInt();
    System.out.print("Masukan Lebar : ");
    l = input.nextInt();
    
    int luas= p*l;
    System.out.println("Luas Persegi Panjang : "+ luas);
  }

  public static void luasSegitiga(int a,int t){
    Scanner input = new Scanner(System.in);
    System.out.print("Masukan Alas : ");
    a = input.nextInt();
    System.out.print("Masukan Tinggi : ");
    t = input.nextInt();

    double luas= a*t*1/2;
    System.out.println("Luas Segitiga : "+ luas);
  }

  public static void luasLingkaran(int r){
    Scanner input = new Scanner(System.in);

    System.out.print("Masukan Jari-Jari : ");
    r = input.nextInt();

    double luas= r*r*22/7;
    System.out.println("Luas Segitiga : "+ luas);
  }
}
