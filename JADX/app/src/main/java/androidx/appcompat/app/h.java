package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.a;
import androidx.appcompat.view.b;
import androidx.core.g.e;

/* JADX INFO: loaded from: classes.dex */
public class h extends Dialog implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.a f257b;

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(b.a aVar) {
        return null;
    }

    public h(Context context, int i) {
        super(context, a(context, i));
        this.f257b = new e.a() { // from class: androidx.appcompat.app.h.1
            @Override // androidx.core.g.e.a
            public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return h.this.a(keyEvent);
            }
        };
        f fVarB = b();
        fVarB.a(a(context, i));
        fVarB.a((Bundle) null);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        b().i();
        super.onCreate(bundle);
        b().a(bundle);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        b().c(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        b().a(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b().a(view, layoutParams);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) b().b(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        b().a(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        b().a(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b().b(view, layoutParams);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        b().d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        b().g();
    }

    public boolean a(int i) {
        return b().d(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        b().f();
    }

    public f b() {
        if (this.f256a == null) {
            this.f256a = f.a(this, this);
        }
        return this.f256a;
    }

    private static int a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.C0008a.z, typedValue, true);
        return typedValue.resourceId;
    }

    boolean a(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return androidx.core.g.e.a(this.f257b, getWindow().getDecorView(), this, keyEvent);
    }
}
