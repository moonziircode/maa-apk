package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.a;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class c extends h implements DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AlertController f219a;

    protected c(Context context, int i) {
        super(context, a(context, i));
        this.f219a = new AlertController(getContext(), this, getWindow());
    }

    static int a(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.C0008a.o, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView a() {
        return this.f219a.b();
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f219a.a(charSequence);
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f219a.a();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f219a.a(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f219a.b(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.a f220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f221b;

        public a(Context context) {
            this(context, c.a(context, 0));
        }

        public a(Context context, int i) {
            this.f220a = new AlertController.a(new ContextThemeWrapper(context, c.a(context, i)));
            this.f221b = i;
        }

        public Context a() {
            return this.f220a.f202a;
        }

        public a a(CharSequence charSequence) {
            this.f220a.f = charSequence;
            return this;
        }

        public a a(View view) {
            this.f220a.g = view;
            return this;
        }

        public a b(CharSequence charSequence) {
            this.f220a.h = charSequence;
            return this;
        }

        public a a(Drawable drawable) {
            this.f220a.f205d = drawable;
            return this;
        }

        public a a(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.f220a.i = charSequence;
            this.f220a.k = onClickListener;
            return this;
        }

        public a b(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            this.f220a.l = charSequence;
            this.f220a.n = onClickListener;
            return this;
        }

        public a a(boolean z) {
            this.f220a.r = z;
            return this;
        }

        public a a(DialogInterface.OnKeyListener onKeyListener) {
            this.f220a.u = onKeyListener;
            return this;
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            this.f220a.w = listAdapter;
            this.f220a.x = onClickListener;
            return this;
        }

        public a a(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            this.f220a.w = listAdapter;
            this.f220a.x = onClickListener;
            this.f220a.I = i;
            this.f220a.H = true;
            return this;
        }

        public a a(int i) {
            this.f220a.z = null;
            this.f220a.y = i;
            this.f220a.E = false;
            return this;
        }

        public a b(View view) {
            this.f220a.z = view;
            this.f220a.y = 0;
            this.f220a.E = false;
            return this;
        }

        public c b() {
            c cVar = new c(this.f220a.f202a, this.f221b);
            this.f220a.a(cVar.f219a);
            cVar.setCancelable(this.f220a.r);
            if (this.f220a.r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.f220a.s);
            cVar.setOnDismissListener(this.f220a.t);
            if (this.f220a.u != null) {
                cVar.setOnKeyListener(this.f220a.u);
            }
            return cVar;
        }

        public c c() {
            c cVarB = b();
            cVarB.show();
            return cVarB;
        }
    }
}
