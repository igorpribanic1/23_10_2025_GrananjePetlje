public class Zadatak {
    public static void  main(String[] args) {
        // Upis podataka
        char planet = 'S'; // M - Mars, J - Jupiter, S - Saturn
        char statusVjernosti = 'G'; // G - Zlatni, S - Srebrni, N - Nikakav/Nema
        int dob = 14;
        double osnovnaCijena = 0;
        double popustVjernosti = 0;
        double bonusPopust = 0;
        double ukupniPopust = 0;
        double konacnaCijena = 0;

        switch (planet){
            case 'M':
                osnovnaCijena = 50000;
                break;
            case 'J':
                osnovnaCijena = 80000;
                break;
            case 'S':
                osnovnaCijena = 120000;
                break;
            default:
                osnovnaCijena = 0;
                System.out.println("Odredišni planet nije odabran ili je odabran planet koji za ovo putovanje nije dozvoljen!");
        }


        if (osnovnaCijena > 0) {

            if(statusVjernosti == 'G'){
                popustVjernosti = 0.15;
            } else if(statusVjernosti == 'S'){
                popustVjernosti = 0.1;
            } else if(statusVjernosti == 'N'){
                popustVjernosti = 0;
            }

            if((dob > 0) && (dob < 16)){
                bonusPopust = 5000;
            }

            if(dob > 60){
                bonusPopust = 2000;
            }

            ukupniPopust = popustVjernosti * osnovnaCijena + bonusPopust;
            konacnaCijena = osnovnaCijena - ukupniPopust;
            System.out.println("Osnovna cijena vašeg putovanja iznosi " + osnovnaCijena);
            System.out.println("Ukupno ostvareni popust iznosi " + ukupniPopust);
            System.out.println("Konačna cijena vašeg putovanja iznosi " + konacnaCijena);
        }

    }
}
