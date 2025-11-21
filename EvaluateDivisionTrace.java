import java.util.*;
            import java.util.*;

            public class EvaluateDivisionTrace {

                // Function to evaluate queries
                public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
                    Map<String, Map<String, Double>> graph = new HashMap<>();
                    for (int i = 0; i < equations.size(); i++) {
                        String a = equations.get(i).get(0);
                        String b = equations.get(i).get(1);
                        double val = values[i];

                        graph.computeIfAbsent(a, x -> new HashMap<>()).put(b, val);
                        graph.computeIfAbsent(b, x -> new HashMap<>()).put(a, 1.0 / val);
                    }

                    // ----------------------------
                    // Print Graph Structure
                    // ----------------------------
                    System.out.println("\n=== GRAPH STRUCTURE ===");
                    for (String key : graph.keySet()) {
                        System.out.print(key + " -> {");
                        Map<String, Double> map = graph.get(key);
                        boolean first = true;
                        for (String nei : map.keySet()) {
                            if (!first) System.out.print(", ");
                            System.out.print(nei + "=" + map.get(nei));
                            first = false;
                        }
                        System.out.println("}");
                    }

                    double[] result = new double[queries.size()];
                    // ----------------------------
                    // Step 2: Process each query
                    // ----------------------------
                    for (int i = 0; i < queries.size(); i++) {
                        String start = queries.get(i).get(0);
                        String end = queries.get(i).get(1);
                        System.out.println("\n=== Query " + (i + 1) + ": " + start + " / " + end + " ===");
                        if (!graph.containsKey(start) || !graph.containsKey(end)) {
                            System.out.println("? Node missing -> Result = -1.0");
                            result[i] = -1.0;
                            continue;
                        }
                        Set<String> visited = new HashSet<>();
                        List<String> path = new ArrayList<>();
                        double ans = dfs(start, end, graph, visited, 1.0, path);
                        System.out.println("? Final Result: " + ans);
                        result[i] = ans;
                    }
                    return result;
                }

                private double dfs(String src, String dst, Map<String, Map<String, Double>> graph, Set<String> visited, double product, List<String> path) {
                    visited.add(src);
                    path.add(src);
                    if (src.equals(dst)) {
                        System.out.println("? Reached " + dst + " | Path: " + path + " | Product = " + product);
                        return product;
                    }

                    for (String nei : graph.get(src).keySet()) {
                        if (!visited.contains(nei)) {
                            System.out.println("? Traversing " + src + " -> " + nei + " (" + product + ")");
                            double result = dfs(nei, dst, graph, visited, product * graph.get(src).get(nei), path);
                            if (result != -1.0) {
                                return result;
                            }
                        }
                    }
                    path.remove(path.size() - 1);
                    return -1.0;
                }

                public static void main(String[] args) {
                    EvaluateDivisionTrace obj = new EvaluateDivisionTrace();
                    List<List<String>> equations = Arrays.asList(
                            Arrays.asList("a", "b"),
                            Arrays.asList("b", "c"),
                            Arrays.asList("c", "d")
                    );
                    double[] values = {2.0, 3.0, 4.0};
                    List<List<String>> queries = Arrays.asList(
                            Arrays.asList("a", "c"),
                            Arrays.asList("b", "a"),
                            Arrays.asList("a", "d")
                    );
                    double[] res = obj.calcEquation(equations, values, queries);
                    System.out.println("\nResults: " + Arrays.toString(res));
                }
            }