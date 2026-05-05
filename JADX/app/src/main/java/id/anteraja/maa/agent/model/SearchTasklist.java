package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/model/SearchTasklist;", "Ljava/io/Serializable;", "date", BuildConfig.FLAVOR, "totalAwb", BuildConfig.FLAVOR, "tasks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/SearchTask;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/Long;ILjava/util/ArrayList;)V", "getDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTasks", "()Ljava/util/ArrayList;", "getTotalAwb", "()I", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;ILjava/util/ArrayList;)Lid/anteraja/maa/agent/model/SearchTasklist;", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SearchTasklist implements Serializable {
    private final Long date;
    private final ArrayList<SearchTask> tasks;

    @c(a = "total_awb")
    private final int totalAwb;

    public SearchTasklist() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchTasklist copy$default(SearchTasklist searchTasklist, Long l, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            l = searchTasklist.date;
        }
        if ((i2 & 2) != 0) {
            i = searchTasklist.totalAwb;
        }
        if ((i2 & 4) != 0) {
            arrayList = searchTasklist.tasks;
        }
        return searchTasklist.copy(l, i, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalAwb() {
        return this.totalAwb;
    }

    public final ArrayList<SearchTask> component3() {
        return this.tasks;
    }

    public final SearchTasklist copy(Long date, int totalAwb, ArrayList<SearchTask> tasks) {
        j.c(tasks, "tasks");
        return new SearchTasklist(date, totalAwb, tasks);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof SearchTasklist) {
                SearchTasklist searchTasklist = (SearchTasklist) other;
                if (j.a(this.date, searchTasklist.date)) {
                    if (!(this.totalAwb == searchTasklist.totalAwb) || !j.a(this.tasks, searchTasklist.tasks)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Long l = this.date;
        int iHashCode = (((l != null ? l.hashCode() : 0) * 31) + this.totalAwb) * 31;
        ArrayList<SearchTask> arrayList = this.tasks;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "SearchTasklist(date=" + this.date + ", totalAwb=" + this.totalAwb + ", tasks=" + this.tasks + ")";
    }

    public SearchTasklist(Long l, int i, ArrayList<SearchTask> arrayList) {
        j.c(arrayList, "tasks");
        this.date = l;
        this.totalAwb = i;
        this.tasks = arrayList;
    }

    public /* synthetic */ SearchTasklist(Long l, int i, ArrayList arrayList, int i2, g gVar) {
        this((i2 & 1) != 0 ? (Long) null : l, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? new ArrayList() : arrayList);
    }

    public final Long getDate() {
        return this.date;
    }

    public final int getTotalAwb() {
        return this.totalAwb;
    }

    public final ArrayList<SearchTask> getTasks() {
        return this.tasks;
    }
}
