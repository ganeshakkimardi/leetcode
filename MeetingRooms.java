package practise.leetCode;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRooms {
    public static void main(String[] args) {
        int[][] meetings = {
                {0, 30},
                {5, 10},
                {15, 20}
        };

        boolean result = canAttendMeetings(meetings);
        System.out.println(result);
    }

    private static boolean canAttendMeetings(int[][] meetings) {
        Arrays.sort(meetings, (a,b) -> a[0] - b[0]);

        for(int i = 1; i < meetings.length; i++) {
            if (meetings[i][0] < meetings[i-1][1])
                return false;
        }
        return true;
    }
}
