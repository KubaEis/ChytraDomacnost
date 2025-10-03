public class Netflix implements IStreamingService {
    private boolean prehravani;
    private int pocitadlo = 0;
    @Override
    public void prehrat(String nazevTitulu) {
        prehravani = true;
        System.out.println("Přehrávání na Netflixu: " + nazevTitulu);
        pocitadlo++;
    }

      @Override
    public void stop() {
        prehravani = false;
        System.out.println("Netflix přehrávání ukončeno.");
    }

    @Override
    public boolean prehrava() {
        return prehravani;
    }

    public boolean isPrehravani() {
        return prehravani;
    }

    public int getPocitadlo() {
        return pocitadlo;
    }
}

