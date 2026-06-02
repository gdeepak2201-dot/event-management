public class Main{
    public static void main(String[] args){
        App app = new App();
        app.addvenue(1,100);
        app.addvenue(2,0);
        app.add();

        app.publishevent(1,new event(101,"workshop"));
        app.publishevent(2,new event(202 , "evet"));
        app.registration(new customer(1),new event(101,"exhibition"),true);
        app.registration(new customer(1),new event(101,"exhibition"),false);

        System.out.println();
        app.venuehandling(1);
        app.venuehandling(2);

        System.out.println();
        app.arrangingspeaker(new speaker(1,true));
        System.out.println();
        app.arrangingspeaker(new speaker(2,false));

        System.out.println();
        app.paymentcancellation(true,19);
        System.out.println();
        app.paymentcancellation(true,159);
        System.out.println();
        System.out.println();
        System.out.println();
        app.listing();



    }
}