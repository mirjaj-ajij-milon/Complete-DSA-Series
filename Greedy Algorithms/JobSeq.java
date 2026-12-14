
import java.util.*;

public class JobSeq {

    static class Job {

        int deadline;
        int profit;
        int id; // 0,1

        public Job(int i, int ded, int pro) {
            deadline = ded;
            profit = pro;
            id = i;
        }
    }

    public static void maxProfitInJobsSeq(int arr[][]) {
        int maxProfit = 0;

        ArrayList<Job> jobs = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            jobs.add(new Job(i, arr[i][0], arr[i][1]));
        }

        Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;

        for (int i = 0; i < jobs.size(); i++) {
            Job currJob = jobs.get(i);
            if (currJob.deadline > time) {
                maxProfit += currJob.profit;
                seq.add(currJob.id);
                time++;
            }
        }

        System.out.println("Max job we can do is : " + seq.size());
        System.out.println("The max profit is : " + maxProfit);

        for (int i = 0; i < seq.size(); i++) {
            System.out.print(seq.get(i) + " ");
        }
        System.out.println(" ");
    }

    public static void main(String args[]) {
        int jobInfo[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 31}};
        maxProfitInJobsSeq(jobInfo);
    }
}
