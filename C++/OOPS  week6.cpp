#include<iostream>
#include<string>
using namespace std;
class bag{
	int price;
	string color;
	
	public:
		
	bag(int p, string c)
	{
		price=p;
		color=c;
	}
	
	bag(int p,bag(&b1))
	{
		price=p;
		color=b1.color;
	}
	
	void d()
	{
		cout<<"Price: "<<price<<endl<<"Color: "<<color<<endl;
	}
};
int main()
{
	bag b1(7,"red");
	bag b2(9,b1);
	b1.d();
	b2.d();
}
