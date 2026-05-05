package id.anteraja.maa.db.service.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0017¢\u0006\u0002\u0010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\b\u0010\u0016\u001a\u00020\u0004H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/db/service/model/UserPreference;", "Ljava/io/Serializable;", "()V", "preferenceKey", BuildConfig.FLAVOR, "preferenceValue", "(Ljava/lang/String;Ljava/lang/String;)V", "getPreferenceKey", "()Ljava/lang/String;", "setPreferenceKey", "(Ljava/lang/String;)V", "getPreferenceValue", "setPreferenceValue", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "db_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class UserPreference implements Serializable {
    private String preferenceKey;
    private String preferenceValue;

    public static /* synthetic */ UserPreference copy$default(UserPreference userPreference, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userPreference.preferenceKey;
        }
        if ((i & 2) != 0) {
            str2 = userPreference.preferenceValue;
        }
        return userPreference.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreferenceValue() {
        return this.preferenceValue;
    }

    public final UserPreference copy(String preferenceKey, String preferenceValue) {
        j.c(preferenceKey, "preferenceKey");
        j.c(preferenceValue, "preferenceValue");
        return new UserPreference(preferenceKey, preferenceValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPreference)) {
            return false;
        }
        UserPreference userPreference = (UserPreference) other;
        return j.a((Object) this.preferenceKey, (Object) userPreference.preferenceKey) && j.a((Object) this.preferenceValue, (Object) userPreference.preferenceValue);
    }

    public int hashCode() {
        String str = this.preferenceKey;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.preferenceValue;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public UserPreference(String str, String str2) {
        j.c(str, "preferenceKey");
        j.c(str2, "preferenceValue");
        this.preferenceKey = str;
        this.preferenceValue = str2;
    }

    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    public final void setPreferenceKey(String str) {
        j.c(str, "<set-?>");
        this.preferenceKey = str;
    }

    public final String getPreferenceValue() {
        return this.preferenceValue;
    }

    public final void setPreferenceValue(String str) {
        j.c(str, "<set-?>");
        this.preferenceValue = str;
    }

    public UserPreference() {
        this(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
    }

    public String toString() {
        return super.toString();
    }
}
