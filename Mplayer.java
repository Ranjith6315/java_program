interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class CAR implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("Gps Navigation started");
    }
    public void playMusic(){
        System.out.println("music started");
    }
}
public class Mplayer {
    public static void main(String[]args){
        CAR obj =new CAR();
        obj.navigate();
        obj.playMusic();
    }
    
}
