package accommodation;

public class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
        }
    }

    public void switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
        }
    }

    public void reportStatus() {
        System.out.println("------------------------------------------------");
        System.out.println("Area Name: " + name);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + " is " + (lights[i] ? "ON" : "OFF"));
        }
        System.out.println("------------------------------------------------");
    }
}