package AlgorithmAnalyse.src.main.java.Experiment1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class GamePassProbability {
	
	public double calculatePassProbability(int[] p, int num)
	{
        double pass = 0.0d;
        double dp[] = new double[num + 2];
        dp[0] = 1;
        
        for (int i = 1; i <= num; i++) {
            for (int j = i; j >= 0; j--) {
            	
            	dp[j] = dp[j] * (100 - p[i - 1]) / 100;
            	if (j > 0) {
            		dp[j] += dp[j - 1] * p[i - 1] / 100;  
            	}
            	
                
            }
        }
        
        double t = num * 0.7;
        for (int i = (int)Math.ceil(t); i <= num; i++) {
            
            pass += dp[i];
            
        }
        
        BigDecimal bd = new BigDecimal(pass);
        bd = bd.setScale(5, RoundingMode.HALF_UP);
        pass = bd.doubleValue();
        
        return pass;
	}

}

