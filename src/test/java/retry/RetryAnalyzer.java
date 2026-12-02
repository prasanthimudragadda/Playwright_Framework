package retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private static final int MAX_RETRY = 1;
    private int count = 0;
    @Override
    public boolean retry(ITestResult iTestResult) {
        if(count<MAX_RETRY){
            count++;
            System.out.println("RETRYING " + iTestResult.getName() + " (attempt " + (count + 1) + ")");
            return true;
        }
        return false;
    }
}
