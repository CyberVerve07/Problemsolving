package lld.behaviourdesignpattern;

import java.util.ArrayList;
import java.util.List;

public class CyberVerve07 {
    // 1. Keep the list name consistent
    private List<YoutubeSubscriber> subscribers = new ArrayList<>();

    // 2. Add to the exact list declared above
    public void subscribe(YoutubeSubscriber subscriber) {
        subscribers.add(subscriber);
    }

    // Optional: Good practice in Observer pattern
    public void unsubscribe(YoutubeSubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    // 3. Iterate directly over the list
    public void notifySubscribers() {
        for (YoutubeSubscriber subscriber : subscribers) {
            subscriber.update();
        }
    }
    public  void uplodeVideo(){
        System.out.println("Video has been uploaded:");
        notifySubscribers();
    }
}
