package com.model;

public class SkillModel {
    private int skill_id;
    private String skill_name;
    private int donor_id;
    private int learner_id;

    public SkillModel(int skill_id, String skill_name, int donor_id, int learner_id) {
        this.skill_id = skill_id;
        this.skill_name = skill_name;
        this.donor_id = donor_id;
        this.learner_id = learner_id;
    }

    public SkillModel(String skill_name, int donor_id, int learner_id) {
        this.skill_name = skill_name;
        this.donor_id = donor_id;
        this.learner_id = learner_id;
    }

    // Getters and setters...

    public int getSkill_id() {
        return skill_id;
    }

    public void setSkill_id(int skill_id) {
        this.skill_id = skill_id;
    }

    public String getSkill_name() {
        return skill_name;
    }

    public void setSkill_name(String skill_name) {
        this.skill_name = skill_name;
    }

    public int getDonor_id() {
        return donor_id;
    }

    public void setDonor_id(int donor_id) {
        this.donor_id = donor_id;
    }

    public int getLearner_id() {
        return learner_id;
    }

    public void setLearner_id(int learner_id) {
        this.learner_id = learner_id;
    }

    @Override
    public String toString() {
        return "SkillModel [skill_id=" + skill_id + ", skill_name=" + skill_name + ", donor_id=" + donor_id + ", learner_id=" + learner_id + "]";
    }
}
