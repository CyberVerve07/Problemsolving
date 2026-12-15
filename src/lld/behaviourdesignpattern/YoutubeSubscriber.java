package lld.behaviourdesignpattern;

public class YoutubeSubscriber {
    private String name;
    private  long  subscribers;

    //Create a Constructor


    public YoutubeSubscriber(String name, long subscribers) {
        this.name = name;
        this.subscribers = subscribers;
    }

    public  void update(){
        System.out.println("Update notification:");
    }
}
