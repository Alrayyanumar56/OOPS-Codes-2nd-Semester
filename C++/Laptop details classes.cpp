#include<iostream>
#include<string>
using namespace std;

class laptop{
	string brand;
	string model;
	int serial;
	string color;
	float price;
	float processor_speed;
	int RAM;
	public:
	
	void input()
	{
		cout<<"Enter Laptop's Brand, Model, Serial N.o, Color, Price, Processor Speed and RAM Respectively: "<<endl;
		cin>>brand>>model>>serial;
		cin.ignore();
		cin>>color>>price>>processor_speed>>RAM;
	}
	void Display()
	{
		cout<<"The Deatails of the Laptop are: "<<endl;
		cout<<brand<<endl<<model<<endl<<serial<<endl<<color<<endl<<price<<endl<<processor_speed<<endl<<RAM<<endl;
	}
};
int main()
{
	int n;
	cout<<"Enter the number of laptop for which you want to store the details: ";
	cin>>n;
	laptop lap[n];
	for(int i=0;i<n;i++)
	{
	cout<<"For Laptop Number: "<<i+1<<endl;
	    lap[i].input();
    }
	for(int i=0;i<n;i++)
	{
		lap[i].Display();
	}
}
