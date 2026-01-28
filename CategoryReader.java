package pagerank;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class CategoryReader {
	public static Map<Long, Long> readCategoryTree(String filename) throws IOException {
        Map<Long, Long> itemToParent = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            br.readLine(); // skip header

            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");

                // skip empty or malformed lines
                if (p.length < 2) continue;

                long itemId = Long.parseLong(p[0]);
                long parentId = Long.parseLong(p[1]);

                itemToParent.put(itemId, parentId);
            }
        }
        return itemToParent;
    }

}
