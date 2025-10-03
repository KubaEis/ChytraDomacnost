public class Disney implements IStreamingService {
    private boolean prehravani;
    private int pocitadlo = 0;
    @Override
    public boolean prehrava() {
        return prehravani;
    }

    @Override
    public void stop() {
        prehravani = false;
        System.out.println("Disney+ přehrávání ukončeno.");
    }

    @Override
    public void prehrat(String nazevTitulu) {
        prehravani = true;
        System.out.println("Přehrávání na Disney+: " + nazevTitulu);
        pocitadlo++;
    }

    @Override
    public boolean isPrehravani() {
        return prehravani;
    }
}
