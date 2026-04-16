import java.util.*;

/**
 * This class performs the K-Means algorithm.  It also stores the centre (or centroids) of 
 * the clusters
 *
 * @author Shael Kumar
 * @version 2025.10.28.10.56
 */
public class KMeansClassifier {

    private ColourPalette unlabelledData;
    private ArrayList<Centroid> centroids;
    
    
    /**
     * Constructor for objects of class KMeansClassifier
     */
    public KMeansClassifier(String fileName) {
        ColourFileReader cfr = new ColourFileReader();
        unlabelledData = cfr.loadColours(fileName);
        
        centroids = new ArrayList<Centroid>();
        Centroid centroid = new Centroid(0, 0, 0, 0);
        centroids.add(centroid);
    }


    /**
     * This method executes the K-Means algorithm.  The parameter k is the number of clusters to use.
     * Cluster centers are stored in Centroids (in an ArrayList)
     */
    public void run(int k) {
        centroids = new ArrayList<>();
        ArrayList<Colour> cls = new ArrayList<>(unlabelledData.random(k));
        
        for(int j = 0; j < cls.size(); j++) {
            centroids.add(new Centroid(j, cls.get(j).getR(), cls.get(j).getG(), cls.get(j).getB()));
        }
        
        boolean hasConverged = false;
        Centroid bestCentroid = null;
        double bestDistance = -1;
        
        while(hasConverged = false){
            hasConverged = true;
            
            for(int ind = 0; ind < unlabelledData.getSize(); ind++){
                bestCentroid = centroids.get(0);
                bestDistance = bestCentroid.distance(unlabelledData.get(ind));
                
                for(Centroid cent : centroids){
                    double dist = cent.distance(unlabelledData.get(ind));
                    if(dist < bestDistance){
                        bestCentroid = cent;
                        bestDistance = dist;
                    }
                }
                
                if(unlabelledData.get(ind).getCluster() != bestCentroid.getId()){
                    hasConverged = false;
                }
                
                unlabelledData.get(ind).setCluster(bestCentroid.getId());
                bestCentroid.add(unlabelledData.get(ind).getR(), unlabelledData.get(ind).getG(), unlabelledData.get(ind).getB());
            }
            
            for(Centroid cen : centroids){
                cen.updateCentre();
                cen.reset();
            }

        }
    }
    
    
    /**
     * This method classifies a colour.  That is, it returns the centroid that is closest (in distance)
     * to the colour.
     */
    public Centroid classify(Colour colour) {
        if(centroids.size() == 1){   
            return centroids.get(0);
        }
        Centroid bestCentroid = centroids.get(0);
        double bestDistance = bestCentroid.distance(colour);
        for(Centroid cen : centroids){
            double dist = cen.distance(colour);
            
            if(dist < bestDistance){
                bestCentroid = cen;
                bestDistance = dist;
            }
        }
        return bestCentroid;
    }
}
