public class breakfast{
    public static void main(String [] args){
        
        //ingredients we have in our kitchen
        boolean haveEggs = true;
        boolean haveMilk = true;
        boolean haveFlour = true;

        if(haveEggs && haveMilk){
            System.out.println("We can make an omellette.");
        }else if(haveMilk){
            System.out.println("We can have a glass of milk.");
        }else if(haveEggs){
            System.out.println("We can make a fried egg.");
        }else { 
            System.out.println("We have to go shopping.");
        }

        if(haveEggs && haveFlour && haveMilk){
            System.out.println("Suprise! we have enough to make some tasty pancakes!!");
        }
    }

}