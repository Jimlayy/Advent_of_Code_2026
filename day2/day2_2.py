try:
    with open('github/Advent_of_Code_2026/day2/day2.txt', 'r') as f:
        program = f.read()
        color_num_dict = {'r': 0, 'o': 1, 'y': 2, 'g': 3, 'b': 4, 'v': 5}
        wanted_order_dict = {'r': 0, 'v': 1, 'b': 2, 'g': 3, 'y': 4, 'o': 5}
        program = sorted(program, key=lambda x: wanted_order_dict.get(x))
        current_color_num = 0
        total_distance = 0
        for char in program:
            next_color_num = color_num_dict.get(char)
            if next_color_num > current_color_num:
                total_distance += next_color_num - current_color_num
            else:
                total_distance += 6 - (current_color_num - next_color_num)
            current_color_num = next_color_num
        print(total_distance)

except FileNotFoundError:
    print("Error: day1.txt not found")