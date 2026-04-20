import java.util.ArrayList;
import java.util.List;

public class TreeMLBBTutorial {
   public static void main(String[] args){
        // 1. item deff root
        ItemNode radiantArmor = new ItemNode("Radiant Armor", "");
        ItemNode bruteForceBreastplate = new ItemNode("Brute Force Breastplate", "");
        ItemNode immortality = new ItemNode("Immortality", "");
        ItemNode dominanceIce = new ItemNode("Dominance Ice", "");
        ItemNode athenasShield = new ItemNode("Athena's Shield", "");
        ItemNode oracle = new ItemNode("Oracle", "");
        ItemNode antiqueCuirass = new ItemNode("Antique Cuirass", "");
        ItemNode guardianHelmet = new ItemNode("Guardian Helmet", "");
        ItemNode cursedHelmet = new ItemNode("Cursed Helmet", "");
        ItemNode thunderBelt = new ItemNode("Thunder Belt", "");
        ItemNode queensWings = new ItemNode("Queen's Wings", "");
        ItemNode bladeArmor = new ItemNode("Blade Armor", "");
        ItemNode fleetingTime = new ItemNode("Fleeting Time", "");
        ItemNode chastisePauldron = new ItemNode("Chastise Pauldron", null);
        // item deff level 1
        ItemNode silenceRobe = new ItemNode("Silence Robe", "Magic Defense & HP");
        ItemNode healingNecklace = new ItemNode("Healing Necklace", "HP Regen");
        ItemNode aresBelt = new ItemNode("Ares Belt", "");
        ItemNode heroRing = new ItemNode("Hero's Ring", "");
        ItemNode blackIceShield = new ItemNode("Black Ice Shield", "");
        ItemNode dreadNaughtArmor = new ItemNode("DreadNaught Armor", "");
        ItemNode moltenEssence = new ItemNode("Molten Essence", "");
        ItemNode expertGloves = new ItemNode("Expert GLoves", "");
        ItemNode steelLegplates = new ItemNode("Steel Legplates", "");
        //item deff level 2
        ItemNode vitalityCrystal = new ItemNode("Vitality Crystal", "Extra HP");
        ItemNode magicResistCloak = new ItemNode("Magic Resist Cloak", "Magic Defense");
        ItemNode leatherJerkin = new ItemNode("Leather Jerkin", "");

        // item deff 2
        radiantArmor.addChild(silenceRobe);
        radiantArmor.addChild(magicResistCloak);
        radiantArmor.addChild(healingNecklace);
        bruteForceBreastplate.addChild(aresBelt);
        bruteForceBreastplate.addChild(heroRing);
        bruteForceBreastplate.addChild(leatherJerkin);
        immortality.addChild(aresBelt);
        immortality.addChild(vitalityCrystal);
        immortality.addChild(leatherJerkin);
        dominanceIce.addChild(blackIceShield);
        dominanceIce.addChild(leatherJerkin);
        dominanceIce.addChild(magicResistCloak);
        athenasShield.addChild(silenceRobe);
        athenasShield.addChild(vitalityCrystal);
        oracle.addChild(heroRing);
        oracle.addChild(heroRing);
        oracle.addChild(vitalityCrystal);
        antiqueCuirass.addChild(dreadNaughtArmor);
        antiqueCuirass.addChild(aresBelt);
        guardianHelmet.addChild(aresBelt);
        guardianHelmet.addChild(aresBelt);
        guardianHelmet.addChild(aresBelt);
        cursedHelmet.addChild(moltenEssence);
        cursedHelmet.addChild(aresBelt);
        cursedHelmet.addChild(magicResistCloak);
        thunderBelt.addChild(aresBelt);
        thunderBelt.addChild(leatherJerkin);
        thunderBelt.addChild(magicResistCloak);
        queensWings.addChild(aresBelt);
        queensWings.addChild(heroRing);
        queensWings.addChild(expertGloves);
        bladeArmor.addChild(steelLegplates);
        bladeArmor.addChild(leatherJerkin);
        bladeArmor.addChild(leatherJerkin);
        fleetingTime.addChild(heroRing);
        fleetingTime.addChild(heroRing);
        fleetingTime.addChild(expertGloves);
        chastisePauldron.addChild(steelLegplates);
        chastisePauldron.addChild(aresBelt);
        steelLegplates.addChild(leatherJerkin);
        dreadNaughtArmor.addChild(leatherJerkin);
        dreadNaughtArmor.addChild(leatherJerkin);
        blackIceShield.addChild(leatherJerkin);
        blackIceShield.addChild(magicResistCloak);
        silenceRobe.addChild(vitalityCrystal);
        silenceRobe.addChild(magicResistCloak);
        moltenEssence.addChild(vitalityCrystal);
        aresBelt.addChild(vitalityCrystal);
        
        List<ItemNode> finalItemsDef = new ArrayList<>();
        finalItemsDef.add(radiantArmor);
        finalItemsDef.add(bruteForceBreastplate);
        finalItemsDef.add(immortality);
        finalItemsDef.add(dominanceIce);
        finalItemsDef.add(athenasShield);
        finalItemsDef.add(oracle);
        finalItemsDef.add(antiqueCuirass);
        finalItemsDef.add(guardianHelmet);
        finalItemsDef.add(cursedHelmet);
        finalItemsDef.add(thunderBelt);
        finalItemsDef.add(queensWings);
        finalItemsDef.add(bladeArmor);
        finalItemsDef.add(fleetingTime);
        finalItemsDef.add(chastisePauldron);
        finalItemsDef.add(steelLegplates);
        finalItemsDef.add(dreadNaughtArmor);
        finalItemsDef.add(blackIceShield);
        finalItemsDef.add(silenceRobe);
        finalItemsDef.add(moltenEssence);
        finalItemsDef.add(aresBelt);
        
        System.out.println("=====List Item Deffense=====");
        for (ItemNode item : finalItemsDef) {
            if (!item.children.isEmpty()) {
                List<String> bahanBahan = new ArrayList<>();

                for (ItemNode child : item.children) {
                    bahanBahan.add(child.name);
                }
                String resep = String.join(" + ", bahanBahan);
                System.out.println(item.name + " -> " + resep);
            }
        }
    }

    static class ItemNode {
        String name;
        String note;
        List<ItemNode> children;

        ItemNode(String name, String note) {
            this.name = name;
            this.note = note;
            this.children = new ArrayList<>();
        }

        void addChild(ItemNode child) {
            children.add(child);
        }
    }
    static void printTree(ItemNode node, int level) {
        if (node == null) return;

        String indent = " ".repeat(level);
        System.out.println(indent + "- " + node.name + " -> " + node.note);

        for (ItemNode child : node.children) {
            printTree(child, level + 1);
        }
    }
    static void printAllBuildPaths(ItemNode node, List<String> path) {
        if (node == null) return;

        path.add(node.name);

        if (node.children.isEmpty()) {
            System.out.println(String.join(" -> ", path));
        } else {
            for (ItemNode child : node.children) {
                printAllBuildPaths(child, path);
            }
        }

        path.remove(path.size() - 1);
    }
    static int countNodes(ItemNode node) {
        if (node == null) return 0;

        int total = 1;
        for (ItemNode child : node.children) {
            total += countNodes(child);
        }
        return total;
    }

    static int countLeaves(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;

        int total = 0;
        for (ItemNode child : node.children) {
            total += countLeaves(child);
        }
        return total;
    }

    static int height(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;

        int maxChildHeight = 0;
        for (ItemNode child : node.children) {
            maxChildHeight = Math.max(maxChildHeight, height(child));
        }
        return 1 + maxChildHeight;
    }
    static boolean findPath(ItemNode node, String target, List<String> path) {
        if (node == null) return false;

        path.add(node.name);

        if (node.name.equalsIgnoreCase(target)) {
            return true;
        }

        for (ItemNode child : node.children) {
            if (findPath(child, target, path)) {
                return true;
            }
        }

        path.remove(path.size() - 1);
        return false;
    }
}