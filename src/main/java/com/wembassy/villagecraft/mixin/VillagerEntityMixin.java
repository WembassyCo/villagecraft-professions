package com.wembassy.villagecraft.mixin;

import com.wembassy.villagecraft.profession.Profession;
import com.wembassy.villagecraft.profession.VillagerDataAccessor;
import com.wembassy.villagecraft.profession.VillagerProfessionData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VillagerEntity.class)
public abstract class VillagerEntityMixin extends MerchantEntity implements VillagerDataAccessor {
    
    @Unique
    private static final TrackedData<String> VILLAGECRAFT_PROFESSION = 
        DataTracker.registerData(VillagerEntity.class, TrackedDataHandlerRegistry.STRING);
    
    @Unique
    private VillagerProfessionData villagecraft_data;
    
    protected VillagerEntityMixin(EntityType<? extends MerchantEntity> entityType, World world) {
        super(entityType, world);
    }
    
    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void villagecraft_initDataTracker(DataTracker.Builder builder, CallbackInfo ci) {
        builder.add(VILLAGECRAFT_PROFESSION, Profession.UNEMPLOYED.asString());
    }
    
    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void villagecraft_writeCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
        if (villagecraft_data != null) {
            nbt.put("villagecraft:profession_data", villagecraft_data.writeNbt(new NbtCompound()));
        }
    }
    
    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void villagecraft_readCustomDataFromNbt(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("villagecraft:profession_data")) {
            villagecraft_data = VillagerProfessionData.readNbt(nbt.getCompound("villagecraft:profession_data"));
            dataTracker.set(VILLAGECRAFT_PROFESSION, villagecraft_data.getProfession().asString());
        } else {
            villagecraft_data = new VillagerProfessionData();
        }
    }
    
    @Override
    public VillagerProfessionData villagecraft_getProfessionData() {
        if (villagecraft_data == null) {
            villagecraft_data = new VillagerProfessionData();
        }
        return villagecraft_data;
    }
    
    @Override
    public void villagecraft_setProfessionData(VillagerProfessionData data) {
        this.villagecraft_data = data;
        dataTracker.set(VILLAGECRAFT_PROFESSION, data.getProfession().asString());
    }
}
