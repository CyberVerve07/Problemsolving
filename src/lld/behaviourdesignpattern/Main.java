package lld.behaviourdesignpattern;

public class Main {
    static void main() {
        //Create the subscribers

         YoutubeSubscriber subscriber=new YoutubeSubscriber("Aditya",34);
        YoutubeSubscriber subscriber2=new YoutubeSubscriber("Kartik",3567);
        YoutubeSubscriber subscriber3=new YoutubeSubscriber("Akash",4);
        YoutubeSubscriber subscriber4=new YoutubeSubscriber("Puja",56);
        YoutubeSubscriber subscriber5=new YoutubeSubscriber("Sonam",384);
        YoutubeSubscriber subscriber6=new YoutubeSubscriber("Sneha",35);


CyberVerve07 cyberVerve07=new CyberVerve07();
cyberVerve07.subscribe(subscriber);
cyberVerve07.subscribe(subscriber2);
cyberVerve07.subscribe(subscriber3);
cyberVerve07.subscribe(subscriber4);

  cyberVerve07.uplodeVideo();


    }
}
