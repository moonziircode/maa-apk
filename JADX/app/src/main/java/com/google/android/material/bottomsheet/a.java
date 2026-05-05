package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.h;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.g.a.c;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f8391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f8392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BottomSheetBehavior<FrameLayout> f8393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FrameLayout f8394d;
    private boolean e;
    private boolean f;
    private BottomSheetBehavior.a g;

    public a(Context context, int i) {
        super(context, a(context, i));
        this.f8392b = true;
        this.e = true;
        this.g = new BottomSheetBehavior.a() { // from class: com.google.android.material.bottomsheet.a.4
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.a
            public void a(View view, float f) {
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.a
            public void a(View view, int i2) {
                if (i2 == 5) {
                    a.this.cancel();
                }
            }
        };
        a(1);
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(a(i, null, null));
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(a(0, view, null));
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(a(0, view, layoutParams));
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.f8392b != z) {
            this.f8392b = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f8393c;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.b(z);
            }
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f8393c;
        if (bottomSheetBehavior == null || bottomSheetBehavior.e() != 5) {
            return;
        }
        this.f8393c.d(4);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorA = a();
        if (!this.f8391a || bottomSheetBehaviorA.e() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorA.d(5);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.f8392b) {
            this.f8392b = true;
        }
        this.e = z;
        this.f = true;
    }

    public BottomSheetBehavior<FrameLayout> a() {
        if (this.f8393c == null) {
            f();
        }
        return this.f8393c;
    }

    public boolean c() {
        return this.f8391a;
    }

    private FrameLayout f() {
        if (this.f8394d == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), a.h.f8220b, null);
            this.f8394d = frameLayout;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorB = BottomSheetBehavior.b((FrameLayout) frameLayout.findViewById(a.f.f8216d));
            this.f8393c = bottomSheetBehaviorB;
            bottomSheetBehaviorB.a(this.g);
            this.f8393c.b(this.f8392b);
        }
        return this.f8394d;
    }

    private View a(int i, View view, ViewGroup.LayoutParams layoutParams) {
        f();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f8394d.findViewById(a.f.f8215c);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayout = (FrameLayout) this.f8394d.findViewById(a.f.f8216d);
        frameLayout.removeAllViews();
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(a.f.J).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.bottomsheet.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (a.this.f8392b && a.this.isShowing() && a.this.d()) {
                    a.this.cancel();
                }
            }
        });
        v.a(frameLayout, new androidx.core.g.a() { // from class: com.google.android.material.bottomsheet.a.2
            @Override // androidx.core.g.a
            public void a(View view2, c cVar) {
                super.a(view2, cVar);
                if (a.this.f8392b) {
                    cVar.a(1048576);
                    cVar.j(true);
                } else {
                    cVar.j(false);
                }
            }

            @Override // androidx.core.g.a
            public boolean a(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576 && a.this.f8392b) {
                    a.this.cancel();
                    return true;
                }
                return super.a(view2, i2, bundle);
            }
        });
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.bottomsheet.a.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        return this.f8394d;
    }

    boolean d() {
        if (!this.f) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.e = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f = true;
        }
        return this.e;
    }

    private static int a(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(a.b.e, typedValue, true)) {
            return typedValue.resourceId;
        }
        return a.k.f8231d;
    }

    void e() {
        this.f8393c.b(this.g);
    }
}
