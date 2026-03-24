class ArchitectExecutor {

    public static void main(String[] args) {

        Architect architect = new Architect();

        architect.getDesign("Modern Design");
        architect.getDesign("Contemporary Design");
        architect.getDesign("Minimalist Design");
        architect.getDesign("Industrial Design");
        architect.getDesign("Traditional Design");
        architect.getDesign("Scandinavian Design");
        architect.getDesign("Bohemian Design");
        architect.getDesign("Rustic Design");
        architect.getDesign("Art Deco Design");
        architect.getDesign("Mid-Century Modern");
        architect.getDesign("Eclectic Design");

        architect.printDesigns();
    }
}