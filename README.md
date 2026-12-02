# Code Challenges

[![connect](https://img.shields.io/static/v1?label=Contact&message=Lily&color=32698E)](https://github.com/Lilyheart)
[![license](https://img.shields.io/github/license/Lilyheart/codechallenges.svg?maxAge=2592000)](https://github.com/Lilyheart/codechallenges/blob/main/LICENSE)

This is a repository of solutions to various code challenges completed by Lily Romano.

Do not submit solutions as your own.

## Advent of Code

These are the Christmas challenges posted on [Advent of Code](https://adventofcode.com/).

### Advent of Code Progress

```
Status as of 2026/12/01

[2026]  2* / 24*
[2025] 24* / 24*
[2024]  8* / 50*
[2023]          
[2022] 16* / 50*
[2021]          
[2020]          
[2019]          
[2018]          
[2017]          
[2016]          
[2015] 18* / 50*
```

### Steps for each problem

#### Setup

- [ ] Run [setup_day.py](adventofcode/setup_day.py) and answer its prompts; Enter takes the default
	- **Year** defaults to the current year.
	- **Language** is not asked when the year's folder already has day files and instead uses whatever that year already has. A new year asks, defaulting to `java`; anything other than `java` or `python` stops the script.
	- **Day** defaults to today in December. In any other month there is no default, and a blank answer stops the script.
	- **Overwrite** is asked only when the day's file already exists, and defaults to no. Input files that already exist are kept either way.
- [ ] Open the new day file: `adventofcode/yYYYY/day_N.py` (a copy of `day_0.py`) or `adventofcode/yYYYY/DayN.java` (a copy of `Day0.java` with its package, class name, and puzzle link filled in)
- [ ] Paste the puzzle's example input into `adventofcode/yYYYY/input/N_test.txt`
- [ ] Paste the real puzzle input into `adventofcode/yYYYY/input/N.txt`

#### Finish

- [ ] Code until answers pass
	- Add answers as you uncover them
	- Comment and uncomment the different lines that run the `code` method as necessary
- [ ] Update README code block and status date
- [ ] Commit files `git commit -m "feat(adventofcode): ✨ Finish Advent of Code YYYY Day N"`
- [ ] If desired, have an AI agent review the solution for whichever qualities matter this time (maintainability, fewer hacks, code quality, efficiency (time vs space))
- [ ] Commit any changes with `git commit -m "refactor(adventofcode): ♻️ Apply Claude Code AI review to Advent of Code YYYY Day N"`

## LeetCode

These are challenges posted by [LeetCode](https://leetcode.com/explore/).

While solutions may not be the absolute best in regards to performance, some attempts are made to be efficient.

## Project Euler

![Lily's status on the Project Euler site](https://projecteuler.net/profile/Lilyheart.png)

This folder is related to solutions for [Project Euler](https://projecteuler.net/about).

Performance is of minimal concern while completing these challenges (has to pass FreeCodeCamp's tests).

### Euler 100 Progress

![Progress](https://geps.dev/progress/34?barcolor=32698E)

### Steps for each problem

#### Setup

- [ ] In the applicable language folder, copy the `000` template
	- Put it in the `solutionsXXX-YYY` folder whose range covers the problem (25 problems per folder)
	- Replace `000` in its name with `NNN`
- [ ] Find problem on [Project Euler](https://projecteuler.net/archives)
- [ ] Add description to new file
- [ ] Find problem on [FreeCodeCamp](https://www.freecodecamp.org/learn/project-euler/)
- [ ] Add template code to new file
- [ ] Convert FreeCodeCamp's tests into tests in the new file
- [ ] Commit skeleton files `git commit -m "test(projecteuler): ✅ Add test code for Project Euler NNN"`

#### Finish

- [ ] Code until tests pass
- [ ] Update README progress bar
- [ ] Commit files `git commit -m "feat(projecteuler): ✨ Finish Project Euler NNN"`
