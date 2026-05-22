package lab11;

public class ApplicationLab9 {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel("ProiectareSoftware");
        MediaInterested subscriber1 = new MediaInterested("Alin");
        MediaInterested subscriber2 = new MediaInterested("Mihai");

        channel.addObserver(subscriber1);
        channel.addObserver(subscriber2);

        channel.uploadVideo("Introducere");
        channel.uploadVideo("Concluzie");

        channel.removeObserver(subscriber1);

        channel.uploadVideo("Feedback");
    }
}
