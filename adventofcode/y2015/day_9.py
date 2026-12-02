import os
import re
from collections import OrderedDict, deque
from heapq import heapify, heappop, heappush

os.chdir(os.path.dirname(os.path.abspath(__file__)))

DAY = int(re.search(r"day_(\d+)\.py", os.path.basename(__file__)).group(1))

answers = {
    "test": {
        "1": 605,
        "2": 982
    },
    "actual": {
        "1": 141, # x > 64
        "2": 736
    }
}

def debug(string):
    print(string)
    pass

def testStar(file, star, answer):
    correctAnswer = answers["test" if "test" in file.split(".")[0] else "actual"][star]
    if correctAnswer == None:
        print(f"Star {star} = {answer} (unknown answer) ❔")
    else:
        print(f"Star {star} = {answer} (should be {correctAnswer}) {"🎄🎄🎄" if answer == correctAnswer else "❌"}")

class Graph:
    def __init__(self, graph: dict | None = None) -> None:
        self.graph = {} if graph is None else graph
    
    def add_edge(self, n1, n2, weight):
        if n1 not in self.graph:
            self.graph[n1] = {}
        if n2 not in self.graph:
            self.graph[n2] = {}
        self.graph[n1][n2] = int(weight)
        self.graph[n2][n1] = int(weight)
        
    def all_dists_from_rec(self, source: str, toVisit: list, results: list, accum = 0):
        if len(toVisit) == 0:
            results.append(accum)
            return
        for v in toVisit:
            self.all_dists_from_rec(v, [city for city in toVisit if city != v], results, accum + self.graph[source][v])
            
    def all_dists_from(self, source: str):
        results = []
        self.all_dists_from_rec(source, [city for city in self.get_nodes() if city !=source], results)
        return results
        
    def get_nodes(self):
        return sorted(self.graph)
        
    def __str__(self):
        return str(self.graph)

def code(file):
    
    print(f"===== {file} =====")

    with open(os.path.join("input", file), "r", encoding="utf-8") as input_values:
        raw_data = [line.strip().split(" ") for line in input_values.read().split("\n")]
    
    G = Graph()
    
    for row in raw_data:
        G.add_edge(row[0], row[2], row[4])
        
    shortest = float("inf")
    longest = -float("inf")
    
    cities = G.get_nodes()
    for c in cities:
        distances = G.all_dists_from(c)        
        shortest = min(shortest, min(distances))      
        longest = max(longest, max(distances))
        
    # debug(G.get_nodes())
    
    testStar(file, "1", shortest)
    testStar(file, "2", longest)
 
code(f"{DAY}_test.txt")
code(f"{DAY}.txt")