#include<iostream>
using namespace std;
int main()
{
	int arr[3][3];
	cout<<"Enter 9 elements of a 2D array: "<<endl;
	for(int i=0;i<3;i++)
	{
		for(int j=0;j<3;j++)
		{
			cin>>arr[i][j];
		}
	}
	int largest=0;
	int index_i;
	int index_j;
		for(int i=0;i<3;i++)
	{
		for(int j=0;j<3;j++)
		{
			if(arr[i][j]>largest)
			{
				largest=arr[i][j];
				index_i=i;
				index_j=j;
			}
		}
	}
	cout<<"Largest Number in the Index is: "<<largest<<endl;
	cout<<"Index of Coloum :"<<index_i<<" Index of Row :"<<index_j;
}
