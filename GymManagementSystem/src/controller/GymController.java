package controller;

import model.Member;
import java.util.*;

public class GymController {

    private ArrayList<Member> members = new ArrayList<>();
    private Queue<Member> recentMembers = new LinkedList<>();
    private Stack<Member> deletedMembers = new Stack<>();

    // CREATE
    public void addMember(Member member) {
        members.add(member);

        recentMembers.add(member);
        if (recentMembers.size() > 5) {
            recentMembers.poll(); // FIFO
        }
    }

    // READ
    public ArrayList<Member> getMembers() {
        return members;
    }

    // DELETE
    public void deleteMember(int index) {
        deletedMembers.push(members.get(index)); // LIFO
        members.remove(index);
    }

    // LINEAR SEARCH (Partial name)
    public ArrayList<Member> searchByName(String key) {
        ArrayList<Member> result = new ArrayList<>();
        for (Member m : members) {
            if (m.getName().toLowerCase().contains(key.toLowerCase())) {
                result.add(m);
            }
        }
        return result;
    }

    // SORT BY YEAR
    public void sortByYear(boolean ascending) {
        members.sort((a, b) ->
                ascending ? a.getJoinYear() - b.getJoinYear()
                          : b.getJoinYear() - a.getJoinYear());
    }

    // BINARY SEARCH (Join Year)
    public Member binarySearchByYear(int year) {
        sortByYear(true);
        int low = 0;
        int high = members.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midYear = members.get(mid).getJoinYear();

            if (midYear == year) return members.get(mid);
            else if (midYear < year) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }

    // DASHBOARD DATA
    public int getTotalMembers() {
        return members.size();
    }

    public int getPremiumCount() {
        int count = 0;
        for (Member m : members) {
            if (m.getMembershipType().equals("Premium")) {
                count++;
            }
        }
        return count;
    }

    public Queue<Member> getRecentMembers() {
        return recentMembers;
    }
}
