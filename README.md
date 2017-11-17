# Dijkstra’s algorithm in Java

Find the shortest distance from one source to every vertex in a directed graph with nonnegative integer weights. Each edge is a triple `[from, to, weight]` with valid zero-based vertex IDs. Add both directions to represent an undirected edge. The result uses long distances and marks unreachable vertices with `Long.MAX_VALUE`.

## How the search works

The priority queue removes the smallest tentative distance first. In the example, the direct edge from 0 to 1 costs 7. Visiting vertex 2 at distance 2 reveals a cheaper route to 1 with total cost 3. The algorithm enqueues the improved distance and skips the old entry for 7 when it comes out of the queue.

With nonnegative weights, extending a path cannot lower its cost. Once the smallest current distance comes out of the queue, a route through another unsettled vertex cannot improve it. Zero-weight and parallel edges are supported.

## Big O complexity

For V vertices and E directed edges, worst-case time is **O(V + E log(E + 2))** and auxiliary space is **O(V + E)**, including the adjacency lists and priority queue. Building the lists takes O(V + E). Each successful improvement adds a queue entry, so this implementation can hold O(E + 1) entries, including stale ones. The returned distance array uses O(V) space.

## Run

```sh
javac Dijkstra.java
java Dijkstra
```

Expected output (vertex → distance from source 0)

```text
0 -> 0
1 -> 3
2 -> 2
3 -> 6
4 -> unreachable
```
