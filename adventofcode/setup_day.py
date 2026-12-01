#!/usr/bin/env python3
"""
Script to set up a new Advent of Code day by copying the year's Python or Java template and creating the necessary input files.
"""

import os
import re
import shutil
from datetime import datetime

def detect_language(year_dir):
    # A year's language is whichever kind of day file it already has; None when it has neither
    if not os.path.isdir(year_dir):
        return None
    files = os.listdir(year_dir)
    if any(re.fullmatch(r"Day\d+\.java", f) for f in files):
        return "java"
    if any(re.fullmatch(r"day_\d+\.py", f) for f in files):
        return "python"
    return None

def write_day_file(language, template_file, day_file, year_folder, year, day):
    # A Java copy also gets its package line, its class renamed, and the puzzle link in place of the first javadoc
    if language == "python":
        shutil.copy2(template_file, day_file)
        return
    with open(template_file, "r", encoding="utf-8") as f:
        text = f.read()
    link = f"/**\n * https://adventofcode.com/{year}/day/{day}\n */"
    text = re.sub(r"/\*\*.*?\*/", lambda _: link, text, count=1, flags=re.DOTALL)
    text = re.sub(r"\bDay0\b", f"Day{day}", text)
    with open(day_file, "w", encoding="utf-8") as f:
        f.write(f"package {year_folder};\n\n{text}")

def setup_day():
    # Get current date
    now = datetime.now()
    current_year = now.year
    current_month = now.month
    current_day = now.day
    
    # Get year (default to current year)
    year_input = input(f"Enter year (default: {current_year}): ").strip()
    year = int(year_input) if year_input else current_year

    base_dir = os.path.dirname(os.path.abspath(__file__))
    year_folder = f"y{year}"
    year_dir = os.path.join(base_dir, year_folder)

    # Get language (from the year's existing day files, otherwise prompt)
    language = detect_language(year_dir)
    if language:
        print(f"  {year_folder} is {language}")
    else:
        language_input = input("Enter language, java or python (default: java): ").strip().lower()
        language = language_input or "java"
        if language not in ("java", "python"):
            print("Language must be java or python")
            return

    # Get day (default to current day if December, otherwise prompt)
    if current_month == 12:
        day_input = input(f"Enter day (default: {current_day}): ").strip()
        day = int(day_input) if day_input else current_day
    else:
        day_input = input("Enter day: ").strip()
        if not day_input:
            print("Day is required (not December)")
            return
        day = int(day_input)
    
    # Paths
    template_file = os.path.join(base_dir, "Day0.java" if language == "java" else "day_0.py")
    day_name = f"Day{day}.java" if language == "java" else f"day_{day}.py"
    day_file = os.path.join(year_dir, day_name)
    input_dir = os.path.join(year_dir, "input")
    test_file = os.path.join(input_dir, f"{day}_test.txt")
    actual_file = os.path.join(input_dir, f"{day}.txt")
    
    # Create year directory if it doesn't exist
    os.makedirs(year_dir, exist_ok=True)
    
    # Create input directory if it doesn't exist
    os.makedirs(input_dir, exist_ok=True)
    
    # Check if day file already exists and copy if needed
    if os.path.exists(day_file):
        response = input(f"{day_name} already exists. Overwrite? (y/N): ").strip().lower()
        if response == 'y':
            write_day_file(language, template_file, day_file, year_folder, year, day)
            print(f"✓ Overwritten {year_folder}/{day_name}")
        else:
            print(f"  Skipped {year_folder}/{day_name} (already exists)")
    else:
        # Copy template to day file
        write_day_file(language, template_file, day_file, year_folder, year, day)
        print(f"✓ Created {year_folder}/{day_name}")
    
    # Create input files if they don't exist
    if not os.path.exists(test_file):
        with open(test_file, 'w') as f:
            pass
        print(f"✓ Created {year_folder}/input/{day}_test.txt")
    else:
        print(f"  {year_folder}/input/{day}_test.txt already exists")
    
    if not os.path.exists(actual_file):
        with open(actual_file, 'w') as f:
            pass
        print(f"✓ Created {year_folder}/input/{day}.txt")
    else:
        print(f"  {year_folder}/input/{day}.txt already exists")
    
    print(f"\n✓ Setup complete for day {day}, year {year}!")

if __name__ == "__main__":
    setup_day()

