try:
    with open('github/Advent_of_Code_2026/day1.txt', 'r') as f:
        lines = f.readlines()
        results = {}
        for line in lines:
            if results.get(line) == None:
                results[line] = 1
            else:
                results[line] += 1
        key1, max1 = max(results.items(), key=lambda x: x[1])
        results.pop(key1)
        key2, max2 = max(results.items(), key=lambda x: x[1])
        results.pop(key2)
        key3, max3 = max(results.items(), key=lambda x: x[1])
        print(int(key1)*int(key2)*int(key3))
except FileNotFoundError:
    print("Error: day1.txt not found")