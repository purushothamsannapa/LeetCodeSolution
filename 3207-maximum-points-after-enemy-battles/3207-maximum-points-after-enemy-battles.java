class Solution {
    public long maximumPoints(int[] enemyEnergies, int currentEnergy) {
        long totalEnergy=currentEnergy;
        int minEnergy=Integer.MAX_VALUE;

        for(int energy: enemyEnergies)
        {
            if(energy < minEnergy)
            {
                minEnergy=energy;
            }
            totalEnergy +=energy;

        }
        if(currentEnergy < minEnergy)
        {
            return 0;
        }
        
        return (totalEnergy - minEnergy) / minEnergy;
    }
}