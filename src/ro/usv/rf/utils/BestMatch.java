package ro.usv.rf.utils;

public class BestMatch {
    double distance;
    int iClass;
    double[] point;

    public BestMatch() {
        this.distance = Double.MAX_VALUE;
        this.iClass = -1;
        this.point = null;
    }

    public double getDistance() {
        return distance;
    }

    public int getiClass() {
        return iClass;
    }

    public double[] getPoint() {
        return point;
    }
}
