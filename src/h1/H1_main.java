package h1;

public class H1_main {
    public static void main(String[] args) {
        double guthaben = -100, monEingang = 200;
        int rating = -2;
        boolean warnhinweis, negativ;

        if (guthaben < 0) {
            negativ = true;
        } else {
            negativ = false;
        }
        if (guthaben > 0) {
            rating += 3;
        }
        if (guthaben == 0) {
            rating += 2;
        }
        if (guthaben < 0 && monEingang >= Math.abs(guthaben)) {
            rating += 1;
        }
        if (guthaben < 0 && monEingang < Math.abs(guthaben)) {
            rating -= 1;
        }
        if (guthaben < 0 && monEingang < guthaben && rating < 0){
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }
        System.out.println("guthaben: " + guthaben);
        System.out.println("monEingang: " + monEingang);
        System.out.println("rating: " + rating);
        System.out.println("warnhinweis: " + warnhinweis);
        System.out.println("negativ: " + negativ);
    }
}
