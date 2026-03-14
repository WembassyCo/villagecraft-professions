package com.wembassy.villagecraft.profession;

import net.minecraft.nbt.NbtCompound;

public class VillagerProfessionData {
    private Profession profession;
    private int level;
    private int experience;
    private static final int[] XP_THRESHOLDS = {0, 50, 150, 300};
    
    public VillagerProfessionData() {
        this.profession = Profession.UNEMPLOYED;
        this.level = 1;
        this.experience = 0;
    }
    
    public Profession getProfession() {
        return profession;
    }
    
    public void setProfession(Profession profession) {
        this.profession = profession;
        this.experience = 0;
    }
    
    public int getLevel() {
        return level;
    }
    
    public void setLevel(int level) {
        this.level = Math.min(level, 5);
    }
    
    public int getExperience() {
        return experience;
    }
    
    public void addExperience(int amount) {
        this.experience += amount;
        checkLevelUp();
    }
    
    private void checkLevelUp() {
        if (level < 5) {
            int required = XP_THRESHOLDS[level];
            if (experience >= required) {
                level++;
                experience = 0;
            }
        }
    }
    
    public int getExperienceToNextLevel() {
        if (level >= 5) return 0;
        return XP_THRESHOLDS[level] - experience;
    }
    
    public NbtCompound writeNbt(NbtCompound nbt) {
        nbt.putString("profession", profession.asString());
        nbt.putInt("level", level);
        nbt.putInt("experience", experience);
        return nbt;
    }
    
    public static VillagerProfessionData readNbt(NbtCompound nbt) {
        VillagerProfessionData data = new VillagerProfessionData();
        try {
            data.profession = Profession.valueOf(nbt.getString("profession").toUpperCase());
        } catch (IllegalArgumentException e) {
            data.profession = Profession.UNEMPLOYED;
        }
        data.level = nbt.getInt("level");
        data.experience = nbt.getInt("experience");
        return data;
    }
}
