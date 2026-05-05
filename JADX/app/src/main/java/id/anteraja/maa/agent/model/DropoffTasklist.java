package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JR\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lid/anteraja/maa/agent/model/DropoffTasklist;", "Ljava/io/Serializable;", "date", BuildConfig.FLAVOR, "totalAwb", BuildConfig.FLAVOR, "tasks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/DropoffTask;", "Lkotlin/collections/ArrayList;", "type", "isExpanded", BuildConfig.FLAVOR, "(Ljava/lang/Long;ILjava/util/ArrayList;IZ)V", "getDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Z", "setExpanded", "(Z)V", "getTasks", "()Ljava/util/ArrayList;", "getTotalAwb", "()I", "getType", "setType", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;ILjava/util/ArrayList;IZ)Lid/anteraja/maa/agent/model/DropoffTasklist;", "equals", "other", BuildConfig.FLAVOR, "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DropoffTasklist implements Serializable {
    private final Long date;
    private boolean isExpanded;
    private final ArrayList<DropoffTask> tasks;

    @c(a = "total_awb")
    private final int totalAwb;
    private int type;

    public DropoffTasklist() {
        this(null, 0, null, 0, false, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DropoffTasklist copy$default(DropoffTasklist dropoffTasklist, Long l, int i, ArrayList arrayList, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l = dropoffTasklist.date;
        }
        if ((i3 & 2) != 0) {
            i = dropoffTasklist.totalAwb;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            arrayList = dropoffTasklist.tasks;
        }
        ArrayList arrayList2 = arrayList;
        if ((i3 & 8) != 0) {
            i2 = dropoffTasklist.type;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            z = dropoffTasklist.isExpanded;
        }
        return dropoffTasklist.copy(l, i4, arrayList2, i5, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalAwb() {
        return this.totalAwb;
    }

    public final ArrayList<DropoffTask> component3() {
        return this.tasks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final DropoffTasklist copy(Long date, int totalAwb, ArrayList<DropoffTask> tasks, int type, boolean isExpanded) {
        j.c(tasks, "tasks");
        return new DropoffTasklist(date, totalAwb, tasks, type, isExpanded);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof DropoffTasklist) {
                DropoffTasklist dropoffTasklist = (DropoffTasklist) other;
                if (j.a(this.date, dropoffTasklist.date)) {
                    if ((this.totalAwb == dropoffTasklist.totalAwb) && j.a(this.tasks, dropoffTasklist.tasks)) {
                        if (this.type == dropoffTasklist.type) {
                            if (this.isExpanded == dropoffTasklist.isExpanded) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        Long l = this.date;
        int iHashCode = (((l != null ? l.hashCode() : 0) * 31) + this.totalAwb) * 31;
        ArrayList<DropoffTask> arrayList = this.tasks;
        int iHashCode2 = (((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + this.type) * 31;
        boolean z = this.isExpanded;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    public String toString() {
        return "DropoffTasklist(date=" + this.date + ", totalAwb=" + this.totalAwb + ", tasks=" + this.tasks + ", type=" + this.type + ", isExpanded=" + this.isExpanded + ")";
    }

    public DropoffTasklist(Long l, int i, ArrayList<DropoffTask> arrayList, int i2, boolean z) {
        j.c(arrayList, "tasks");
        this.date = l;
        this.totalAwb = i;
        this.tasks = arrayList;
        this.type = i2;
        this.isExpanded = z;
    }

    public /* synthetic */ DropoffTasklist(Long l, int i, ArrayList arrayList, int i2, boolean z, int i3, g gVar) {
        this((i3 & 1) != 0 ? (Long) null : l, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? new ArrayList() : arrayList, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) == 0 ? z : false);
    }

    public final Long getDate() {
        return this.date;
    }

    public final int getTotalAwb() {
        return this.totalAwb;
    }

    public final ArrayList<DropoffTask> getTasks() {
        return this.tasks;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final boolean isExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }
}
