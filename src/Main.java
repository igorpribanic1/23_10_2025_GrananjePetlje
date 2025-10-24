
public class Main {
    public static void main(String[] args) {
        // IF-ELSE grananje
//       int a = 4;
//       if (a > 5){
//            System.out.println("Broj je veći od 5");
//        } else{
//            System.out.println("Broj je manji od ili jednak 5");
//        }


        // Primjer 1
//        char spol = 'l';
//
//        if (spol == 'm'){
//            System.out.println("Korisnik je muška osoba");
//        } else if (spol == 'ž'){
//            System.out.println("Korisnik je ženska osoba");
//        } else{
//            System.out.println("Spol nije ispravno unesen");
//        }


        // Za svaku unešenu brojčanu ocjenu ispiši njenu opisnu vrijednost
//        int ocjena = 6;
//
//        if (ocjena == 1){
//            System.out.print("Ocjena je nedovoljan");
//        } else if (ocjena == 2){
//            System.out.print("Ocjena je dovoljan");
//        } else if (ocjena == 3){
//            System.out.print("Ocjena je dobar");
//        } else if (ocjena == 4){
//            System.out.print("Ocjena je vrlo dobar");
//        } else if (ocjena == 5){
//            System.out.print("Ocjena je odličan");
//        } else{
//            System.out.print("Ocjena nije ispravno unesena");
//        }



        // Primjer 2 - Na osnovu unesenog broja koji može biti od 1 - 1000000, definiraj porukom je li uneseni broj j
        // ednoznamenkast, dvoznamentast, troznamenkast, četveroznamenkast, peteroznamenkast,šesteroznamenkast ili
        // sedmeroznamenkast.
//        int broj = 1000;
//
//        if (broj < 1){
//            System.out.print("Upisani broj je premalen");
//        } else if (broj < 10){
//            System.out.print("Broj je jednoznamenkast");
//        } else if (broj < 100){
//            System.out.print("Broj je dvoznamenkast");
//        } else if (broj < 1000){
//            System.out.print("Broj je troznamenkast");
//        } else if (broj < 10000){
//            System.out.print("Broj je četveroznamenkast");
//        } else if (broj < 100000){
//            System.out.print("Broj je peteroznamenkast");
//        } else if (broj < 1000000){
//            System.out.print("Broj je šesteroznamenkast");
//        } else if (broj == 1000000){
//            System.out.print("Broj je sedmeroznamenkast");
//        } else{
//            System.out.print("Upisani broj je prevelik");
//        }



        // SWITCH - isključivo provjera jednakosti izraz = case
//        int switchOcjena = 5;
//        switch (switchOcjena){
//            case 1:
//                System.out.print("Ocjena je nedovoljan");
//                break;
//            case 2:
//                System.out.print("Ocjena je dovoljan");
//                break;
//            case 3:
//                System.out.print("Ocjena je dobar");
//                break;
//            case 4:
//                System.out.print("Ocjena je vrlo dobar");
//                break;
//            case 5:
//                System.out.print("Ocjena je odličan");
//                break;
//            default:
//                System.out.print("Upisana ocjena nije ispravna");
//
//        }


        // Provjera parnih i neparnih brojeva za prvih 5 brojeva - Grupiranje caseove
//        int brojevi = 6;
//        switch (brojevi){
//            case 1:
//            case 3:
//            case 5:
//                System.out.print("Broj je neparan");
//                break;
//            case 2:
//            case 4:
//                System.out.print("Broj je paran");
//                break;
//            default:
//                System.out.print("Upisani broj nije ispravan");
//        }


        // Primjer 3 - Na osnovu unesenog broja ispiši je li unešeni dan radni dan ili vikend.
        // Pokrijte slučaj i kada je uneseni broj nepostojeći dan u tjednu.
//        int dan = 3;
//        switch(dan){
//            case 1:
//            case 2:
//            case 3:
//            case 4:
//            case 5:
//                System.out.print("Radni dan");
//                break;
//            case 6:
//            case 7:
//                System.out.print("Neradni dan - Vikend");
//                break;
//            default:
//                System.out.print("Upisan je neispravni broj dana u tjednu");
//        }



        // Dodatni zadatak






    }
}