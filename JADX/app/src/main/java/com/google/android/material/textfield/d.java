package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.q.k;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
class d extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f8853d;
    private final TextWatcher e;
    private final View.OnFocusChangeListener f;
    private final TextInputLayout.a g;
    private final TextInputLayout.b h;
    private final TextInputLayout.c i;
    private boolean j;
    private boolean k;
    private long l;
    private StateListDrawable m;
    private com.google.android.material.q.g n;
    private AccessibilityManager o;
    private ValueAnimator p;
    private ValueAnimator q;

    @Override // com.google.android.material.textfield.e
    boolean a(int i) {
        return i != 0;
    }

    @Override // com.google.android.material.textfield.e
    boolean b() {
        return true;
    }

    static {
        f8853d = Build.VERSION.SDK_INT >= 21;
    }

    d(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.e = new TextWatcher() { // from class: com.google.android.material.textfield.d.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                d dVar = d.this;
                final AutoCompleteTextView autoCompleteTextViewA = dVar.a(dVar.f8867a.getEditText());
                autoCompleteTextViewA.post(new Runnable() { // from class: com.google.android.material.textfield.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean zIsPopupShowing = autoCompleteTextViewA.isPopupShowing();
                        d.this.b(zIsPopupShowing);
                        d.this.j = zIsPopupShowing;
                    }
                });
            }
        };
        this.f = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.d.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                d.this.f8867a.setEndIconActivated(z);
                if (z) {
                    return;
                }
                d.this.b(false);
                d.this.j = false;
            }
        };
        this.g = new TextInputLayout.a(this.f8867a) { // from class: com.google.android.material.textfield.d.4
            @Override // com.google.android.material.textfield.TextInputLayout.a, androidx.core.g.a
            public void a(View view, androidx.core.g.a.c cVar) {
                super.a(view, cVar);
                if (d.this.f8867a.getEditText().getKeyListener() == null) {
                    cVar.b((CharSequence) Spinner.class.getName());
                }
                if (cVar.w()) {
                    cVar.f((CharSequence) null);
                }
            }

            @Override // androidx.core.g.a
            public void c(View view, AccessibilityEvent accessibilityEvent) {
                super.c(view, accessibilityEvent);
                d dVar = d.this;
                AutoCompleteTextView autoCompleteTextViewA = dVar.a(dVar.f8867a.getEditText());
                if (accessibilityEvent.getEventType() == 1 && d.this.o.isTouchExplorationEnabled()) {
                    d.this.a(autoCompleteTextViewA);
                }
            }
        };
        this.h = new TextInputLayout.b() { // from class: com.google.android.material.textfield.d.5
            @Override // com.google.android.material.textfield.TextInputLayout.b
            public void a(TextInputLayout textInputLayout2) {
                AutoCompleteTextView autoCompleteTextViewA = d.this.a(textInputLayout2.getEditText());
                d.this.b(autoCompleteTextViewA);
                d.this.c(autoCompleteTextViewA);
                d.this.d(autoCompleteTextViewA);
                autoCompleteTextViewA.setThreshold(0);
                autoCompleteTextViewA.removeTextChangedListener(d.this.e);
                autoCompleteTextViewA.addTextChangedListener(d.this.e);
                textInputLayout2.setEndIconCheckable(true);
                textInputLayout2.setErrorIconDrawable((Drawable) null);
                textInputLayout2.setTextInputAccessibilityDelegate(d.this.g);
                textInputLayout2.setEndIconVisible(true);
            }
        };
        this.i = new TextInputLayout.c() { // from class: com.google.android.material.textfield.d.6
            @Override // com.google.android.material.textfield.TextInputLayout.c
            public void a(TextInputLayout textInputLayout2, int i) {
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout2.getEditText();
                if (autoCompleteTextView == null || i != 3) {
                    return;
                }
                autoCompleteTextView.removeTextChangedListener(d.this.e);
                if (autoCompleteTextView.getOnFocusChangeListener() == d.this.f) {
                    autoCompleteTextView.setOnFocusChangeListener(null);
                }
                autoCompleteTextView.setOnTouchListener(null);
                if (d.f8853d) {
                    autoCompleteTextView.setOnDismissListener(null);
                }
            }
        };
        this.j = false;
        this.k = false;
        this.l = Long.MAX_VALUE;
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        float dimensionPixelOffset = this.f8868b.getResources().getDimensionPixelOffset(a.d.O);
        float dimensionPixelOffset2 = this.f8868b.getResources().getDimensionPixelOffset(a.d.L);
        int dimensionPixelOffset3 = this.f8868b.getResources().getDimensionPixelOffset(a.d.M);
        com.google.android.material.q.g gVarA = a(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        com.google.android.material.q.g gVarA2 = a(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.n = gVarA;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.m = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, gVarA);
        this.m.addState(new int[0], gVarA2);
        this.f8867a.setEndIconDrawable(androidx.appcompat.a.a.a.b(this.f8868b, f8853d ? a.e.e : a.e.f));
        this.f8867a.setEndIconContentDescription(this.f8867a.getResources().getText(a.j.f));
        this.f8867a.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.textfield.d.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.this.a((AutoCompleteTextView) d.this.f8867a.getEditText());
            }
        });
        this.f8867a.a(this.h);
        this.f8867a.a(this.i);
        e();
        v.b((View) this.f8869c, 2);
        this.o = (AccessibilityManager) this.f8868b.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (d()) {
            this.j = false;
        }
        if (!this.j) {
            if (f8853d) {
                b(!this.k);
            } else {
                this.k = !this.k;
                this.f8869c.toggle();
            }
            if (this.k) {
                autoCompleteTextView.requestFocus();
                autoCompleteTextView.showDropDown();
                return;
            } else {
                autoCompleteTextView.dismissDropDown();
                return;
            }
        }
        this.j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AutoCompleteTextView autoCompleteTextView) {
        if (f8853d) {
            int boxBackgroundMode = this.f8867a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.n);
            } else if (boxBackgroundMode == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(this.m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView.getKeyListener() != null) {
            return;
        }
        int boxBackgroundMode = this.f8867a.getBoxBackgroundMode();
        com.google.android.material.q.g boxBackground = this.f8867a.getBoxBackground();
        int iA = com.google.android.material.g.a.a(autoCompleteTextView, a.b.k);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            a(autoCompleteTextView, iA, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            b(autoCompleteTextView, iA, iArr, boxBackground);
        }
    }

    private void a(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, com.google.android.material.q.g gVar) {
        LayerDrawable layerDrawable;
        int iA = com.google.android.material.g.a.a(autoCompleteTextView, a.b.o);
        com.google.android.material.q.g gVar2 = new com.google.android.material.q.g(gVar.M());
        int iA2 = com.google.android.material.g.a.a(i, iA, 0.1f);
        gVar2.g(new ColorStateList(iArr, new int[]{iA2, 0}));
        if (f8853d) {
            gVar2.setTint(iA);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iA2, iA});
            com.google.android.material.q.g gVar3 = new com.google.android.material.q.g(gVar.M());
            gVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar});
        }
        v.a(autoCompleteTextView, layerDrawable);
    }

    private void b(AutoCompleteTextView autoCompleteTextView, int i, int[][] iArr, com.google.android.material.q.g gVar) {
        int boxBackgroundColor = this.f8867a.getBoxBackgroundColor();
        int[] iArr2 = {com.google.android.material.g.a.a(i, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f8853d) {
            v.a(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), gVar, gVar));
            return;
        }
        com.google.android.material.q.g gVar2 = new com.google.android.material.q.g(gVar.M());
        gVar2.g(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar, gVar2});
        int i2 = v.i(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int iJ = v.j(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        v.a(autoCompleteTextView, layerDrawable);
        v.a(autoCompleteTextView, i2, paddingTop, iJ, paddingBottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.d.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    if (d.this.d()) {
                        d.this.j = false;
                    }
                    d.this.a(autoCompleteTextView);
                }
                return false;
            }
        });
        autoCompleteTextView.setOnFocusChangeListener(this.f);
        if (f8853d) {
            autoCompleteTextView.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.d.9
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public void onDismiss() {
                    d.this.j = true;
                    d.this.l = System.currentTimeMillis();
                    d.this.b(false);
                }
            });
        }
    }

    private com.google.android.material.q.g a(float f, float f2, float f3, int i) {
        k kVarA = k.a().b(f).c(f).e(f2).d(f2).a();
        com.google.android.material.q.g gVarA = com.google.android.material.q.g.a(this.f8868b, f3);
        gVarA.setShapeAppearanceModel(kVarA);
        gVarA.a(0, i, 0, i);
        return gVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.l;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AutoCompleteTextView a(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        return (AutoCompleteTextView) editText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (this.k != z) {
            this.k = z;
            this.q.cancel();
            this.p.start();
        }
    }

    private void e() {
        this.q = a(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorA = a(50, 1.0f, 0.0f);
        this.p = valueAnimatorA;
        valueAnimatorA.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.d.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                d.this.f8869c.setChecked(d.this.k);
                d.this.q.start();
            }
        });
    }

    private ValueAnimator a(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.a.a.f8236a);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                d.this.f8869c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return valueAnimatorOfFloat;
    }
}
