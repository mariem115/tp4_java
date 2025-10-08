public class Mot_dict {
    private String mot;
    private String def;

    String getMot() {
        return mot;
    }

    String getDef() {
        return def;
    }

    String setMot(String mot) {
        this.mot = mot;
        return mot;
    }

    String setDef(String def) {
        this.def = def;
        return def;
    }

    @Override
    public String toString() {
        return mot + " : " + def;
    }

    boolean synonymes(String def) {
        return this.def == def;
    }

    boolean synonymes(Mot_dict m) {
        return this.def == m.def;
    }
}
