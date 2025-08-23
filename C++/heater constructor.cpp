#include<iostream>
#include<string>
using namespace std;
class heater{
	public:
	int temp;
	public:
		heater()
		{
			temp=25;
		}
		int warmer()
		{
			temp=temp+5;
			return temp;
		}
		int cooler()
		{
			temp=temp-5;
			return temp;
	}
};
int main()
{
	heater heat;
	int choice;
	cout<<"Default Temp is 25 Degree Celcious"<<endl;
	cout<<"Want to increase or Decrease temp by 5"<<endl;
	cout<<"1. Warmer"<<endl<<"2.Cooler"<<endl<<"Choose 1 or 2:"<<endl;
	cin>>choice;
	if(choice==1)
	{
		heat.warmer();
	}
	else if (choice==2)
	{
		heat.cooler();
	}
	cout<<"Temprature: "<<heat.temp<<endl;
}
