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
        cout << "\nEnter Laptop's Brand: ";
        cin.ignore();
        getline(cin, brand);

        cout << "Enter Model: ";
        getline(cin, model);

        cout << "Enter Serial Number: ";
        cin >> serial;
        cin.ignore();

        cout << "Enter Color: ";
        getline(cin, color);

        cout << "Enter Price: ";
        cin >> price;

        cout << "Enter Processor Speed (GHz): ";
        cin >> processor_speed;

        cout << "Enter RAM (GB): ";
        cin >> RAM;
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

    Laptop(string b, string m, float p, float ps) {
        brand = b;
        model = m;
        serial = 0;  
        color = "Unknown";  
        price = p;
        processor_speed = ps;
        RAM = 8;  
    }

    void Display() {
        cout << "\nLaptop Details:\n";
        cout << "Brand: " << brand << endl;
        cout << "Model: " << model << endl;
        cout << "Serial Number: " << serial << endl;
        cout << "Color: " << color << endl;
        cout << "Price: $" << price << endl;
        cout << "Processor Speed: " << processor_speed << " GHz" << endl;
        cout << "RAM: " << RAM << " GB" << endl;
    }
};

int main() {
    int n;
    cout << "Enter the number of laptops to store details: ";
    cin >> n;

    Laptop* laptops = new Laptop[n];  

    cout << "\nDisplaying Laptop Details:\n";
    for (int i = 0; i < n; i++) {
        cout << "\nLaptop Number: " << i + 1 << endl;
        laptops[i].Display();
    }

    Laptop customLaptop1("Dell", "XPS 15", 12345, "Silver", 1500, 3.2, 16);
    Laptop customLaptop2("HP", "Spectre x360", 1300, 2.8);  

    cout << "\nCustom Laptop 1 (Full Parameterized Constructor):";
    customLaptop1.Display();

    cout << "\nCustom Laptop 2 (Partial Parameterized Constructor):";
    customLaptop2.Display();

    delete[] laptops; 
    return 0;
}

