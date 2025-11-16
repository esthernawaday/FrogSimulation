public class FrogSimulation {
    private int goalDistance;
    private int maxHops;
    public FrogSimulation(int dist, int numHops){
        goalDistance = dist;
        maxHops = numHops;
    }
    private int hopDistance(){
        return (int) (Math.random() * 21) - 10;
    }
    public boolean simulate(){
        int position = 0;
        for (int i = 0; i < maxHops; i++){
            position += hopDistance();
            if (position >= goalDistance){
                return true;
            }
            if (position < goalDistance){
                return false;
            }
        }
        return false;
    }
    public double runSimulations(int num){
        int count = 0;
        for (int i = 0; i < num; i++){
            if (simulate()){
                count++;
            }
        }
        return (double) count / num;
    }
}
