import java.util.List;

public class Lab05 {
    public static void main(String[] args) {
        Fighter asta = new Fighter("Asta");
        Fighter asta2 = new Fighter("Asta");
        Mage uno = new Mage("Uno");
        Support rill = new Support("Rill");

        System.out.println("--- Equip ---");
        PowerGauntlet gauntlet = new PowerGauntlet();
        Ribbon ribbon = new Ribbon();
        WingedBoots boots = new WingedBoots();

        asta.equip(gauntlet);
        asta2.equip(gauntlet);
        asta.equip(boots);// OK: Fighter is an Attacker
        uno.equip(gauntlet);      // fails: Mage is not an Attacker
        uno.equip(ribbon);
        uno.equip(boots);
        rill.equip(boots);
        rill.equip(ribbon);

        System.out.println("--- Accessories ---");
        for (Character c : List.of(asta, uno, rill)) {
            System.out.print(c.getName() + ": ");
            for (Accessory a : c.getAccessories()) {
                System.out.print(a.getName() + " ");
            }
            System.out.println();
        }


        System.out.println("--- Battle ---");
        //asta.attack(uno);
        uno.castSpell("Fire", asta);
        uno.applyStatus("POISON");         // blocked by Ribbon
        asta.applyStatus("POISON");
        rill.castSpell("Buff", rill);
        rill.attack(asta);
        rill.castSpell("Thunder", asta);
        asta.attack(rill);
        //asta.unequip(gauntlet);
        rill.castSpell("Thunder",uno);
        asta.attack(uno);




        System.out.println("--- Result ---");
        for (Character c : List.of(asta, uno, rill)) System.out.println(c);
    }
}