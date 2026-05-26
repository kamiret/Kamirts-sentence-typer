import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.nextLine().length());
        String[] alp = new String[88];
        alp[0] = "a";
        alp[1] = "b";
        alp[2] = "c";
        alp[3] = "d";
        alp[4] = "e";
        alp[5] = "f";
        alp[6] = "g";
        alp[7] = "h";
        alp[8] = "i";
        alp[9] = "j";
        alp[10] = "k";
        alp[11] = "l";
        alp[12] = "m";
        alp[13] = "n";
        alp[14] = "o";
        alp[15] = "p";
        alp[16] = "q";
        alp[17] = "r";
        alp[18] = "s";
        alp[19] = "t";
        alp[20] = "u";
        alp[21] = "v";
        alp[22] = "w";
        alp[23] = "x";
        alp[24] = "y";
        alp[25] = "z";
        alp[26] = " ";
        alp[27] = "A";
        alp[28] = "B";
        alp[29] = "C";
        alp[30] = "D";
        alp[31] = "E";
        alp[32] = "F";
        alp[33] = "G";
        alp[34] = "H";
        alp[35] = "I";
        alp[36] = "J";
        alp[37] = "K";
        alp[38] = "L";
        alp[39] = "M";
        alp[40] = "N";
        alp[41] = "O";
        alp[42] = "P";
        alp[43] = "Q";
        alp[44] = "R";
        alp[45] = "S";
        alp[46] = "T";
        alp[47] = "U";
        alp[48] = "V";
        alp[49] = "W";
        alp[50] = "X";
        alp[51] = "Y";
        alp[52] = "Z";
        alp[53] = ".";
        alp[54] = "!";
        alp[55] = "@";
        alp[56] = "#";
        alp[57] = "$";
        alp[58] = "%";
        alp[59] = "^";
        alp[60] = "&";
        alp[61] = "|";
        alp[62] = "~";
        alp[63] = "?";
        alp[64] = ",";
        alp[65] = "0";
        alp[66] = "1";
        alp[67] = "2";
        alp[68] = "3";
        alp[69] = "4";
        alp[70] = "5";
        alp[71] = "6";
        alp[72] = "7";
        alp[73] = "8";
        alp[74] = "9";
        alp[75] = "-";
        alp[76] = "+";
        alp[77] = "*";
        alp[78] = "/";
        alp[79] = "=";
        alp[80] = "(";
        alp[81] = ")";
        alp[82] = "{";
        alp[83] = "}";
        alp[84] = "[";
        alp[85] = "]";
        alp[86] = "<";
        alp[87] = ">";
        System.out.println(">>how many letters is your sentence?");
        int x =sc.nextInt();
        sc.nextLine();
        String[] chars = new String[x];
        String[] answer = new String[x];
        for(int i=0;i<chars.length;i++){
            int y = i+1;
            System.out.println(">>what is the "+ y +" word?");
            chars[i]=sc.nextLine();
        }
        for (int i = 0; i < chars.length; i++) {
            boolean flag = true;
            for (int j = 0; j < alp.length; j++) {
                if (chars[i].equals(alp[j]) && flag == true) {
                    answer[i] = alp[j];
                    for (int c =0 ; c < answer.length; c++){
                        if (answer[c] != null){
                            System.out.print(answer[c]);
                        }
                    }
                    System.out.println(" ");
                    flag = false;
                }
                else if (flag == true) {
                    for (int c =0 ; c < answer.length; c++){
                        if (answer[c] != null){
                            System.out.print(answer[c]);
                        }
                    }
                    System.out.println(alp[j]);
                }
            }
        }
    }
}