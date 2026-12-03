def find_squaresbelow_with_rotated(forest, start_x, start_y):
    count = 0
    x_and_offset_with_trees = []
    y_and_offset_with_trees = []
    for offset in range(0, start_y + 1):
        x_offset_trees = []
        for x in range(start_x + 1, len(forest)):
            if forest[x][start_y - offset] == '#':
                x_offset_trees.append(x)
        x_and_offset_with_trees.append(x_offset_trees)
    for offset in range(0, len(forest) - start_x):
        y_offset_trees = []
        for y in range(start_y + 1, len(forest[0])):
            if forest[start_x + offset][y] == '#':
                y_offset_trees.append(y)
        y_and_offset_with_trees.append(y_offset_trees)

    for offset in range(min(len(x_and_offset_with_trees), len(y_and_offset_with_trees))):
        for x_and_left_tree in x_and_offset_with_trees[offset]:
            for y_and_down_tree in y_and_offset_with_trees[offset]:
                try:
                    if forest[x_and_left_tree + offset][y_and_down_tree - offset] == '#' and x_and_left_tree - start_x == y_and_down_tree - start_y:
                        count += 1
                except IndexError:
                    print('Index out of bounds')
    print(count)
    return count

with open('github/Advent_of_Code_2026/day3/day3.txt', 'r') as f:
    forest = []
    for line in f.readlines():
        row = []
        for char in line:
            if char == '\n':
                continue
            row += char
        forest.append(row)
    print(forest)

    square_count = 0
    for x in range(len(forest)):
        for y in range(len(forest[x])):
            if forest[x][y] == '#':
                print(x, y)
                square_count += find_squaresbelow_with_rotated(forest, x, y)
    print(square_count)


#forest = [['#']*7]*7
#print(forest)
#
#square_count = 0
#for x in range(len(forest)):
#    for y in range(len(forest[x])):
#        if forest[x][y] == '#':
#            print(x, y)
#            square_count += find_squaresbelow_with_rotated(forest, x, y)
#print(square_count)