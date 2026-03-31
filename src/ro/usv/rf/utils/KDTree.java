package ro.usv.rf.utils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KDTree {
    private final KDNode root;//the search starts from here
    private final int dimensions;//number of features

    public KDTree(List<PointEntry> points) {
        if (points == null || points.isEmpty()) {
            throw new IllegalArgumentException("KDTree requires at least one point");
        }
        this.dimensions = points.getFirst().x.length;
        this.root = build(new ArrayList<>(points), 0);
    }

    private KDNode build(List<PointEntry> points, int depth) {
        if (points.isEmpty()) {
            return null;
        }

        int axis = depth % dimensions;
        points.sort(Comparator.comparingDouble(entry -> entry.x[axis]));
        int middle = points.size() / 2;

        PointEntry median = points.get(middle);
        KDNode node = new KDNode(median.x, median.iClass, axis);

        node.left = build(new ArrayList<>(points.subList(0, middle)), depth + 1);
        node.right = build(new ArrayList<>(points.subList(middle + 1, points.size())), depth + 1);
        return node;
    }

    public BestMatch nearest(double[] target) {
        if (target == null || target.length != dimensions) {
            throw new IllegalArgumentException("Target must have " + dimensions + " features");
        }

        BestMatch best = new BestMatch();
        nearest(root, target, best);
        return best;
    }

    private void nearest(KDNode node, double[] target, BestMatch best) {
        if (node == null) {
            return;
        }

        double distance = DistanceUtils.distEuclid(node.point, target);
        if (distance < best.distance) {
            best.distance = distance;
            best.iClass = node.iClass;
            best.point = node.point;
        }

        int axis = node.axis;
        KDNode nearChild;
        KDNode farChild;

        if (target[axis] < node.point[axis]) {
            nearChild = node.left;
            farChild = node.right;
        } else {
            nearChild = node.right;
            farChild = node.left;
        }

        nearest(nearChild, target, best);

        double planeDistance = Math.abs(target[axis] - node.point[axis]);
        if (planeDistance < best.distance) {
            nearest(farChild, target, best);
        }
    }
}
