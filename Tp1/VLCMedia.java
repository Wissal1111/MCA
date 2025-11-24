public class VLCMedia  implements VideoPlayer, AudioPlayer {
   

    @Override
    public void playVideo(String video) {
        System.out.println("Playing video in VLC: " + video);
    }

    @Override
    public void playAudio(String audio) {
        System.out.println("Playing audio in VLC: " + audio);
    }
}

    
   



