package test;
import java.util.ArrayList;
import java.util.List;

class Compound {
    String name, elementA, elementB, colorA, colorB, colorResult;
    int molesA, molesB;
    Compound(){}
    public Compound(String name, String eA, int mA, String cA, String eB, int mB, String cB, String cRes) {
        this.name = name;
        this.elementA = eA; this.molesA = mA; this.colorA = cA;
        this.elementB = eB; this.molesB = mB; this.colorB = cB;
        this.colorResult = cRes;
    }
}

class Chemical {
    public String chemicalname;
    public int mole;

    public Chemical(String name, int mole,double x) {
        this.chemicalname = name;
        this.mole = mole;
    }

    public Chemical chemicalmix(Chemical b, List<Compound> database) {
        DatabaseLoader loader = new DatabaseLoader(); // Instance created here
        String resultname = loader.findResult(this.chemicalname, b.chemicalname,this.mole,b.mole, database);
        if(resultname=="No Reaction") {
        return new Chemical(resultname, 0,0);}
        else {
        	 return new Chemical(resultname,  100,0);
        }
    }
}
 class DatabaseLoader {
    public static List<Compound> loadReactions() {
         List<Compound> list = new ArrayList<>();
list.add( new Compound("Water", "H", 2, "#FFFFFF", "O", 1, "#CCCCCC", "#ADD8E6"));

list.add( new Compound("Carbon Dioxide", "C", 1, "#808080", "O", 2, "#CCCCCC", "#D3D3D3"));

list.add( new Compound("Sodium Chloride", "Na", 1, "#C0C0C0", "Cl", 1, "#9ACD32", "#FFFFFF"));

list.add(new Compound("Ammonia", "N", 1, "#0000FF", "H", 3, "#FFFFFF", "#FFFFE0"));

list.add( new Compound("Methane", "C", 1, "#808080", "H", 4, "#FFFFFF", "#D2B48C"));

list.add(new Compound("Iron(III) Oxide", "Fe", 2, "#A0A0A0", "O", 3, "#CCCCCC", "#CD5C5C"));

list.add(   new Compound("Hydrogen Peroxide", "H", 2, "#FFFFFF", "O", 2, "#CCCCCC", "#E0FFFF"));
list.add(   new Compound("Glucose", "C", 6, "#808080", "H", 12, "#FFFFFF", "#FFFFFF"));
list.add( new Compound("Sulfuric Acid", "H", 2, "#FFFFFF", "S", 1, "#FFFF00", "#FFFFFF"));
list.add( new Compound("Calcium Carbonate", "Ca", 1, "#D3D3D3", "C", 1, "#808080", "#FFFFFF"));
list.add( new Compound("Silicon Dioxide", "Si", 1, "#A9A9A9", "O", 2, "#CCCCCC", "#B0E0E6"));

list.add( new Compound("Aluminum Oxide", "Al", 2, "#C0C0C0", "O", 3, "#CCCCCC", "#FFFFFF"));

list.add( new Compound("Copper(II) Sulfate", "Cu", 1, "#B87333", "S", 1, "#FFFF00", "#0000FF"));

list.add(new Compound("Ethanol", "C", 2, "#808080", "H", 6, "#FFFFFF", "#FFFFFF"));

list.add(new Compound("Potassium Permanganate", "K", 1, "#C0C0C0", "Mn", 1, "#808080", "#800080"));

list.add( new Compound("Sodium Hydroxide", "Na", 1, "#C0C0C0", "O", 1, "#CCCCCC", "#FFFFFF"));

list.add( new Compound("Hydrochloric Acid", "H", 1, "#FFFFFF", "Cl", 1, "#9ACD32", "#FFFFFF"));
list.add( new Compound("Nitric Acid", "H", 1, "#FFFFFF", "N", 1, "#0000FF", "#FFFFFF"));
list.add(new Compound("Phosphoric Acid", "H", 3, "#FFFFFF", "P", 1, "#FF0000", "#FFFFFF"));

list.add(new Compound("Sucrose", "C", 12, "#808080", "H", 22, "#FFFFFF", "#FFFFFF"));

list.add(new Compound("Chloroform", "C", 1, "#808080", "Cl", 3, "#9ACD32", "#FFFFFF"));

list.add(new Compound("Magnesium Oxide", "Mg", 1, "#E0E0E0", "O", 1, "#CCCCCC", "#FFFFFF"));

list.add(new Compound("Lead(II) Sulfide", "Pb", 1, "#4F4F4F", "S", 1, "#FFFF00", "#000000"));

list.add(new Compound("Zinc Oxide", "Zn", 1, "#B0C4DE", "O", 1, "#CCCCCC", "#FFFFFF"));
list.add(new Compound("Acetylene", "C", 2, "#808080", "H", 2, "#FFFFFF", "#FFFFFF"));

list.add(new Compound("Benzene", "C", 6, "#808080", "H", 6, "#FFFFFF", "#FFFFFF"));

list.add(new Compound("Urea", "C", 1, "#808080", "N", 2, "#0000FF", "#FFFFFF"));

list.add(new Compound("Silver Chloride", "Ag", 1, "#C0C0C0", "Cl", 1, "#9ACD32", "#FFFFFF"));

list.add(new Compound("Titanium Dioxide", "Ti", 1, "#4F4F4F", "O", 2, "#CCCCCC", "#F5F5F5"));

list.add(new Compound("Ammonium Chloride", "N", 1, "#0000FF", "Cl", 1, "#9ACD32", "#FFFFFF"));
        // Add as many as you want here

        
        return list;
    }
     public String findResult(String eA, String eB, int mA, int mB, List<Compound> allReactions) {
         for (Compound r : allReactions) {
             // Check if elements match in either order AND check if mole counts match
             boolean matchNormal = r.elementA.equalsIgnoreCase(eA) && r.molesA == mA &&
                     r.elementB.equalsIgnoreCase(eB) && r.molesB == mB;

             boolean matchReverse = r.elementA.equalsIgnoreCase(eB) && r.molesA == mB &&
                     r.elementB.equalsIgnoreCase(eA) && r.molesB == mA;

             if (matchNormal || matchReverse) {
                 return r.name;
             }
         }
         return "No Reaction";
     }
}