package Fantasy_Game;

public class Archers extends Character {
	String bowType;
	Archers(String n,Double h,Double a,Double d,String b){
		super(n,h,a,d);
		bowType=b;
		}
		void display()
		{
			super.display();
			System.out.println("\nWeapons: "+bowType);
		}
		void attack(Character target) {
	        double damage = attackPower - target.defensePower; // Damage reduced by target's defense
	        damage = damage > 0 ? damage : 0; // Ensure damage isn't negative
	        target.Health -= damage;
	        System.out.println(Name + " shoots an arrow, dealing " + damage + " damage from afar.");
	    }
}
