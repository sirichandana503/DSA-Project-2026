
public class RiskAnalyzer {

    public int calculateRiskScore(int[] riskValues) {

        int[] prefixSum = new int[riskValues.length];

        if (riskValues.length == 0) {
            return 0;
        }

        prefixSum[0] = riskValues[0];

        for (int i = 1; i < riskValues.length; i++) {

            prefixSum[i] = prefixSum[i - 1] + riskValues[i];
        }

        return prefixSum[prefixSum.length - 1];
    }

    public String getRiskLevel(int score) {

        if (score >= 10) {
            return "High Risk";
        }
        else if (score >= 5) {
            return "Medium Risk";
        }
        else {
            return "Low Risk";
        }
    }
}
