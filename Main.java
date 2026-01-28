package pagerank;

import java.util.List;
import java.util.Map;
 
public class Main {
	public static void main(String[] args) throws Exception {

        Map<Long, List<Event>> userEvents = EventsReader.readEvents("events.csv");

        List<List<Long>> sessions = SessionBuild.buildSessions(userEvents);

        Map<Long, Map<Long, Integer>> transitions =
                TransitionMatrixBuild.buildTransitions(sessions);

        Map<Long, Map<Long, Double>> probMatrix =
                ProbabilityMatrixBuild.normalize(transitions);

        Map<Long, Double> ranks = PageRank.compute(probMatrix, 30, 0.85);


     // read category tree
     Map<Long, Long> itemToParent = CategoryReader.readCategoryTree("category_tree.csv");

     // print top 100 items with parent
     ranks.entrySet().stream()
             .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
             .limit(100)
             .forEach(entry -> {
                 long itemId = entry.getKey();
                 double score = entry.getValue();
                 Long parentId = itemToParent.get(itemId); 
                 if(parentId != null)
                 System.out.println(itemId + "," + parentId + "," + score);
                 else
                	 System.out.println(itemId + "," + score);
             });
    }

}
