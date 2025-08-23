package Fantasy_Game;

public class Mage extends Character {
	String spell;
	Mage(String n,Double h,Double a,Double d,String s){
	super(n,h,a,d);
	spell=s;
	}
	void display()
	{
		super.display();
		System.out.println("\nWeapons: "+spell);
	}
	void attack(Character target) {
        double damage = attackPower - target.defensePower; 
        damage = damage > 0 ? damage : 0; 
        target.Health -= damage;
        System.out.println(Name + " casts a fireball, dealing " + damage + " magical damage.");
    }
}

