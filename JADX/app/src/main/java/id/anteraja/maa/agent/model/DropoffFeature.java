package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/model/DropoffFeature;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "icon", "label", BuildConfig.FLAVOR, "enable", BuildConfig.FLAVOR, "(IILjava/lang/String;Z)V", "getEnable", "()Z", "getIcon", "()I", "getId", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DropoffFeature implements Serializable {
    private final boolean enable;
    private final int icon;
    private final int id;
    private final String label;

    public static /* synthetic */ DropoffFeature copy$default(DropoffFeature dropoffFeature, int i, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = dropoffFeature.id;
        }
        if ((i3 & 2) != 0) {
            i2 = dropoffFeature.icon;
        }
        if ((i3 & 4) != 0) {
            str = dropoffFeature.label;
        }
        if ((i3 & 8) != 0) {
            z = dropoffFeature.enable;
        }
        return dropoffFeature.copy(i, i2, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final DropoffFeature copy(int id2, int icon, String label, boolean enable) {
        j.c(label, "label");
        return new DropoffFeature(id2, icon, label, enable);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof DropoffFeature) {
                DropoffFeature dropoffFeature = (DropoffFeature) other;
                if (this.id == dropoffFeature.id) {
                    if ((this.icon == dropoffFeature.icon) && j.a((Object) this.label, (Object) dropoffFeature.label)) {
                        if (this.enable == dropoffFeature.enable) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int i = ((this.id * 31) + this.icon) * 31;
        String str = this.label;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.enable;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "DropoffFeature(id=" + this.id + ", icon=" + this.icon + ", label=" + this.label + ", enable=" + this.enable + ")";
    }

    public DropoffFeature(int i, int i2, String str, boolean z) {
        j.c(str, "label");
        this.id = i;
        this.icon = i2;
        this.label = str;
        this.enable = z;
    }

    public final int getId() {
        return this.id;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getEnable() {
        return this.enable;
    }
}
