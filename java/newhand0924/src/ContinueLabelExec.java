public class ContinueLabelExec {

    public static void main(String[] args) {

        java1:for(int x=1;x<=3;x++){

            System.out.println("x="+x+",");

            for(int y=1;y<10000;y++){

                System.out.println("y="+y+";");

                continue java1;

            }

        }

    }

}