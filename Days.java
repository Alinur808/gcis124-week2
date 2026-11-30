package week2;

public enum Days {
    MONDAY('W', "working"),
    TUESDAY('W', "working"),
    WEDNESDAY('W', "working"),
    THURSDAY('W', "working"),
    FRIDAY('P', "praying"),
    SATURDAY('O', "off"),
    SUNDAY('O', "off");


    private char letter;
    private String description;

    private Days(char letter, String description){
        this.letter = letter;
        this.description = description;
    }

    public char getLetter(){return this.letter;}
    public String getDescription(){return this.description;}

    public static void main(String[] args) {
        Days d1 = Days.FRIDAY;
        System.out.println(d1);
        System.out.println(d1.getDescription() + " " + d1.getLetter());
    }
}