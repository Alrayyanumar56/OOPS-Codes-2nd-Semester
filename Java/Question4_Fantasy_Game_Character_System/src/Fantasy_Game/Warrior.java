package Fantasy_Game;

public class Warrior extends Character {
	String weapon;
	Warrior(String n,Double h,Double a,Double d,String w){
	super(n,h,a,d);
	weapon=w;
	}
	void display()
	{
		super.display();
		System.out.println("\nWeapon: "+weapon);
	}
	void attack(Character target)
	{
		double damage = attackPower - target.defensePower;
		damage = damage > 0 ? damage : 0;
		target.Health -= damage;
        System.out.println(Name + " swings their sword, dealing " + damage + " physical damage.");
	}
}
