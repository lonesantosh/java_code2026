package basic;

public class SwitchStatment {
    static void main(String[] args) {
        int number=6;
        String res=switch(number) {
            case 1 ->"Monday";
            case 2 ->"Tuesday";
            case 3 ->"Wednesday";
            case 4 -> "Thurseday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Not a valid day";
        };
        System.out.println("This is from latest version for switch exp = "+res);

        int no=4;
        String day="";
        switch (no) {
            case 1:
                day="sunday";
                break;
            case 2:
                day="monday";
                break;
            case 3:
                day="Tuesday";
                break;
            case 4:
                day="wednesday";
                break;
            case 5:
                day="Thirsday";
                break;
            case 6:
                day="friday";
                break;
            default:
                day="Saturday";
        }
        System.out.println("from old version = "+day);
    }
}
