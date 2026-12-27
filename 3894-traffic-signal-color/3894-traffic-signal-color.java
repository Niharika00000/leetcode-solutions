class Solution {
    public String trafficSignal(int timer) {
        String output = "Invalid";
        if(timer == 0)
        output ="Green";
       
        else if(timer ==30)
        output ="Orange";

        else if(timer>30 && timer <=90)
        output = "Red";
         
         return output;


    }
    
}