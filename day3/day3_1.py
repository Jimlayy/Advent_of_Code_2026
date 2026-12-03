def find_squares_down_right(forest, start_x, start_y):
    count = 0
    x_with_trees = []
    y_with_trees = []
    for x in range(start_x + 1, len(forest)):
        if forest[x][start_y] == '#':
            x_with_trees.append(x)
    for y in range(start_y + 1, len(forest[0])):
        if forest[start_x][y] == '#':
            y_with_trees.append(y)
    print(x_with_trees)
    print(y_with_trees)

    for x_tree in x_with_trees:
        for y_tree in y_with_trees:
            if forest[x_tree][y_tree] == '#' and x_tree - start_x == y_tree - start_y:
                count += 1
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
                square_count += find_squares_down_right(forest, x, y)
    print(square_count)


#forest = [['#']*5]*5
#print(forest)
#
#square_count = 0
#for x in range(len(forest)):
#    for y in range(len(forest[x])):
#        if forest[x][y] == '#':
#            print(x, y)
#            square_count += find_squares_down_right(forest, x, y)
#print(square_count)