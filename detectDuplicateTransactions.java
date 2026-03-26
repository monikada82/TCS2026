package AssessmentQuestions;

import java.util.*;
public class detectDuplicateTransactions {
    public static void main(String a[]){
                Scanner sc = new Scanner(System.in);

                int n = sc.nextInt();
                sc.nextLine();

                Map<String, List<Integer>> map = new HashMap<>();

                // Step 1: Read input
                for (int i = 0; i < n; i++) {
                    String user = sc.next();
                    int amount = sc.nextInt();
                    int time = sc.nextInt();

                    String key = user + "_" + amount;

                    map.putIfAbsent(key, new ArrayList<>());
                    map.get(key).add(time);
                }

                int threshold = sc.nextInt();

                // Step 2: Process duplicates
                for (String key : map.keySet()) {
                    List<Integer> times = map.get(key);
                    Collections.sort(times);

                    for (int i = 1; i < times.size(); i++) {
                        if (times.get(i) - times.get(i - 1) <= threshold) {
                            System.out.println(key + " " + times.get(i));
                        }
                    }
                }

                sc.close();
            }
        }

        /*A transaction is considered duplicate if:

Same username
Same amount
Time difference ≤ threshold seconds
        5
alice 100 10
alice 100 15
alice 100 40
bob 200 20
bob 200 25
10*/
