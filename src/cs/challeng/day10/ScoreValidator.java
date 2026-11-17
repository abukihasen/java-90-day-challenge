package cs.challeng.day10;


class  InvalidScoreException extends Exception{
    public InvalidScoreException(String msg){
        super(msg);
    }
}


public class ScoreValidator {

public static double validate(double score )throws InvalidScoreException{

            if(score<0.0||score>100.00) {
                throw new InvalidScoreException("Score out of bounds: " + score);
            }

    return score;
}


      public static void main (String []args){
          try {
              validate(123);
          } catch (InvalidScoreException e) {

                  System.out.println("Caught Expected Exception: " + e.getMessage());
              }
          }


}


