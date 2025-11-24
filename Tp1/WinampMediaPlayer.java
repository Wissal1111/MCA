import java.util.ArrayList;
import java.util.List;

public class WinampMediaPlayer implements AudioPlayer {
   private List<Stock> stocks = new ArrayList<>();
   @Override
   public void playAudio(String audio) {
       System.out.println("Playing audio in Winamp: " + audio);
   }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }
   
}
