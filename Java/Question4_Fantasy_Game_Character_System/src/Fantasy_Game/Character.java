package Fantasy_Game;

public class Character {
String Name;
Double Health;
Double attackPower;
Double defensePower;

Character(String n,Double h,Double a,Double d)
{
	Name=n;
	Health=h;
	attackPower=a;
	defensePower=d;
}

void attack(Character target)
{
}
void display()
{
	System.out.println("\nCharacter Name: "+Name+"\nCharacter Health: "+Health+"\nCharacter Attack Power: "+attackPower+"\nCharacter Defense Power: "+defensePower);
}
}
