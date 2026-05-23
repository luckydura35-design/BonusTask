Dijkstra Bonus Task

This is a bonus task where we implemented Dijkstra's algorithm to find the shortest path.

Changes in this project:

1. Edge class now has a weight field to store the cost of the connection.
2. Graph class list of neighbors now stores Edge objects instead of Vertex objects to keep the weights.
3. We added the dijkstra method to the Graph class to calculate the shortest path to all nodes.
4. Main class now has a demo that shows how the algorithm works on a weighted graph.