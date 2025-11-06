package h3;

public class H3_main {
    public static void main(String[] args){
        int max=7, fix=2, wartend= 2;
        boolean istVoll;

        if(max<=fix){
            istVoll = true;
        } else {
            istVoll = false;
        }

        if(!istVoll){
            int rest = max - fix;
            if(wartend >= rest){
                wartend = wartend - rest;
                fix = max;
                istVoll = true;
            } else {
                fix = fix + wartend;
                wartend = 0;
                istVoll = false;
            }
        }

        System.out.println("Max: " + max);
        System.out.println("Fix: " + fix);
        System.out.println("Wartend: " + wartend);
        System.out.println("IstVoll: " + istVoll);

    }
}
