public class nicecar {
    public engine engine;
    public music music = new musicplayer();

    nicecar(){
        engine = new eengine();
    }
    void start(){
        engine.start();
    }
    void stop(){
        engine.stop();
    }
    void musicon(){
        music.start();
    }
    void musicoff(){
        music.stop();
    }
    void updateengine(){
        engine=new pengine();
    }
    
}
