package ro.usv.rf.utils;

public class KDNode {
    double[] point;
    int iClass;
    int axis; // in KDTree each level is on an axis
    KDNode left;
    KDNode right;

    public KDNode(double[] point, int iClass, int axis) {
        this.point = point;
        this.iClass = iClass;
        this.axis = axis;
    }
}
