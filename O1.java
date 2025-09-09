public class O1 {
    public static void main(String[] args) {
        
        double inntekt = 240000; // Skriv inn inntekt her

        double skatt = beregnTrinnskatt(inntekt);

        System.out.println("Inntekt: " + inntekt + " kr");
        System.out.println("Trinnskatten blir: " + skatt + " kr");
    }

    public static double beregnTrinnskatt(double inntekt) {
        double skatt = 0.0;

        // Trinn 1: Inntekt mellom 217 401 – 306 050 
        // Skattesats: 1,7 %
        if (inntekt > 217400) {
            double grense = Math.min(inntekt, 306050);
            skatt += (grense - 217400) * 0.017;
        }

        // Trinn 2: Inntekt mellom 306 051 – 697 150 
        // Skattesats: 4,0 %
        if (inntekt > 306050) {
            double grense = Math.min(inntekt, 697150);
            skatt += (grense - 306050) * 0.04;
        }

        // Trinn 3: Inntekt mellom 697 151 – 942 400 
        // Skattesats: 13,7 %
        if (inntekt > 697150) {
            double grense = Math.min(inntekt, 942400);
            skatt += (grense - 697150) * 0.137;
        }

        // Trinn 4: Inntekt mellom 942 401 – 1 410 750 
        // Skattesats: 16,7 %
        if (inntekt > 942400) {
            double grense = Math.min(inntekt, 1410750);
            skatt += (grense - 942400) * 0.167;
        }

        // Trinn 5: Inntekt over 1 410 751 
        // Skattesats: 17,7 %)
        if (inntekt > 1410750) {
            skatt += (inntekt - 1410750) * 0.177;
        }

        return skatt;
    }
}
