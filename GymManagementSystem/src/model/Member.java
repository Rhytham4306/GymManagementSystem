package model;

public class Member {
    private String memberId;
    private String name;
    private int age;
    private String membershipType;
    private int joinYear;

    public Member(String memberId, String name, int age, String membershipType, int joinYear) {
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.membershipType = membershipType;
        this.joinYear = joinYear;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public int getJoinYear() {
        return joinYear;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setJoinYear(int joinYear) {
        this.joinYear = joinYear;
    }
}
