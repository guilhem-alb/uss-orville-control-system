package orville.vaisseau.composants;

public abstract class Composant {
    protected enum State {on,off,down}
    protected State state;

    public void toggle(){
        if (state== State.on){
            state=State.off;

        }
        else if(state==State.off){
            state=State.on;
        }   
    }
    public abstract void maintenance();
}
