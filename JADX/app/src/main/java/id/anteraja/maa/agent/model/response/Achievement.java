package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaDropoffItem$$ExternalSynthetic0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/model/response/Achievement;", BuildConfig.FLAVOR, "dropoffOutstanding", BuildConfig.FLAVOR, "dropoffCompleted", "titipOutstanding", "titipCompleted", "totalCommission", BuildConfig.FLAVOR, "(IIIID)V", "getDropoffCompleted", "()I", "getDropoffOutstanding", "getTitipCompleted", "getTitipOutstanding", "getTotalCommission", "()D", "component1", "component2", "component3", "component4", "component5", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class Achievement {

    @c(a = "drop_off_completed")
    private final int dropoffCompleted;

    @c(a = "drop_off_outstanding")
    private final int dropoffOutstanding;

    @c(a = "titip_pickup_completed")
    private final int titipCompleted;

    @c(a = "titip_pickup_outstanding")
    private final int titipOutstanding;

    @c(a = "total_commission_this_month")
    private final double totalCommission;

    public static /* synthetic */ Achievement copy$default(Achievement achievement, int i, int i2, int i3, int i4, double d2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = achievement.dropoffOutstanding;
        }
        if ((i5 & 2) != 0) {
            i2 = achievement.dropoffCompleted;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = achievement.titipOutstanding;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = achievement.titipCompleted;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            d2 = achievement.totalCommission;
        }
        return achievement.copy(i, i6, i7, i8, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDropoffOutstanding() {
        return this.dropoffOutstanding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDropoffCompleted() {
        return this.dropoffCompleted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTitipOutstanding() {
        return this.titipOutstanding;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTitipCompleted() {
        return this.titipCompleted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getTotalCommission() {
        return this.totalCommission;
    }

    public final Achievement copy(int dropoffOutstanding, int dropoffCompleted, int titipOutstanding, int titipCompleted, double totalCommission) {
        return new Achievement(dropoffOutstanding, dropoffCompleted, titipOutstanding, titipCompleted, totalCommission);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof Achievement) {
                Achievement achievement = (Achievement) other;
                if (this.dropoffOutstanding == achievement.dropoffOutstanding) {
                    if (this.dropoffCompleted == achievement.dropoffCompleted) {
                        if (this.titipOutstanding == achievement.titipOutstanding) {
                            if (!(this.titipCompleted == achievement.titipCompleted) || Double.compare(this.totalCommission, achievement.totalCommission) != 0) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((this.dropoffOutstanding * 31) + this.dropoffCompleted) * 31) + this.titipOutstanding) * 31) + this.titipCompleted) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.totalCommission);
    }

    public String toString() {
        return "Achievement(dropoffOutstanding=" + this.dropoffOutstanding + ", dropoffCompleted=" + this.dropoffCompleted + ", titipOutstanding=" + this.titipOutstanding + ", titipCompleted=" + this.titipCompleted + ", totalCommission=" + this.totalCommission + ")";
    }

    public Achievement(int i, int i2, int i3, int i4, double d2) {
        this.dropoffOutstanding = i;
        this.dropoffCompleted = i2;
        this.titipOutstanding = i3;
        this.titipCompleted = i4;
        this.totalCommission = d2;
    }

    public final int getDropoffOutstanding() {
        return this.dropoffOutstanding;
    }

    public final int getDropoffCompleted() {
        return this.dropoffCompleted;
    }

    public final int getTitipOutstanding() {
        return this.titipOutstanding;
    }

    public final int getTitipCompleted() {
        return this.titipCompleted;
    }

    public final double getTotalCommission() {
        return this.totalCommission;
    }
}
