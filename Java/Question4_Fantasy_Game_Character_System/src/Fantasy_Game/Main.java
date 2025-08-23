package Fantasy_Game;

public class Main {
    public static void main(String[] args) {
    	Character warrior = new Warrior("Warrior", 100.0, 50.0, 20.0,"RPG"); 
    	Character mage = new Mage("Mage", 80.0, 60.0, 10.0,"Wind Power");  
    	Character archer = new Archers("Archer", 90.0, 40.0, 15.0,"Fire Bow");

        warrior.attack(mage);
        mage.attack(archer);  
        archer.attack(warrior); 

        System.out.println(warrior.Name + "'s remaining health: " + warrior.Health);
        System.out.println(mage.Name + "'s remaining health: " + mage.Health);
        System.out.println(archer.Name + "'s remaining health: " + archer.Health);
    }
}