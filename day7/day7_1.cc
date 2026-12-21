#include <iostream>
#include <fstream>
#include <string>
#include <vector>
#include <unordered_map>
#include <tuple>

using namespace std;

tuple<string, string> find_coords_recursive(unordered_map<string, vector<string>> dict, string key);

int main() {
    unordered_map<string, vector<string>> dict;
    string line = "";
    ifstream inputFile("day7.txt");

    while (getline(inputFile, line)) {
        string key = "";

        for (int i = 0; i < line.length(); i++) {
            char c = line[i];
            if (c == ' ') {
                break;
            }
            key += c;
        }

        string x = "";
        string y = "";
        string z = "";
        vector<string> value;

        if (line.find("at") != string::npos) {
            z = "at";
            bool x_done = false;
            for (int i = line.find("at") + 3; i < line.length(); i++) {
                if (line[i] == ',') {
                    x_done = true;
                } else if (x_done) {
                    y += line[i];
                } else {
                    x += line[i];
                }
            }
            value.push_back(x);
            value.push_back(y);
            value.push_back(z);
            dict.insert_or_assign(key, value);
        } else if (line.find("between") != string::npos) {
            z = "between";
            bool x_done = false;
            for (int i = line.find("between") + 8; i < line.length(); i++) {
                if (line[i] == ' ') {
                    x_done = true;
                    i += 4;
                } else if (x_done) {
                    y += line[i];
                } else {
                    x += line[i];
                }
            }
            value.push_back(x);
            value.push_back(y);
            value.push_back(z);
            dict.insert_or_assign(key,  value);
        } else {
            bool x_done = false;
            for (int i = line.find("is") + 3; i < line.length(); i++) {
                if (line[i] == ' ') {
                    break;
                } else if (line[i] == ',') {
                    x_done = true;
                } else if (x_done) {
                    y += line[i];
                } else {
                    x += line[i];
                }
            }
            for (int i = line.find("from") + 5; i < line.length(); i++) {
                z += line[i];
            }
            value.push_back(x);
            value.push_back(y);
            value.push_back(z);
            dict.insert_or_assign(key, value);
        }
    }

    tuple<string, string> res;
    res = find_coords_recursive(dict, "SHOVEL");
    cout << "x: " << get<0>(res) << ", y: " << get<1>(res);
}

tuple<string, string> find_coords_recursive(unordered_map<string, vector<string>> dict, string key) {
    if (dict[key][2] == "at") {
        tuple<string, string> ret;
        get<0>(ret) = dict[key][0];
        get<1>(ret) = dict[key][1];
        return ret;
    } else if (dict[key][2] == "between") {
        tuple<string, string> first;
        tuple<string, string> second;
        first = find_coords_recursive(dict, dict[key][0]);
        second = find_coords_recursive(dict, dict[key][1]);

        tuple<string, string> ret;
        get<0>(ret) = to_string((stoi(get<0>(first)) + stoi(get<0>(second))) / 2);
        get<1>(ret) = to_string((stoi(get<1>(first)) + stoi(get<1>(second))) / 2);
        return ret;
    } else {
        tuple<string, string> ret;
        char op_x = dict[key][0][0];
        char op_y = dict[key][1][0];
        if (op_x == '+') {
            get<0>(ret) = to_string(stoi(get<0>(find_coords_recursive(dict, dict[key][2]))) + stoi(dict[key][0].substr(1)));
        } else {
            get<0>(ret) = to_string(stoi(get<0>(find_coords_recursive(dict, dict[key][2]))) - stoi(dict[key][0].substr(1)));
        }
        if (op_y == '+') {
            get<1>(ret) = to_string(stoi(get<1>(find_coords_recursive(dict, dict[key][2]))) + stoi(dict[key][1].substr(1)));
        } else {
            get<1>(ret) = to_string(stoi(get<1>(find_coords_recursive(dict, dict[key][2]))) - stoi(dict[key][1].substr(1)));
        }
        return ret;
    }
}