package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lid/anteraja/maa/agent/model/TempRemarksData;", "Ljava/io/Serializable;", "notes", BuildConfig.FLAVOR, "images", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getImages", "()Ljava/util/ArrayList;", "setImages", "(Ljava/util/ArrayList;)V", "getNotes", "()Ljava/lang/String;", "setNotes", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TempRemarksData implements Serializable {
    private ArrayList<String> images;
    private String notes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TempRemarksData copy$default(TempRemarksData tempRemarksData, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tempRemarksData.notes;
        }
        if ((i & 2) != 0) {
            arrayList = tempRemarksData.images;
        }
        return tempRemarksData.copy(str, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final ArrayList<String> component2() {
        return this.images;
    }

    public final TempRemarksData copy(String notes, ArrayList<String> images) {
        j.c(images, "images");
        return new TempRemarksData(notes, images);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TempRemarksData)) {
            return false;
        }
        TempRemarksData tempRemarksData = (TempRemarksData) other;
        return j.a((Object) this.notes, (Object) tempRemarksData.notes) && j.a(this.images, tempRemarksData.images);
    }

    public int hashCode() {
        String str = this.notes;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList<String> arrayList = this.images;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "TempRemarksData(notes=" + this.notes + ", images=" + this.images + ")";
    }

    public TempRemarksData(String str, ArrayList<String> arrayList) {
        j.c(arrayList, "images");
        this.notes = str;
        this.images = arrayList;
    }

    public /* synthetic */ TempRemarksData(String str, ArrayList arrayList, int i, g gVar) {
        this((i & 1) != 0 ? (String) null : str, arrayList);
    }

    public final String getNotes() {
        return this.notes;
    }

    public final void setNotes(String str) {
        this.notes = str;
    }

    public final ArrayList<String> getImages() {
        return this.images;
    }

    public final void setImages(ArrayList<String> arrayList) {
        j.c(arrayList, "<set-?>");
        this.images = arrayList;
    }
}
