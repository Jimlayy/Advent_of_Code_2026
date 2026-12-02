try:
    with open('github/Advent_of_Code_2026/day1/day1.txt', 'r') as f:
        lines = f.readlines()
        results = {}
        for line in lines:
            if results.get(int(line)) == None:
                results[int(line)] = 1
            else:
                results[int(line)] += 1
        key1, min1 = min(results.items(), key=lambda x: x[1])
        results.pop(key1)
        key2, min2 = min(results.items(), key=lambda x: x[1])
        results.pop(key2)
        key3, min3 = min(results.items(), key=lambda x: x[1])
        print(min1, min2, min3)
        print(key1*key2*key3)
except FileNotFoundError:
    print("Error: day1.txt not found")