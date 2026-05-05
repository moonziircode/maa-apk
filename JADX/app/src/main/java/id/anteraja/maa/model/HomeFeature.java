package id.anteraja.maa.model;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lid/anteraja/maa/model/HomeFeature;", BuildConfig.FLAVOR, "icon", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "(Ljava/lang/Integer;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInfo", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class HomeFeature {
    private final Integer icon;
    private final String info;

    public HomeFeature(Integer num, String str) {
        j.c(str, "info");
        this.icon = num;
        this.info = str;
    }

    public /* synthetic */ HomeFeature(Integer num, String str, int i, g gVar) {
        this((i & 1) != 0 ? Integer.valueOf(R.drawable.ic_anteraja_logo) : num, str);
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final String getInfo() {
        return this.info;
    }
}
