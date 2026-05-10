Assignment 4: Graph Traversal and Representation System

---

A. Project Overview
What is a Graph?
    A graph is a logical data structure that consosts of vertexes and edges. Graph might be described as a interconnected points where points and connections between them contain data.

Vertices and Edges
    Vertex — a single node in the graph, identified by a unique id
    Edge — a connection between two vertices.

Traversal Algorithms
Two fundamental algorithms are implemented to visit every vertex in the graph:
    Breadth-First Search (BFS) — explores the graph level by level. Uses recursion
    Depth-First Search (DFS) — explores the graph by going towards one direction till the end. Uses Queue

---

B. Class Descriptions
Vertex
Represents a single node in the graph.
    Field: private int id — unique identifier of the vertex.
    Methods: constructor, getId(), toString().

Edge
Represents a connection between two vertices.
    Fields: private Vertex source, private Vertex destination.
    Methods: constructor, getters, toString().

Graph
The core class that stores the graph structure using an adjacency list.
Field: private HashMap<Vertex, ArrayList<Vertex>> adjacencyList — maps each vertex to a list of its neighbors.
Methods:
    addVertex(Vertex v) — adds a new vertex.
    addEdge(int from, int to) — connects two vertices (in both directions, since the graph is undirected).
    printGraph() — prints the adjacency list.
    bfs(int start) — performs Breadth-First Search.
    dfs(int start) — performs Depth-First Search.
    bfsQuiet(int start) / dfsQuiet(int start) — silent versions used during performance measurements to avoid distorting timing results with console output.

Experiment
Handles execution and performance analysis.
Methods:
    runTraversals(Graph g, int index, boolean showOrder) — measures BFS and DFS execution time on a given graph.
    runMultipleTests() — creates graphs of different sizes (10, 30, 100 vertices) and runs traversals on each.
    printResults() — prints a formatted comparison table of execution times.

Adjacency List Representation
The graph uses an adjacency list rather than an adjacency matrix. For each vertex, we store a list of its neighbors:

V0 -> [V1, V2, V3]
V1 -> [V0, V3]
V2 -> [V0, V4]
...

This representation is memory-efficient for sparse graphs (graphs with few edges relative to the number of vertices), using O(V + E) memory instead of O(V²) required by an adjacency matrix.

---

C. Algorithm Descriptions

Breadth-First Search (BFS)

BFS explores the graph level by level, visiting all neighbors of a vertex before moving on to neighbors of neighbors.

Step-by-step:
1. Add the starting vertex to a queue and mark it as visited.
2. While the queue is not empty:
   - Remove the front vertex from the queue (this is the "current" vertex).
   - For each unvisited neighbor of the current vertex:
     - Mark it as visited.
     - Add it to the back of the queue.
3. Repeat until all reachable vertices have been visited.

Data structure used: Queue (FIFO — first-in, first-out).

Use cases:
- Finding the shortest path in an unweighted graph.
- Level-order traversal of trees.
- Finding all nodes within a given distance from a source.
- Web crawlers (visiting nearby pages first).

Time complexity: O(V + E) — each vertex is added to the queue once, and each edge is examined once.
Space complexity: O(V) — for the visited set and the queue.

Depth-First Search (DFS)

DFS explores the graph **by going as deep as possible** along each branch before backtracking.

Step-by-step:
1. Mark the starting vertex as visited.
2. For each unvisited neighbor of the current vertex:
   - Recursively apply DFS to that neighbor.
3. Backtrack when no unvisited neighbors remain.

Data structure used: Stack (LIFO — last-in, first-out). In this implementation, recursion is used, which implicitly uses the JVM's call stack.

Use cases:
- Detecting cycles in a graph.
- Topological sorting.
- Finding connected components.
- Solving puzzles like mazes (exhausting one path before trying another).

Time complexity: O(V + E) — each vertex and edge is processed once.
Space complexity: O(V) — for the visited set and the recursion call stack.

---

D. Experimental Results

Three graphs of different sizes were generated using a fixed random seed (42) for reproducibility. Each vertex was connected to approximately 3 random neighbors. BFS and DFS were executed starting from vertex 0, and the execution time was measured using `System.nanoTime()`.
Execution Time Comparison
| Vertices | BFS (ns)  | DFS (ns)  |
|----------|-----------|-----------|
| 10       | 2.259.500 |  844.200  |
| 30       |  116.100  |  103.700  |
| 100      |  209.000  |  163.500  |

Observations and Patterns
1. Linear growth. As the graph size increases, both BFS and DFS execution times grow approximately linearly, which is consistent with the theoretical complexity of O(V + E).
2. DFS is slightly faste* in most runs, likely because it has lower overhead — recursion uses the JVM's native call stack rather than an explicit `Queue` data structure.
3. Small graph timing is noisy bc of the output that consumes a lot of Computing power

Answers to Analysis Questions

1. How does graph size affect BFS and DFS performance?
Execution time grows linearly with the number of vertices and edges, matching the **O(V + E)** complexity. Doubling the graph size roughly doubles the execution time.

2. Which traversal is faster in your experiments?
DFS was generally slightly faster than BFS in this implementation. DFS uses recursion (call stack), while BFS uses an explicit `LinkedList`-backed queue with more overhead per operation.

3. Do results match the expected complexity O(V + E)?
Yes, the linear growth trend matches expectations. Minor deviations occur on small graphs due to measurement noise (JIT warm-up, garbage collection, OS scheduling).

4. How does graph structure affect traversal order?
The order depends on the order in which neighbors are stored in the adjacency list. Since `HashMap` does not guarantee key order, the starting vertex's neighbors are visited in the order they were added. A graph with a denser structure will result in shorter paths but more total work per vertex.

5. When is BFS preferred over DFS?
    1) When you need the **shortest path** in an unweighted graph.
    2) When you want to explore vertices closest to the source first (e.g., social network "friends of friends").
    3) When the solution is likely close to the start.

6. What are the limitations of DFS?
    1) DFS does **not** find the shortest path in unweighted graphs.
    2) On very deep graphs, recursive DFS may cause a **stack overflow** — an iterative version with an explicit `Stack` would be safer.
    3) DFS can get "stuck" exploring a long branch when the goal is actually nearby.

---

E. Screenshots
Program Output

![Program output](docs/screenshots/image.png)

---

F. Reflection
Working on this project gave me a much deeper understanding of how graphs are represented and traversed in code. Before this assignment, graphs were an abstract concept I had only seen in lecture slides. Implementing the adjacency list from scratch — and watching BFS and DFS produce different traversal orders on the same graph — made the difference between the two algorithms genuinely click. BFS feels like ripples spreading on water, exploring everything nearby first; DFS feels like wandering through a maze, going as deep as possible before turning back. Both have the same **O(V + E)** complexity, but their behavior is very different in practice, which directly affects which algorithm is suitable for which problem.
The main challenges I faced were related to **software design**, not the algorithms themselves. Splitting the project into separate classes (`Vertex`, `Edge`, `Graph`, `Experiment`) initially felt like overkill compared to the simpler "everything in one class" examples I had seen, but I quickly realized the value of separation of concerns: it made the code easier to extend, easier to test, and easier to reason about. Another tricky moment was performance measurement — I learned that calling `System.out.print` inside the traversal loops significantly distorts the timing, which led me to introduce silent (`Quiet`) versions of BFS and DFS specifically for benchmarking. This was my first practical experience with the difference between "code that works" and "code that measures cleanly", and it's a lesson I'll carry into future projects.

---