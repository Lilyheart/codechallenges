import os
import re
import numpy as np

os.chdir(os.path.dirname(os.path.abspath(__file__)))

DAY = int(re.search(r"day_(\d+)\.py", os.path.basename(__file__)).group(1))

answers = {
    "test": {
        "1": 2,
        "2": None
    },
    "actual": {
        "1": None,
        "2": None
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

def code(file):
    
    print(f"===== {file} =====")

    with open(os.path.join("input", file), "r", encoding="utf-8") as input_values:
        raw_data = [line.strip() for line in input_values.read().split("\n")]

    # debug(raw_data)
    
    shapes = []
    regions = []
    
    for d in raw_data:
        if not d:
            continue
        elif d[-1] == ":":
            shapes.append([])
        elif d[0] in "#.":
            shapes[-1].append(list(1 if x == "#" else 0 for x in list(d)))
        elif "x" in d:
            size, indexes = d.split(":")
            x, y = map(int, size.split("x"))
            regions.append((np.zeros((x, y)), list(map(int, indexes.split()))))
    
    shape_sizes = []
    for i, shape in enumerate(shapes):
        shape_sizes.append(np.sum(shape))
        rotated = [np.array(shape)]
        rotated.append(np.rot90(shape, 1))
        rotated.append(np.rot90(shape, 2))
        rotated.append(np.rot90(shape, 3))
        shapes[i] = np.unique(rotated, axis=0)
        
    # max_sum = 0
    # for r in regions:
    #     max_sum = max(max_sum, max(r[1]))
    # debug(max_sum)
        
    # debug(shapes)
    # debug(regions)
    
    count = 0
          
    for region, package_counts in regions:
        region_height = len(region)
        region_width = len(region[0])
        
        region_size = region_height * region_width
        total_packages_area = np.dot(shape_sizes, package_counts)
        
        if total_packages_area > region_size:
            continue
        elif sum(package_counts) <= (region_height // 3) * (region_width // 3):
            count +=1
        else:
            # debug(f"need to solve ")
            count += 0
            
    testStar(file, "1", count)
    testStar(file, "2", None)
 
code(f"{DAY}_test.txt")
code(f"{DAY}.txt")