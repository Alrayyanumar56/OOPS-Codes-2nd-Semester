#include <iostream>
#include <string>
using namespace std;
class Laptop {
    string brand;
    string model;
    int serial;
    string color;
    float price;
    float processor_speed;
    int RAM;

public:
    Laptop() {
        cout << "Enter Laptop's Brand, Model, Serial N.o, Color, Price, Processor Speed and RAM Respectively: " << endl;
        cin >> brand >> model >> serial;
        cin.ignore();
        cin >> color;
        cin.ignore();
        cin >> price >> processor_speed >> RAM;
    }
    Laptop(string b, string m, int s, string c, float p, float ps, int r) {
        brand = b;
        model = m;
        serial = s;
        color = c;
        price = p;
        processor_speed = ps;
        RAM = r;
    }
    void Display() {
        cout << "The Details of the Laptop are: " << endl;
        cout << "Brand: " << brand << endl;
        cout << "Model: " << model << endl;
        cout << "Serial Number: " << serial << endl;
        cout << "Color: " << color << endl;
        cout << "Price: " << price << endl;
        cout << "Processor Speed: " << processor_speed << " GHz" << endl;
        cout << "RAM: " << RAM << " GB" << endl;
    }
};
int main() {
    int n;
    cout << "Enter the number of laptops for which you want to store the details: ";
    cin >> n;
    Laptop lap[n];
    for (int i = 0; i < n; i++) {
        cout << "\nFor Laptop Number: " << i + 1 << endl;
    }
    cout << "\nDisplaying Laptop Details:\n";
    for (int i = 0; i < n; i++) {
        cout << "\nLaptop Number: " << i + 1 << endl;
        lap[i].Display();
    }
    cout << "\nLaptop created using Parameterized Constructor:\n";
    Laptop exampleLaptop("Dell", "XPS 15", 123456, "Silver", 1500.00, 3.5, 16);
    exampleLaptop.Display();
}

