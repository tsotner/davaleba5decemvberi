public class Weather {
    String city;
    int speed;
    int percent;
    boolean rain;
    boolean cloudy;
    boolean sunny;

    public Weather (String city, int speed, int percent, boolean rain, boolean cloudy, boolean sunny) {
        this.city = city;
        this.speed = speed;
        this.percent = percent;
        this.rain = rain;
        this.cloudy = cloudy;
        this.sunny = sunny;
    }

    String getCity() {return city;}
    int getSpeed() {return speed;}
    int getPercent() {return percent;}
    boolean getRain() {return rain;}
    boolean getCloudy() {return cloudy;}
    boolean getSunny() {return sunny;}

    void setCity(String city) {this.city = city;}
    void setSpeed(int speed) {this.speed = speed;}
    void setPercent(int percent) {this.percent = percent;}
    void setRain(boolean rain) {this.rain = rain;}
    void setCloudy(boolean cloudy) {this.cloudy = cloudy;}
    void setSunny(boolean sunny) {this.sunny = sunny;}

    void printInfo() {
        System.out.print(city + " ");
        System.out.print(speed + " ");
        System.out.print(percent + " ");
        System.out.print(rain + " ");
        System.out.print(cloudy + " ");
        System.out.println(sunny);
    }

    boolean goOut () {return !rain;}
}
