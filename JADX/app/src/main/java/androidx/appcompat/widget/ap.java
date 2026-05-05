package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ap extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f633a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<WeakReference<ap>> f634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Resources f635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Resources.Theme f636d;

    public static Context a(Context context) {
        if (!b(context)) {
            return context;
        }
        synchronized (f633a) {
            ArrayList<WeakReference<ap>> arrayList = f634b;
            if (arrayList == null) {
                f634b = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<ap> weakReference = f634b.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f634b.remove(size);
                    }
                }
                for (int size2 = f634b.size() - 1; size2 >= 0; size2--) {
                    WeakReference<ap> weakReference2 = f634b.get(size2);
                    ap apVar = weakReference2 != null ? weakReference2.get() : null;
                    if (apVar != null && apVar.getBaseContext() == context) {
                        return apVar;
                    }
                }
            }
            ap apVar2 = new ap(context);
            f634b.add(new WeakReference<>(apVar2));
            return apVar2;
        }
    }

    private static boolean b(Context context) {
        if ((context instanceof ap) || (context.getResources() instanceof ar) || (context.getResources() instanceof ax)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || ax.a();
    }

    private ap(Context context) {
        super(context);
        if (ax.a()) {
            ax axVar = new ax(this, context.getResources());
            this.f635c = axVar;
            Resources.Theme themeNewTheme = axVar.newTheme();
            this.f636d = themeNewTheme;
            themeNewTheme.setTo(context.getTheme());
            return;
        }
        this.f635c = new ar(this, context.getResources());
        this.f636d = null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f636d;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f636d;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f635c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f635c.getAssets();
    }
}
