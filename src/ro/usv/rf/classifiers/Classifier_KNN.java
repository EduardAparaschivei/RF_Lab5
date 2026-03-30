package ro.usv.rf.classifiers;

import ro.usv.rf.utils.DataUtils;
import ro.usv.rf.utils.DistanceUtils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class Classifier_KNN extends AbstractClassifier {
	

	int k;
	private boolean debug = true;
	
	public Classifier_KNN(int k) {
		super();
		this.k = k;
	}




	@Override
	public void training() {
		if(M==0)
			throw new RuntimeException("train(): No supervised learning set provided (M=0)");
		// all rest were done in super.train(X,F,iClass)
	}

	//TODO: implement predict method
	@Override
	public int predict(double[] z) {
		//d.calculateDistance(z, X[0]);
		double[] distances = new double[X.length];
		for(int i=0;i<X.length;i++){
			distances[i] = DistanceUtils.distEuclid(X[i],z);
		}

		double[][] orderedElements = new double[X.length][3];

		for(int i=0;i<distances.length;i++){
			orderedElements[i][0]= distances[i];
			orderedElements[i][1]= iClass[i];
			orderedElements[i][2]= i;
		}

		Arrays.sort(orderedElements, Comparator.comparing(o->o[0]));

		int classDomiannce[] = new int[M+1];

		for(int i=0;i<k;i++){
			classDomiannce[(int) orderedElements[i][1]]++;
		}
		System.out.println(Arrays.toString(classDomiannce));
		int dominantClass = -1;
		int index = -1;
		for(int i=0;i<classDomiannce.length;i++){
			if(dominantClass < classDomiannce[i]){
				dominantClass = classDomiannce[i];
				index = i;
			}
		}


		return index; // :-) (to be replaced!)
		
	}
		
		

	
    static public void classifyAndDisplayResult(AbstractClassifier classifier, String[] classNames, double[][] testSet) {
    	System.out.println("\nPatterns class:"+ Arrays.deepToString(testSet) + ":");
    	Arrays.stream(classifier.predict(testSet))
    	.mapToObj(k-> (classNames==null ? k :classNames[k]) +" ")
        .forEach(System.out::print);
    }

    public void setDebug(boolean debug) {
		this.debug = debug;
	}

    

}
