import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {

    List<venue> allvenue = new ArrayList<>();
    Map<customer,event> allregistration = new HashMap<>();
    List<speaker> allspeaker = new ArrayList<>();
    List<event> allevent = new ArrayList<>();

    public void add(){
        allevent.add(new event(1,"workshop"));
        allevent.add(new event(2,"exhibition"));
    }
    public void addspeaker(speaker speak){
        allspeaker.add(new speaker(speak.getSpeakid(),speak.isAvailablity()));
    }

    public void addvenue(int id ,int caacity){
        allvenue.add(new venue(id,caacity));
    }


    public void publishevent(int id,event eventing){
        for(speaker all :allspeaker){
            if(all.getSpeakid()==id){
                if(all.isAvailablity()){
                    allevent.add(eventing);
                    System.out.print("success");
                }
                else{
                    System.out.print("he is not avaiabe");
                }
            }

        }
    }

    public void registration(customer cus ,event eventing,boolean available){
        if(available){
            System.out.println("availble registered");
            allregistration.put(cus,eventing);
        }
        else{
            System.out.println("booking closed");
        }
    }

    public void venuehandling (int id){
        for(venue ven :allvenue ) {
            if(ven.getvenueid()==id) {
                if (ven.getcapacity() < 0) {
                    System.out.print("no seat available");
                    return;
                }
            }
            else {
                ven.setCapacity();
                System.out.println("booking availabe");
            }
        }
    }


    public void arrangingspeaker(speaker speak){
        if(speak.isAvailablity()){
            System.out.println("available can be booked");
            allspeaker.add(speak);
        }
        else{
            System.out.print("speaker busy");
        }
    }




    public void paymentcancellation(boolean payment,int timing){
        if(timing<48){
            System.out.println("cancell");
        }
        else{
            System.out.println("cannot acncel");
        }
        if(payment ){
            System.out.println("payment success and payment refunded ");
            if(allregistration.containsKey(new customer(1))){
                allregistration.remove(1);
            }
        }
    }


    public void listing(){
        for (event eve :allevent){
            System.out.println(eve.getEventid()+" "+eve.getCategory());
        }
    }
}
