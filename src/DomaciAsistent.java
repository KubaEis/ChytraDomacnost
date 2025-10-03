import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Třída DomaciAsistent spravuje seznam chytrých zařízení a streamovacích služeb.
 * Umožňuje přidávat zařízení a služby, zapínat a vypínat všechna zařízení,
 * a přehrávat obsah na všech streamovacích službách.
 */
public class DomaciAsistent {
    private List<ISmartDevice> zarizeni = new ArrayList<>();
    private List<IStreamingService> sluzby = new ArrayList<>();
    private Scanner scanner;

    public DomaciAsistent(Scanner scanner){
        this.scanner = scanner;
        sluzby.add(new Netflix());
        sluzby.add(new Spotify());
    }

    /**
     * Přidá chytré zařízení do seznamu spravovaných zařízení.
     *
     */
    public void pridejZarizeni() {
        System.out.println("Vyberte typ zařízení:");
        System.out.println("1. SmartLight");
        System.out.println("2. SmartThermostat");
        int typ = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Zadejte název zařízení: ");
        String nazev = scanner.nextLine();

        switch (typ) {
            case 1:
                zarizeni.add(new SmartLight(nazev));
                break;
            case 2:
                System.out.print("Zadejte počáteční teplotu: ");
                double teplota = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                zarizeni.add(new SmartThermostat(nazev, teplota));
                break;
            default:
                System.out.println("Neplatný typ zařízení.");
        }
    }



    /**
     * Odebere chytré zařízení ze seznamu spravovaných zařízení.
     */
    public void odeberZarizeni() {
        System.out.println("Vyberte typ zařízení:");
        System.out.println("1. SmartLight");
        System.out.println("2. SmartThermostat");
        int typ = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Zadejte název zařízení: ");
        String nazev = scanner.nextLine();

        switch (typ) {
            case 1:
                for(int i = 0; i<zarizeni.size(); i++){
                    if (zarizeni.get(i) instanceof SmartLight){
                        if (((SmartLight) zarizeni.get(i)).getNazev().equals(nazev)){
                            zarizeni.remove(i);
                        }
                    }
                }
                break;
            case 2:
                for(int i = 0; i<zarizeni.size(); i++){
                    if (zarizeni.get(i) instanceof SmartThermostat){
                        if (((SmartThermostat) zarizeni.get(i)).getNazev().equals(nazev)){
                            zarizeni.remove(i);
                        }
                    }
                }
                break;
            default:
                System.out.println("Neplatný typ zařízení.");
        }
    }
    public void zmenNazevZarizeni() {
        System.out.println("Vyberte typ zařízení:");
        System.out.println("1. SmartLight");
        System.out.println("2. SmartThermostat");
        int typ = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Zadejte název zařízení: ");
        String nazev = scanner.nextLine();

        switch (typ) {
            case 1:
                for(int i = 0; i<zarizeni.size(); i++){
                    if (zarizeni.get(i) instanceof SmartLight){
                        if (((SmartLight) zarizeni.get(i)).getNazev().equals(nazev)){
                            System.out.println("Napiste novy nazev zarizeni: ");
                            String novyNazev = scanner.nextLine();
                            ((SmartLight) zarizeni.get(i)).setNazev(novyNazev);
                        }
                    }
                }
                break;
            case 2:
                for(int i = 0; i<zarizeni.size(); i++){
                    if (zarizeni.get(i) instanceof SmartThermostat){
                        if (((SmartThermostat) zarizeni.get(i)).getNazev().equals(nazev)){
                            System.out.println("Napiste novy nazev zarizeni: ");
                            String novyNazev = scanner.nextLine();
                            ((SmartThermostat) zarizeni.get(i)).setNazev(novyNazev);
                        }
                    }
                }
                break;
            default:
                System.out.println("Neplatný typ zařízení.");
        }
    }

    /**
     * Vypíše všechna spravovaná chytrá zařízení.
     */
    public void vypisZarizeni() {
        System.out.println("Seznam spravovaných zařízení:");
        for (ISmartDevice z : zarizeni) {
            System.out.println(z.stav());
        }
    }

        /**
     * Zapne všechna spravovaná chytrá zařízení.
     */
    public void zapniVse() {
        for (ISmartDevice z : zarizeni) {
            z.zapni();
        }
    }

    /**
     * Vypne všechna spravovaná chytrá zařízení.
     */
    public void vypniVse() {

    }

    /**
     * Přehrává zadaný obsah na všech spravovaných streamovacích službách.
     */
    public void prehratNaVsechSluzbach() {
        System.out.print("Zadejte název obsahu, který chcete přehrát: ");
        String nazev = scanner.nextLine();
        for (IStreamingService s : sluzby) {
            s.prehrat(nazev);
        }
    }

    /**
     * Ovládá chytrý termostat podle zadaného názvu a umožňuje nastavit novou teplotu.
     * Pokud termostat s daným názvem není nalezen, zobrazí chybovou zprávu.
     */
    public void ovladaniTermostatu() {
        for(int i = 0; i<zarizeni.size(); i++){
            if (zarizeni.get(i) instanceof SmartThermostat){
                System.out.println("Nazev:"+((SmartThermostat) zarizeni.get(i)).getNazev());
            }
        }
        System.out.println("Zadejte název termostatu, který chcete ovládat:");
        String nazev = scanner.nextLine();
        for (ISmartDevice z : zarizeni) {
            if ((z instanceof SmartThermostat) && (z.stav().equals(nazev))) {
                System.out.print("Zadejte novou teplotu: ");
                double teplota = scanner.nextDouble();
                scanner.nextLine();
                ((SmartThermostat) z).nastavTeplotu(teplota);
                return;
            }
        }
        System.out.println("Termostat s názvem " + nazev + " nebyl nalezen.");
    }
    public void vypsaniZapnutychANezastavenych() {
        for(int i = 0; i<zarizeni.size(); i++){
            if (zarizeni.get(i) instanceof ISmartDevice){
                if(((ISmartDevice) zarizeni.get(i)).isZapnuto()){
                    System.out.print(zarizeni.get(i).toString());
                }
            }
        }
        for(int i = 0; i<zarizeni.size(); i++){
            if (zarizeni.get(i) instanceof IStreamingService){
                if(((IStreamingService) zarizeni.get(i)).isPrehravani()){
                    System.out.print(zarizeni.get(i).toString());
                }
            }
        }

    }

}

