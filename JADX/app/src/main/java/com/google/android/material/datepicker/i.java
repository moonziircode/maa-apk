package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.g.v;
import androidx.fragment.app.z;
import com.google.android.material.a;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i<S> extends androidx.fragment.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object f8480a = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f8481b = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f8482c = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet<j<? super S>> f8483d = new LinkedHashSet<>();
    private final LinkedHashSet<View.OnClickListener> e = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnCancelListener> f = new LinkedHashSet<>();
    private final LinkedHashSet<DialogInterface.OnDismissListener> g = new LinkedHashSet<>();
    private int h;
    private d<S> i;
    private p<S> j;
    private a k;
    private h<S> l;
    private int m;
    private CharSequence n;
    private boolean o;
    private int p;
    private TextView q;
    private CheckableImageButton r;
    private com.google.android.material.q.g s;
    private Button t;

    public static long g() {
        return l.a().e;
    }

    public String h() {
        return this.i.a(getContext());
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.i);
        a.C0182a c0182a = new a.C0182a(this.k);
        if (this.l.a() != null) {
            c0182a.a(this.l.a().e);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c0182a.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.m);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.n);
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.i = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.k = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.m = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.n = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.p = bundle.getInt("INPUT_MODE_KEY");
    }

    private int b(Context context) {
        int i = this.h;
        return i != 0 ? i : this.i.b(context);
    }

    @Override // androidx.fragment.app.d
    public final Dialog a(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), b(requireContext()));
        Context context = dialog.getContext();
        this.o = a(context);
        int iA = com.google.android.material.n.b.a(context, a.b.o, i.class.getCanonicalName());
        com.google.android.material.q.g gVar = new com.google.android.material.q.g(context, null, a.b.v, a.k.w);
        this.s = gVar;
        gVar.a(context);
        this.s.g(ColorStateList.valueOf(iA));
        this.s.r(v.n(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.e
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.o ? a.h.s : a.h.r, viewGroup);
        Context context = viewInflate.getContext();
        if (this.o) {
            viewInflate.findViewById(a.f.p).setLayoutParams(new LinearLayout.LayoutParams(f(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(a.f.q);
            View viewFindViewById2 = viewInflate.findViewById(a.f.p);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(f(context), -1));
            viewFindViewById2.setMinimumHeight(e(requireContext()));
        }
        TextView textView = (TextView) viewInflate.findViewById(a.f.w);
        this.q = textView;
        v.d(textView, 1);
        this.r = (CheckableImageButton) viewInflate.findViewById(a.f.x);
        TextView textView2 = (TextView) viewInflate.findViewById(a.f.y);
        CharSequence charSequence = this.n;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.m);
        }
        c(context);
        this.t = (Button) viewInflate.findViewById(a.f.f8214b);
        if (this.i.b()) {
            this.t.setEnabled(true);
        } else {
            this.t.setEnabled(false);
        }
        this.t.setTag(f8480a);
        this.t.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.i.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = i.this.f8483d.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).a(i.this.i());
                }
                i.this.a();
            }
        });
        Button button = (Button) viewInflate.findViewById(a.f.f8213a);
        button.setTag(f8481b);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Iterator it = i.this.e.iterator();
                while (it.hasNext()) {
                    ((View.OnClickListener) it.next()).onClick(view);
                }
                i.this.a();
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        Window window = d().getWindow();
        if (this.o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.s);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(a.d.E);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.s, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new com.google.android.material.h.a(d(), rect));
        }
        k();
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onStop() {
        this.j.g();
        super.onStop();
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getF14172a();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final S i() {
        return this.i.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String strH = h();
        this.q.setContentDescription(String.format(getString(a.j.l), strH));
        this.q.setText(strH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.l = h.a(this.i, b(requireContext()), this.k);
        this.j = this.r.isChecked() ? k.a(this.i, this.k) : this.l;
        j();
        z zVarA = getChildFragmentManager().a();
        zVarA.b(a.f.p, this.j);
        zVarA.d();
        this.j.a(new o<S>() { // from class: com.google.android.material.datepicker.i.3
            @Override // com.google.android.material.datepicker.o
            public void a(S s) {
                i.this.j();
                i.this.t.setEnabled(i.this.i.b());
            }
        });
    }

    private void c(Context context) {
        this.r.setTag(f8482c);
        this.r.setImageDrawable(d(context));
        this.r.setChecked(this.p != 0);
        v.a(this.r, (androidx.core.g.a) null);
        a(this.r);
        this.r.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.i.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                i.this.t.setEnabled(i.this.i.b());
                i.this.r.toggle();
                i iVar = i.this;
                iVar.a(iVar.r);
                i.this.k();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CheckableImageButton checkableImageButton) {
        String string;
        if (this.r.isChecked()) {
            string = checkableImageButton.getContext().getString(a.j.o);
        } else {
            string = checkableImageButton.getContext().getString(a.j.q);
        }
        this.r.setContentDescription(string);
    }

    private static Drawable d(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, androidx.appcompat.a.a.a.b(context, a.e.f8211c));
        stateListDrawable.addState(new int[0], androidx.appcompat.a.a.a.b(context, a.e.f8212d));
        return stateListDrawable;
    }

    static boolean a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.google.android.material.n.b.a(context, a.b.v, h.class.getCanonicalName()), new int[]{R.attr.windowFullscreen});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    private static int e(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(a.d.I) + resources.getDimensionPixelOffset(a.d.J) + resources.getDimensionPixelOffset(a.d.H) + resources.getDimensionPixelSize(a.d.D) + (m.f8495a * resources.getDimensionPixelSize(a.d.B)) + ((m.f8495a - 1) * resources.getDimensionPixelOffset(a.d.G)) + resources.getDimensionPixelOffset(a.d.z);
    }

    private static int f(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.d.A);
        int i = l.a().f8493c;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(a.d.C) * i) + ((i - 1) * resources.getDimensionPixelOffset(a.d.F));
    }
}
