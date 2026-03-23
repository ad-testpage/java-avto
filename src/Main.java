// razred Avto
class Avto {
    String znamka;
    String model;
    int leto;
    int hitrost;

    public Avto(String znamka, String model, int leto) {
        this.znamka = znamka;
        this.model  = model;
        this.leto  = leto;
        this.hitrost = 0;
    }

    //izpis osnovnih podatkov
    public void izpisi() {
        System.out.println(znamka + " " + model + " (" + leto + ")");
    }

    //pospesevanje
    public void pospesi(int koliko) {
        hitrost += koliko;
        System.out.println(model + " zdaj vozi " + hitrost + "km/h");
    }

    //zaviranje z avtomatskim parkiranjem, ce hitrost zaviranja pade do 0
    public void zavri(int koliko) {
        hitrost -= koliko;
        if (hitrost <= 0) {
            hitrost = 0;
            parkiraj(); //klic metode parkiraj
        } else {
            System.out.println(model + " zdaj vozi " + hitrost + "km/h");
        }
    }

    //parkiranje
    public void parkiraj() {
        hitrost = 0;
        System.out.println(model + "je parkiran.");
    }

    //starost avta
    public void starost() {
        int starost = 2026 - leto;
        System.out.println(model + " je star " + starost + "let");
    }

    //moč poraba
    public void poraba()  {
        double poraba = leto / 100.00;
        System.out.println(model + " ima porabo " + poraba + " litrov/100 km");
    }
}
//razred voznik
class Voznik {
    String ime;
    String priimek;
    int starost;

    public Voznik(String ime, String priimek, int starost) {
        this.ime = ime;
        this.priimek = priimek;
        this.starost = starost;
    }

    //metoda, ki vozi avto
    public void vozi(Avto avto, int koliko) {
        System.out.println(ime + " " + priimek + " " + "vozi " + avto.model);
        avto.pospesi(koliko);
    }

    //izpis podatkov o vozniku
    public void izpisi() {
        System.out.println(ime + " " + priimek + " (" + starost + " let)");
    }
}

// Glavni razred Main
public class Main {
    public static void main(String[] args) {

        Avto a1 = new Avto("BMW", "X5", 2022);
        Voznik v1 = new Voznik("Janez", "Novak", 30);

        //Izpis podatkov
        v1.izpisi();
        a1.izpisi();

        //voznik vozi avto
        v1.vozi(a1, 50);
        v1.vozi(a1, 20);

        //zaviranje
        a1.zavri(40);
        a1.zavri(20);

        //parkiranje
        a1.parkiraj();

        //starost avta
        a1.starost();

        //poraba avta
        a1.poraba();
    }
}


