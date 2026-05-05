package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f340d;
    private Resources e;

    public d() {
        super(null);
    }

    public d(Context context, int i) {
        super(context);
        this.f337a = i;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f338b = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public void a(Configuration configuration) {
        if (this.e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f340d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f340d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    private Resources b() {
        if (this.e == null) {
            if (this.f340d == null) {
                this.e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.e = createConfigurationContext(this.f340d).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration = new Configuration(resources.getConfiguration());
                configuration.updateFrom(this.f340d);
                this.e = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration);
            }
        }
        return this.e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f337a != i) {
            this.f337a = i;
            c();
        }
    }

    public int a() {
        return this.f337a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f338b;
        if (theme != null) {
            return theme;
        }
        if (this.f337a == 0) {
            this.f337a = a.i.f173d;
        }
        c();
        return this.f338b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f339c == null) {
                this.f339c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f339c;
        }
        return getBaseContext().getSystemService(str);
    }

    protected void a(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    private void c() {
        boolean z = this.f338b == null;
        if (z) {
            this.f338b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f338b.setTo(theme);
            }
        }
        a(this.f338b, this.f337a, z);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
