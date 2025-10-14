public class Sphere extends Circle {
    public double getVolume() {
        double volume = Math.PI * Math.pow(radius, 3) *4/3;
        return volume;
    }

    @Override
    public String getCharacteristics(){
        String characteristics = "Volume: " + getVolume();
        return characteristics;
    }
}
