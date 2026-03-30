package ro.usv.rf.classifiers;

import java.util.Arrays;

public class Classifier_1NN extends AbstractClassifier {
	

	private boolean debug = true;


	@Override
	public void training() {
		if(M==0)
			throw new RuntimeException("train(): No supervised learning set provided (M=0)");

		// all rest were done in super.train(X,F,iClass)
	}

	public int[] predict ( double[][] testSet) {

		int[] iClassCalculated = new int[n];

		return iClassCalculated;
	}
	
	// predict used obly for self test
	private int predict(int iz) {
		return 1;
	}
	
	//TODO: implement predict method
	@Override
	public int predict(double[] z) {

	    return 1;
	}
	
    static public void classifyAndDisplayResult(AbstractClassifier classifier, String[] classNames, double[][] testSet) {
    	System.out.println("\nPatterns class:"+ Arrays.deepToString(testSet) + ":");
    	Arrays.stream(classifier.predict(testSet))                 //IntStream
    	.mapToObj(k-> (classNames==null ? k :classNames[k]) +" ")  //Stream<String>
        .forEach(System.out::print);
    }

       public void setDebug(boolean debug) {
		this.debug = debug;
	}


}
