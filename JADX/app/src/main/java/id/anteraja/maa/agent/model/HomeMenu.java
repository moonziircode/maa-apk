package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/model/HomeMenu;", BuildConfig.FLAVOR, "title", BuildConfig.FLAVOR, "icon", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "getIcon", "()I", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class HomeMenu {
    private final int icon;
    private final String title;

    public static /* synthetic */ HomeMenu copy$default(HomeMenu homeMenu, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = homeMenu.title;
        }
        if ((i2 & 2) != 0) {
            i = homeMenu.icon;
        }
        return homeMenu.copy(str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    public final HomeMenu copy(String title, int icon) {
        j.c(title, "title");
        return new HomeMenu(title, icon);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof HomeMenu) {
                HomeMenu homeMenu = (HomeMenu) other;
                if (j.a((Object) this.title, (Object) homeMenu.title)) {
                    if (this.icon == homeMenu.icon) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.title;
        return ((str != null ? str.hashCode() : 0) * 31) + this.icon;
    }

    public String toString() {
        return "HomeMenu(title=" + this.title + ", icon=" + this.icon + ")";
    }

    public HomeMenu(String str, int i) {
        j.c(str, "title");
        this.title = str;
        this.icon = i;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getIcon() {
        return this.icon;
    }
}
