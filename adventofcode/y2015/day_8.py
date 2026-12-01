import os
import re

os.chdir(os.path.dirname(os.path.abspath(__file__)))

DAY = int(re.search(r"day_(\d+)\.py", os.path.basename(__file__)).group(1))

answers = {
    "test": {
        "1": 12,
        "2": 19
    },
    "actual": {
        "1": 1333, # x < 4977
        "2": 2046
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
        
    literals = []
    memory = []
    encoded = []
    for row in raw_data:
        literals.append(len(row))
        row_trim = row[1:-1]
        row_trim = row_trim.replace("\\\\","X")
        row_trim = row_trim.replace("\\\"","Y")
        row_trim = re.sub(r"\\x[0-9a-fA-F]{2}","Z",row_trim)
        memory.append(len(row_trim))
        
        rowGrow = row.replace("\\","\\\\")
        rowGrow = rowGrow.replace("\"","\\\"")
        rowGrow = f"\"{rowGrow}\""
        encoded.append(len(rowGrow))
            
    testStar(file, "1", sum(literals) - sum(memory))
    testStar(file, "2", sum(encoded) - sum(literals))
 
code(f"{DAY}_test.txt")
code(f"{DAY}.txt")