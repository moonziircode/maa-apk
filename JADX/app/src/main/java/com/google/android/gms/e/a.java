package com.google.android.gms.e;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.e.c;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f5321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f5322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<InterfaceC0134a> f5323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e<T> f5324d = new g(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.android.gms.e.a$a, reason: collision with other inner class name */
    interface InterfaceC0134a {
        int a();

        void a(c cVar);
    }

    protected abstract void a(e<T> eVar);

    public T a() {
        return this.f5321a;
    }

    private final void a(int i) {
        while (!this.f5323c.isEmpty() && this.f5323c.getLast().a() >= i) {
            this.f5323c.removeLast();
        }
    }

    private final void a(Bundle bundle, InterfaceC0134a interfaceC0134a) {
        T t = this.f5321a;
        if (t != null) {
            interfaceC0134a.a(t);
            return;
        }
        if (this.f5323c == null) {
            this.f5323c = new LinkedList<>();
        }
        this.f5323c.add(interfaceC0134a);
        if (bundle != null) {
            Bundle bundle2 = this.f5322b;
            if (bundle2 == null) {
                this.f5322b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f5324d);
    }

    public void a(Activity activity, Bundle bundle, Bundle bundle2) {
        a(bundle2, new f(this, activity, bundle, bundle2));
    }

    public void a(Bundle bundle) {
        a(bundle, new i(this, bundle));
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        a(bundle, new h(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f5321a == null) {
            a(frameLayout);
        }
        return frameLayout;
    }

    protected void a(FrameLayout frameLayout) {
        b(frameLayout);
    }

    public static void b(FrameLayout frameLayout) {
        com.google.android.gms.common.e eVarA = com.google.android.gms.common.e.a();
        Context context = frameLayout.getContext();
        int iA = eVarA.a(context);
        String strC = v.c(context, iA);
        String strE = v.e(context, iA);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strC);
        linearLayout.addView(textView);
        Intent intentA = eVarA.a(context, iA, (String) null);
        if (intentA != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strE);
            linearLayout.addView(button);
            button.setOnClickListener(new k(context, intentA));
        }
    }

    public void b() {
        a((Bundle) null, new j(this));
    }

    public void c() {
        a((Bundle) null, new l(this));
    }

    public void d() {
        T t = this.f5321a;
        if (t != null) {
            t.c();
        } else {
            a(5);
        }
    }

    public void e() {
        T t = this.f5321a;
        if (t != null) {
            t.d();
        } else {
            a(4);
        }
    }

    public void f() {
        T t = this.f5321a;
        if (t != null) {
            t.e();
        } else {
            a(2);
        }
    }

    public void g() {
        T t = this.f5321a;
        if (t != null) {
            t.f();
        } else {
            a(1);
        }
    }

    public void b(Bundle bundle) {
        T t = this.f5321a;
        if (t != null) {
            t.b(bundle);
            return;
        }
        Bundle bundle2 = this.f5322b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public void h() {
        T t = this.f5321a;
        if (t != null) {
            t.g();
        }
    }

    static /* synthetic */ Bundle a(a aVar, Bundle bundle) {
        aVar.f5322b = null;
        return null;
    }
}
