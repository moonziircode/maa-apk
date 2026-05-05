package id.anteraja.maa.agent.model.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J[\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\t\u0010#\u001a\u00020\u000bHÖ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u000bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0019\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaDocument;", "Landroid/os/Parcelable;", "name", BuildConfig.FLAVOR, "description", "filepath", "fileType", "downloadPath", "documentState", "Lid/anteraja/maa/agent/model/response/DocumentState;", "thumbnailResId", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/response/DocumentState;I)V", "getDescription", "()Ljava/lang/String;", "getDocumentState", "()Lid/anteraja/maa/agent/model/response/DocumentState;", "setDocumentState", "(Lid/anteraja/maa/agent/model/response/DocumentState;)V", "getDownloadPath", "setDownloadPath", "(Ljava/lang/String;)V", "getFileType", "getFilepath", "getName", "getThumbnailResId", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "writeToParcel", BuildConfig.FLAVOR, "parcel", "Landroid/os/Parcel;", "flags", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaDocument implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private final String description;
    private DocumentState documentState;
    private String downloadPath;

    @c(a = "file_type")
    private final String fileType;

    @c(a = "file_path")
    private final String filepath;
    private final String name;
    private final int thumbnailResId;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            j.c(parcel, "in");
            return new MaaDocument(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (DocumentState) Enum.valueOf(DocumentState.class, parcel.readString()) : null, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MaaDocument[i];
        }
    }

    public static /* synthetic */ MaaDocument copy$default(MaaDocument maaDocument, String str, String str2, String str3, String str4, String str5, DocumentState documentState, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = maaDocument.name;
        }
        if ((i2 & 2) != 0) {
            str2 = maaDocument.description;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = maaDocument.filepath;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = maaDocument.fileType;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            str5 = maaDocument.downloadPath;
        }
        String str9 = str5;
        if ((i2 & 32) != 0) {
            documentState = maaDocument.documentState;
        }
        DocumentState documentState2 = documentState;
        if ((i2 & 64) != 0) {
            i = maaDocument.thumbnailResId;
        }
        return maaDocument.copy(str, str6, str7, str8, str9, documentState2, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilepath() {
        return this.filepath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDownloadPath() {
        return this.downloadPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DocumentState getDocumentState() {
        return this.documentState;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getThumbnailResId() {
        return this.thumbnailResId;
    }

    public final MaaDocument copy(String name, String description, String filepath, String fileType, String downloadPath, DocumentState documentState, int thumbnailResId) {
        return new MaaDocument(name, description, filepath, fileType, downloadPath, documentState, thumbnailResId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaDocument) {
                MaaDocument maaDocument = (MaaDocument) other;
                if (j.a((Object) this.name, (Object) maaDocument.name) && j.a((Object) this.description, (Object) maaDocument.description) && j.a((Object) this.filepath, (Object) maaDocument.filepath) && j.a((Object) this.fileType, (Object) maaDocument.fileType) && j.a((Object) this.downloadPath, (Object) maaDocument.downloadPath) && j.a(this.documentState, maaDocument.documentState)) {
                    if (this.thumbnailResId == maaDocument.thumbnailResId) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.filepath;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.fileType;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.downloadPath;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        DocumentState documentState = this.documentState;
        return ((iHashCode5 + (documentState != null ? documentState.hashCode() : 0)) * 31) + this.thumbnailResId;
    }

    public String toString() {
        return "MaaDocument(name=" + this.name + ", description=" + this.description + ", filepath=" + this.filepath + ", fileType=" + this.fileType + ", downloadPath=" + this.downloadPath + ", documentState=" + this.documentState + ", thumbnailResId=" + this.thumbnailResId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        j.c(parcel, "parcel");
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        parcel.writeString(this.filepath);
        parcel.writeString(this.fileType);
        parcel.writeString(this.downloadPath);
        DocumentState documentState = this.documentState;
        if (documentState != null) {
            parcel.writeInt(1);
            parcel.writeString(documentState.name());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.thumbnailResId);
    }

    public MaaDocument(String str, String str2, String str3, String str4, String str5, DocumentState documentState, int i) {
        this.name = str;
        this.description = str2;
        this.filepath = str3;
        this.fileType = str4;
        this.downloadPath = str5;
        this.documentState = documentState;
        this.thumbnailResId = i;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final String getDownloadPath() {
        return this.downloadPath;
    }

    public final void setDownloadPath(String str) {
        this.downloadPath = str;
    }

    public /* synthetic */ MaaDocument(String str, String str2, String str3, String str4, String str5, DocumentState documentState, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? BuildConfig.FLAVOR : str, (i2 & 2) != 0 ? BuildConfig.FLAVOR : str2, (i2 & 4) != 0 ? BuildConfig.FLAVOR : str3, (i2 & 8) != 0 ? BuildConfig.FLAVOR : str4, (i2 & 16) != 0 ? BuildConfig.FLAVOR : str5, (i2 & 32) != 0 ? DocumentState.NOTHING : documentState, i);
    }

    public final DocumentState getDocumentState() {
        return this.documentState;
    }

    public final void setDocumentState(DocumentState documentState) {
        this.documentState = documentState;
    }

    public final int getThumbnailResId() {
        return this.thumbnailResId;
    }
}
