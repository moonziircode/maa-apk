package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.as;
import androidx.appcompat.widget.z;
import androidx.core.g.v;
import androidx.core.widget.i;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.a;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.l;
import com.google.android.material.q.k;
import com.karumi.dexter.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f8829d = a.k.l;
    private boolean A;
    private CharSequence B;
    private boolean C;
    private com.google.android.material.q.g D;
    private com.google.android.material.q.g E;
    private k F;
    private final int G;
    private int H;
    private final int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private final Rect O;
    private final Rect P;
    private final RectF Q;
    private Typeface R;
    private final CheckableImageButton S;
    private ColorStateList T;
    private boolean U;
    private PorterDuff.Mode V;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    EditText f8830a;
    private int aA;
    private int aB;
    private int aC;
    private int aD;
    private boolean aE;
    private boolean aF;
    private ValueAnimator aG;
    private boolean aH;
    private boolean aI;
    private Drawable aa;
    private int ab;
    private View.OnLongClickListener ac;
    private final LinkedHashSet<b> ad;
    private int ae;
    private final SparseArray<e> af;
    private final CheckableImageButton ag;
    private final LinkedHashSet<c> ah;
    private ColorStateList ai;
    private boolean aj;
    private PorterDuff.Mode ak;
    private boolean al;
    private Drawable am;
    private int an;
    private Drawable ao;
    private View.OnLongClickListener ap;
    private View.OnLongClickListener aq;
    private final CheckableImageButton ar;
    private ColorStateList as;
    private ColorStateList at;
    private ColorStateList au;
    private int av;
    private int aw;
    private int ax;
    private ColorStateList ay;
    private int az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f8831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.material.internal.a f8832c;
    private final FrameLayout e;
    private final LinearLayout f;
    private final LinearLayout g;
    private final FrameLayout h;
    private CharSequence i;
    private final f j;
    private int k;
    private boolean l;
    private TextView m;
    private int n;
    private int o;
    private CharSequence p;
    private boolean q;
    private TextView r;
    private ColorStateList s;
    private int t;
    private ColorStateList u;
    private ColorStateList v;
    private CharSequence w;
    private final TextView x;
    private CharSequence y;
    private final TextView z;

    public interface b {
        void a(TextInputLayout textInputLayout);
    }

    public interface c {
        void a(TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.J);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3 = f8829d;
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, i3), attributeSet, i);
        this.j = new f(this);
        this.O = new Rect();
        this.P = new Rect();
        this.Q = new RectF();
        this.ad = new LinkedHashSet<>();
        this.ae = 0;
        SparseArray<e> sparseArray = new SparseArray<>();
        this.af = sparseArray;
        this.ah = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.f8832c = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.e = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.g = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.h = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        aVar.a(com.google.android.material.a.a.f8236a);
        aVar.b(com.google.android.material.a.a.f8236a);
        aVar.b(8388659);
        as asVarB = com.google.android.material.internal.k.b(context2, attributeSet, a.l.eZ, i, i3, a.l.fs, a.l.fq, a.l.fF, a.l.fJ, a.l.fN);
        this.A = asVarB.a(a.l.fM, true);
        setHint(asVarB.c(a.l.fc));
        this.aF = asVarB.a(a.l.fL, true);
        this.F = k.a(context2, attributeSet, i, i3).a();
        this.G = context2.getResources().getDimensionPixelOffset(a.d.R);
        this.I = asVarB.d(a.l.ff, 0);
        this.K = asVarB.e(a.l.fm, context2.getResources().getDimensionPixelSize(a.d.S));
        this.L = asVarB.e(a.l.fn, context2.getResources().getDimensionPixelSize(a.d.T));
        this.J = this.K;
        float fB = asVarB.b(a.l.fj, -1.0f);
        float fB2 = asVarB.b(a.l.fi, -1.0f);
        float fB3 = asVarB.b(a.l.fg, -1.0f);
        float fB4 = asVarB.b(a.l.fh, -1.0f);
        k.a aVarN = this.F.n();
        if (fB >= 0.0f) {
            aVarN.b(fB);
        }
        if (fB2 >= 0.0f) {
            aVarN.c(fB2);
        }
        if (fB3 >= 0.0f) {
            aVarN.d(fB3);
        }
        if (fB4 >= 0.0f) {
            aVarN.e(fB4);
        }
        this.F = aVarN.a();
        ColorStateList colorStateListA = com.google.android.material.n.c.a(context2, asVarB, a.l.fd);
        if (colorStateListA != null) {
            int defaultColor = colorStateListA.getDefaultColor();
            this.az = defaultColor;
            this.N = defaultColor;
            if (colorStateListA.isStateful()) {
                i2 = -1;
                this.aA = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.aB = colorStateListA.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.aC = colorStateListA.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                i2 = -1;
                this.aB = this.az;
                ColorStateList colorStateListA2 = androidx.appcompat.a.a.a.a(context2, a.c.g);
                this.aA = colorStateListA2.getColorForState(new int[]{-16842910}, -1);
                this.aC = colorStateListA2.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            i2 = -1;
            this.N = 0;
            this.az = 0;
            this.aA = 0;
            this.aB = 0;
            this.aC = 0;
        }
        if (asVarB.g(a.l.fb)) {
            ColorStateList colorStateListE = asVarB.e(a.l.fb);
            this.au = colorStateListE;
            this.at = colorStateListE;
        }
        ColorStateList colorStateListA3 = com.google.android.material.n.c.a(context2, asVarB, a.l.fk);
        this.ax = asVarB.b(a.l.fk, 0);
        this.av = androidx.core.content.a.c(context2, a.c.h);
        this.aD = androidx.core.content.a.c(context2, a.c.i);
        this.aw = androidx.core.content.a.c(context2, a.c.j);
        if (colorStateListA3 != null) {
            setBoxStrokeColorStateList(colorStateListA3);
        }
        if (asVarB.g(a.l.fl)) {
            setBoxStrokeErrorColor(com.google.android.material.n.c.a(context2, asVarB, a.l.fl));
        }
        if (asVarB.g(a.l.fN, i2) != i2) {
            setHintTextAppearance(asVarB.g(a.l.fN, 0));
        }
        int iG = asVarB.g(a.l.fF, 0);
        CharSequence charSequenceC = asVarB.c(a.l.fA);
        boolean zA = asVarB.a(a.l.fB, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(a.h.h, (ViewGroup) linearLayout2, false);
        this.ar = checkableImageButton;
        checkableImageButton.setVisibility(8);
        if (asVarB.g(a.l.fC)) {
            setErrorIconDrawable(asVarB.a(a.l.fC));
        }
        if (asVarB.g(a.l.fD)) {
            setErrorIconTintList(com.google.android.material.n.c.a(context2, asVarB, a.l.fD));
        }
        if (asVarB.g(a.l.fE)) {
            setErrorIconTintMode(l.a(asVarB.a(a.l.fE, i2), (PorterDuff.Mode) null));
        }
        checkableImageButton.setContentDescription(getResources().getText(a.j.e));
        v.b((View) checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iG2 = asVarB.g(a.l.fJ, 0);
        boolean zA2 = asVarB.a(a.l.fI, false);
        CharSequence charSequenceC2 = asVarB.c(a.l.fH);
        int iG3 = asVarB.g(a.l.fV, 0);
        CharSequence charSequenceC3 = asVarB.c(a.l.fU);
        int iG4 = asVarB.g(a.l.fY, 0);
        CharSequence charSequenceC4 = asVarB.c(a.l.fX);
        int iG5 = asVarB.g(a.l.gg, 0);
        CharSequence charSequenceC5 = asVarB.c(a.l.gf);
        boolean zA3 = asVarB.a(a.l.fo, false);
        setCounterMaxLength(asVarB.a(a.l.fp, -1));
        this.o = asVarB.g(a.l.fs, 0);
        this.n = asVarB.g(a.l.fq, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(a.h.i, (ViewGroup) linearLayout, false);
        this.S = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (asVarB.g(a.l.gc)) {
            setStartIconDrawable(asVarB.a(a.l.gc));
            if (asVarB.g(a.l.gb)) {
                setStartIconContentDescription(asVarB.c(a.l.gb));
            }
            setStartIconCheckable(asVarB.a(a.l.ga, true));
        }
        if (asVarB.g(a.l.gd)) {
            setStartIconTintList(com.google.android.material.n.c.a(context2, asVarB, a.l.gd));
        }
        if (asVarB.g(a.l.ge)) {
            setStartIconTintMode(l.a(asVarB.a(a.l.ge, -1), (PorterDuff.Mode) null));
        }
        setBoxBackgroundMode(asVarB.a(a.l.fe, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(a.h.h, (ViewGroup) frameLayout2, false);
        this.ag = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        sparseArray.append(-1, new com.google.android.material.textfield.b(this));
        sparseArray.append(0, new g(this));
        sparseArray.append(1, new h(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.d(this));
        if (asVarB.g(a.l.fx)) {
            setEndIconMode(asVarB.a(a.l.fx, 0));
            if (asVarB.g(a.l.fw)) {
                setEndIconDrawable(asVarB.a(a.l.fw));
            }
            if (asVarB.g(a.l.fv)) {
                setEndIconContentDescription(asVarB.c(a.l.fv));
            }
            setEndIconCheckable(asVarB.a(a.l.fu, true));
        } else if (asVarB.g(a.l.fR)) {
            setEndIconMode(asVarB.a(a.l.fR, false) ? 1 : 0);
            setEndIconDrawable(asVarB.a(a.l.fQ));
            setEndIconContentDescription(asVarB.c(a.l.fP));
            if (asVarB.g(a.l.fS)) {
                setEndIconTintList(com.google.android.material.n.c.a(context2, asVarB, a.l.fS));
            }
            if (asVarB.g(a.l.fT)) {
                setEndIconTintMode(l.a(asVarB.a(a.l.fT, -1), (PorterDuff.Mode) null));
            }
        }
        if (!asVarB.g(a.l.fR)) {
            if (asVarB.g(a.l.fy)) {
                setEndIconTintList(com.google.android.material.n.c.a(context2, asVarB, a.l.fy));
            }
            if (asVarB.g(a.l.fz)) {
                setEndIconTintMode(l.a(asVarB.a(a.l.fz, -1), (PorterDuff.Mode) null));
            }
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.x = appCompatTextView;
        appCompatTextView.setId(a.f.H);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        v.d(appCompatTextView, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context2);
        this.z = appCompatTextView2;
        appCompatTextView2.setId(a.f.I);
        appCompatTextView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        v.d(appCompatTextView2, 1);
        linearLayout2.addView(appCompatTextView2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceC2);
        setHelperTextTextAppearance(iG2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iG);
        setErrorContentDescription(charSequenceC);
        setCounterTextAppearance(this.o);
        setCounterOverflowTextAppearance(this.n);
        setPlaceholderText(charSequenceC3);
        setPlaceholderTextAppearance(iG3);
        setPrefixText(charSequenceC4);
        setPrefixTextAppearance(iG4);
        setSuffixText(charSequenceC5);
        setSuffixTextAppearance(iG5);
        if (asVarB.g(a.l.fG)) {
            setErrorTextColor(asVarB.e(a.l.fG));
        }
        if (asVarB.g(a.l.fK)) {
            setHelperTextColor(asVarB.e(a.l.fK));
        }
        if (asVarB.g(a.l.fO)) {
            setHintTextColor(asVarB.e(a.l.fO));
        }
        if (asVarB.g(a.l.ft)) {
            setCounterTextColor(asVarB.e(a.l.ft));
        }
        if (asVarB.g(a.l.fr)) {
            setCounterOverflowTextColor(asVarB.e(a.l.fr));
        }
        if (asVarB.g(a.l.fW)) {
            setPlaceholderTextColor(asVarB.e(a.l.fW));
        }
        if (asVarB.g(a.l.fZ)) {
            setPrefixTextColor(asVarB.e(a.l.fZ));
        }
        if (asVarB.g(a.l.gh)) {
            setSuffixTextColor(asVarB.e(a.l.gh));
        }
        setCounterEnabled(zA3);
        setEnabled(asVarB.a(a.l.fa, true));
        asVarB.b();
        v.b((View) this, 2);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.e.addView(view, layoutParams2);
            this.e.setLayoutParams(layoutParams);
            l();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    com.google.android.material.q.g getBoxBackground() {
        int i = this.H;
        if (i == 1 || i == 2) {
            return this.D;
        }
        throw new IllegalStateException();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.H) {
            return;
        }
        this.H = i;
        if (this.f8830a != null) {
            h();
        }
    }

    public int getBoxBackgroundMode() {
        return this.H;
    }

    private void h() {
        i();
        j();
        f();
        if (this.H != 0) {
            l();
        }
    }

    private void i() {
        int i = this.H;
        if (i == 0) {
            this.D = null;
            this.E = null;
            return;
        }
        if (i == 1) {
            this.D = new com.google.android.material.q.g(this.F);
            this.E = new com.google.android.material.q.g();
        } else {
            if (i == 2) {
                if (this.A && !(this.D instanceof com.google.android.material.textfield.c)) {
                    this.D = new com.google.android.material.textfield.c(this.F);
                } else {
                    this.D = new com.google.android.material.q.g(this.F);
                }
                this.E = null;
                return;
            }
            throw new IllegalArgumentException(this.H + " is illegal; only @BoxBackgroundMode constants are supported.");
        }
    }

    private void j() {
        if (k()) {
            v.a(this.f8830a, this.D);
        }
    }

    private boolean k() {
        EditText editText = this.f8830a;
        return (editText == null || this.D == null || editText.getBackground() != null || this.H == 0) ? false : true;
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidth(int i) {
        this.K = i;
        f();
    }

    public int getBoxStrokeWidth() {
        return this.K;
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.L = i;
        f();
    }

    public int getBoxStrokeWidthFocused() {
        return this.L;
    }

    public void setBoxStrokeColor(int i) {
        if (this.ax != i) {
            this.ax = i;
            f();
        }
    }

    public int getBoxStrokeColor() {
        return this.ax;
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.av = colorStateList.getDefaultColor();
            this.aD = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.aw = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.ax = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.ax != colorStateList.getDefaultColor()) {
            this.ax = colorStateList.getDefaultColor();
        }
        f();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.ay != colorStateList) {
            this.ay = colorStateList;
            f();
        }
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.ay;
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(androidx.core.content.a.c(getContext(), i));
    }

    public void setBoxBackgroundColor(int i) {
        if (this.N != i) {
            this.N = i;
            this.az = i;
            this.aB = i;
            this.aC = i;
            A();
        }
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.az = defaultColor;
        this.N = defaultColor;
        this.aA = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.aB = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.aC = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        A();
    }

    public int getBoxBackgroundColor() {
        return this.N;
    }

    public float getBoxCornerRadiusTopStart() {
        return this.D.aa();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.D.ab();
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.D.ac();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.D.ad();
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.R) {
            this.R = typeface;
            this.f8832c.b(typeface);
            this.j.a(typeface);
            TextView textView = this.m;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public Typeface getTypeface() {
        return this.R;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText;
        if (this.i == null || (editText = this.f8830a) == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        boolean z = this.C;
        this.C = false;
        CharSequence hint = editText.getHint();
        this.f8830a.setHint(this.i);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.f8830a.setHint(hint);
            this.C = z;
        }
    }

    private void setEditText(EditText editText) {
        if (this.f8830a != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.ae != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f8830a = editText;
        h();
        setTextInputAccessibilityDelegate(new a(this));
        this.f8832c.b(this.f8830a.getTypeface());
        this.f8832c.a(this.f8830a.getTextSize());
        int gravity = this.f8830a.getGravity();
        this.f8832c.b((gravity & (-113)) | 48);
        this.f8832c.a(gravity);
        this.f8830a.addTextChangedListener(new TextWatcher() { // from class: com.google.android.material.textfield.TextInputLayout.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                TextInputLayout.this.a(!r0.aI);
                if (TextInputLayout.this.f8831b) {
                    TextInputLayout.this.a(editable.length());
                }
                if (TextInputLayout.this.q) {
                    TextInputLayout.this.b(editable.length());
                }
            }
        });
        if (this.at == null) {
            this.at = this.f8830a.getHintTextColors();
        }
        if (this.A) {
            if (TextUtils.isEmpty(this.B)) {
                CharSequence hint = this.f8830a.getHint();
                this.i = hint;
                setHint(hint);
                this.f8830a.setHint((CharSequence) null);
            }
            this.C = true;
        }
        if (this.m != null) {
            a(this.f8830a.getText().length());
        }
        c();
        this.j.d();
        this.f.bringToFront();
        this.g.bringToFront();
        this.h.bringToFront();
        this.ar.bringToFront();
        G();
        t();
        v();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        a(false, true);
    }

    private void l() {
        if (this.H != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            int iX = x();
            if (iX != layoutParams.topMargin) {
                layoutParams.topMargin = iX;
                this.e.requestLayout();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f8830a;
        if (editText != null) {
            return editText.getBaseline() + getPaddingTop() + x();
        }
        return super.getBaseline();
    }

    void a(boolean z) {
        a(z, false);
    }

    private void a(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f8830a;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f8830a;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zG = this.j.g();
        ColorStateList colorStateList2 = this.at;
        if (colorStateList2 != null) {
            this.f8832c.a(colorStateList2);
            this.f8832c.b(this.at);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.at;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.aD) : this.aD;
            this.f8832c.a(ColorStateList.valueOf(colorForState));
            this.f8832c.b(ColorStateList.valueOf(colorForState));
        } else if (zG) {
            this.f8832c.a(this.j.k());
        } else if (this.l && (textView = this.m) != null) {
            this.f8832c.a(textView.getTextColors());
        } else if (z4 && (colorStateList = this.au) != null) {
            this.f8832c.a(colorStateList);
        }
        if (z3 || (isEnabled() && (z4 || zG))) {
            if (z2 || this.aE) {
                c(z);
                return;
            }
            return;
        }
        if (z2 || !this.aE) {
            d(z);
        }
    }

    public EditText getEditText() {
        return this.f8830a;
    }

    public void setHint(CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(RecyclerView.f.FLAG_MOVED);
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.B)) {
            return;
        }
        this.B = charSequence;
        this.f8832c.a(charSequence);
        if (this.aE) {
            return;
        }
        O();
    }

    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.A) {
            this.A = z;
            if (!z) {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.f8830a.getHint())) {
                    this.f8830a.setHint(this.B);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f8830a.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.f8830a.setHint((CharSequence) null);
                }
                this.C = true;
            }
            if (this.f8830a != null) {
                l();
            }
        }
    }

    public boolean a() {
        return this.C;
    }

    public void setHintTextAppearance(int i) {
        this.f8832c.c(i);
        this.au = this.f8832c.i();
        if (this.f8830a != null) {
            a(false);
            l();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.au != colorStateList) {
            if (this.at == null) {
                this.f8832c.a(colorStateList);
            }
            this.au = colorStateList;
            if (this.f8830a != null) {
                a(false);
            }
        }
    }

    public ColorStateList getHintTextColor() {
        return this.au;
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.at = colorStateList;
        this.au = colorStateList;
        if (this.f8830a != null) {
            a(false);
        }
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.at;
    }

    public void setErrorEnabled(boolean z) {
        this.j.a(z);
    }

    public void setErrorTextAppearance(int i) {
        this.j.b(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.j.a(colorStateList);
    }

    public int getErrorCurrentTextColors() {
        return this.j.j();
    }

    public void setHelperTextTextAppearance(int i) {
        this.j.c(i);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.j.b(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.j.b(z);
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (b()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!b()) {
                setHelperTextEnabled(true);
            }
            this.j.a(charSequence);
        }
    }

    public boolean b() {
        return this.j.f();
    }

    public int getHelperTextCurrentTextColor() {
        return this.j.m();
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.j.c(charSequence);
    }

    public CharSequence getErrorContentDescription() {
        return this.j.l();
    }

    public void setError(CharSequence charSequence) {
        if (!this.j.e()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.j.b(charSequence);
        } else {
            this.j.b();
        }
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? androidx.appcompat.a.a.a.b(getContext(), i) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.ar.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.j.e());
    }

    public Drawable getErrorIconDrawable() {
        return this.ar.getDrawable();
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.as = colorStateList;
        Drawable drawable = this.ar.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.g(drawable).mutate();
            androidx.core.graphics.drawable.a.a(drawable, colorStateList);
        }
        if (this.ar.getDrawable() != drawable) {
            this.ar.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.ar.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.g(drawable).mutate();
            androidx.core.graphics.drawable.a.a(drawable, mode);
        }
        if (this.ar.getDrawable() != drawable) {
            this.ar.setImageDrawable(drawable);
        }
    }

    public void setCounterEnabled(boolean z) {
        if (this.f8831b != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.m = appCompatTextView;
                appCompatTextView.setId(a.f.D);
                Typeface typeface = this.R;
                if (typeface != null) {
                    this.m.setTypeface(typeface);
                }
                this.m.setMaxLines(1);
                this.j.a(this.m, 2);
                androidx.core.g.g.a((ViewGroup.MarginLayoutParams) this.m.getLayoutParams(), getResources().getDimensionPixelOffset(a.d.U));
                w();
                m();
            } else {
                this.j.b(this.m, 2);
                this.m = null;
            }
            this.f8831b = z;
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.o != i) {
            this.o = i;
            w();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            w();
        }
    }

    public ColorStateList getCounterTextColor() {
        return this.u;
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.n != i) {
            this.n = i;
            w();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            w();
        }
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.u;
    }

    public void setCounterMaxLength(int i) {
        if (this.k != i) {
            if (i > 0) {
                this.k = i;
            } else {
                this.k = -1;
            }
            if (this.f8831b) {
                m();
            }
        }
    }

    private void m() {
        if (this.m != null) {
            EditText editText = this.f8830a;
            a(editText == null ? 0 : editText.getText().length());
        }
    }

    void a(int i) {
        boolean z = this.l;
        int i2 = this.k;
        if (i2 == -1) {
            this.m.setText(String.valueOf(i));
            this.m.setContentDescription(null);
            this.l = false;
        } else {
            this.l = i > i2;
            a(getContext(), this.m, i, this.k, this.l);
            if (z != this.l) {
                w();
            }
            this.m.setText(androidx.core.e.a.a().a(getContext().getString(a.j.f8226c, Integer.valueOf(i), Integer.valueOf(this.k))));
        }
        if (this.f8830a == null || z == this.l) {
            return;
        }
        a(false);
        f();
        c();
    }

    private static void a(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? a.j.f8225b : a.j.f8224a, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.q && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.q) {
                setPlaceholderTextEnabled(true);
            }
            this.p = charSequence;
        }
        n();
    }

    public CharSequence getPlaceholderText() {
        if (this.q) {
            return this.p;
        }
        return null;
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.q == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.r = appCompatTextView;
            appCompatTextView.setId(a.f.G);
            v.d(this.r, 1);
            setPlaceholderTextAppearance(this.t);
            setPlaceholderTextColor(this.s);
            q();
        } else {
            r();
            this.r = null;
        }
        this.q = z;
    }

    private void n() {
        EditText editText = this.f8830a;
        b(editText == null ? 0 : editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        if (i == 0 && !this.aE) {
            o();
        } else {
            p();
        }
    }

    private void o() {
        TextView textView = this.r;
        if (textView == null || !this.q) {
            return;
        }
        textView.setText(this.p);
        this.r.setVisibility(0);
        this.r.bringToFront();
    }

    private void p() {
        TextView textView = this.r;
        if (textView == null || !this.q) {
            return;
        }
        textView.setText((CharSequence) null);
        this.r.setVisibility(4);
    }

    private void q() {
        TextView textView = this.r;
        if (textView != null) {
            this.e.addView(textView);
            this.r.setVisibility(0);
        }
    }

    private void r() {
        TextView textView = this.r;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.s != colorStateList) {
            this.s = colorStateList;
            TextView textView = this.r;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.s;
    }

    public void setPlaceholderTextAppearance(int i) {
        this.t = i;
        TextView textView = this.r;
        if (textView != null) {
            i.a(textView, i);
        }
    }

    public int getPlaceholderTextAppearance() {
        return this.t;
    }

    public void setPrefixText(CharSequence charSequence) {
        this.w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.x.setText(charSequence);
        s();
    }

    public CharSequence getPrefixText() {
        return this.w;
    }

    public TextView getPrefixTextView() {
        return this.x;
    }

    private void s() {
        this.x.setVisibility((this.w == null || g()) ? 8 : 0);
        K();
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.x.setTextColor(colorStateList);
    }

    public ColorStateList getPrefixTextColor() {
        return this.x.getTextColors();
    }

    public void setPrefixTextAppearance(int i) {
        i.a(this.x, i);
    }

    private void t() {
        if (this.f8830a == null) {
            return;
        }
        v.a(this.x, d() ? 0 : v.i(this.f8830a), this.f8830a.getCompoundPaddingTop(), 0, this.f8830a.getCompoundPaddingBottom());
    }

    public void setSuffixText(CharSequence charSequence) {
        this.y = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.z.setText(charSequence);
        u();
    }

    public CharSequence getSuffixText() {
        return this.y;
    }

    public TextView getSuffixTextView() {
        return this.z;
    }

    private void u() {
        int visibility = this.z.getVisibility();
        boolean z = (this.y == null || g()) ? false : true;
        this.z.setVisibility(z ? 0 : 8);
        if (visibility != this.z.getVisibility()) {
            getEndIconDelegate().a(z);
        }
        K();
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.z.setTextColor(colorStateList);
    }

    public ColorStateList getSuffixTextColor() {
        return this.z.getTextColors();
    }

    public void setSuffixTextAppearance(int i) {
        i.a(this.z, i);
    }

    private void v() {
        if (this.f8830a == null) {
            return;
        }
        v.a(this.z, 0, this.f8830a.getPaddingTop(), (e() || Q()) ? 0 : v.j(this.f8830a), this.f8830a.getPaddingBottom());
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        a(this, z);
        super.setEnabled(z);
    }

    private static void a(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, z);
            }
        }
    }

    public int getCounterMaxLength() {
        return this.k;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f8831b && this.l && (textView = this.m) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    private void w() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.m;
        if (textView != null) {
            a(textView, this.l ? this.n : this.o);
            if (!this.l && (colorStateList2 = this.u) != null) {
                this.m.setTextColor(colorStateList2);
            }
            if (!this.l || (colorStateList = this.v) == null) {
                return;
            }
            this.m.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(android.widget.TextView r3, int r4) {
        /*
            r2 = this;
            r0 = 1
            androidx.core.widget.i.a(r3, r4)     // Catch: java.lang.Exception -> L1b
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1b
            r1 = 23
            if (r4 < r1) goto L18
            android.content.res.ColorStateList r4 = r3.getTextColors()     // Catch: java.lang.Exception -> L1b
            int r4 = r4.getDefaultColor()     // Catch: java.lang.Exception -> L1b
            r1 = -65281(0xffffffffffff00ff, float:NaN)
            if (r4 != r1) goto L18
            goto L1c
        L18:
            r4 = 0
            r0 = 0
            goto L1c
        L1b:
        L1c:
            if (r0 == 0) goto L30
            int r4 = com.google.android.material.a.k.f8228a
            androidx.core.widget.i.a(r3, r4)
            android.content.Context r4 = r2.getContext()
            int r0 = com.google.android.material.a.c.f8202b
            int r4 = androidx.core.content.a.c(r4, r0)
            r3.setTextColor(r4)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.a(android.widget.TextView, int):void");
    }

    private int x() {
        float fC;
        if (!this.A) {
            return 0;
        }
        int i = this.H;
        if (i == 0 || i == 1) {
            fC = this.f8832c.c();
        } else {
            if (i != 2) {
                return 0;
            }
            fC = this.f8832c.c() / 2.0f;
        }
        return (int) fC;
    }

    private Rect a(Rect rect) {
        if (this.f8830a == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.P;
        boolean z = v.g(this) == 1;
        rect2.bottom = rect.bottom;
        int i = this.H;
        if (i == 1) {
            rect2.left = a(rect.left, z);
            rect2.top = rect.top + this.I;
            rect2.right = b(rect.right, z);
            return rect2;
        }
        if (i == 2) {
            rect2.left = rect.left + this.f8830a.getPaddingLeft();
            rect2.top = rect.top - x();
            rect2.right = rect.right - this.f8830a.getPaddingRight();
            return rect2;
        }
        rect2.left = a(rect.left, z);
        rect2.top = getPaddingTop();
        rect2.right = b(rect.right, z);
        return rect2;
    }

    private int a(int i, boolean z) {
        int compoundPaddingLeft = i + this.f8830a.getCompoundPaddingLeft();
        return (this.w == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.x.getMeasuredWidth()) + this.x.getPaddingLeft();
    }

    private int b(int i, boolean z) {
        int compoundPaddingRight = i - this.f8830a.getCompoundPaddingRight();
        return (this.w == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.x.getMeasuredWidth() - this.x.getPaddingRight());
    }

    private Rect b(Rect rect) {
        if (this.f8830a == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.P;
        float fB = this.f8832c.b();
        rect2.left = rect.left + this.f8830a.getCompoundPaddingLeft();
        rect2.top = a(rect, fB);
        rect2.right = rect.right - this.f8830a.getCompoundPaddingRight();
        rect2.bottom = a(rect, rect2, fB);
        return rect2;
    }

    private int a(Rect rect, float f) {
        if (y()) {
            return (int) (rect.centerY() - (f / 2.0f));
        }
        return rect.top + this.f8830a.getCompoundPaddingTop();
    }

    private int a(Rect rect, Rect rect2, float f) {
        if (y()) {
            return (int) (rect2.top + f);
        }
        return rect.bottom - this.f8830a.getCompoundPaddingBottom();
    }

    private boolean y() {
        return this.H == 1 && (Build.VERSION.SDK_INT < 16 || this.f8830a.getMinLines() <= 1);
    }

    private int z() {
        return this.H == 1 ? com.google.android.material.g.a.a(com.google.android.material.g.a.a(this, a.b.o, 0), this.N) : this.N;
    }

    private void A() {
        com.google.android.material.q.g gVar = this.D;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.F);
        if (C()) {
            this.D.a(this.J, this.M);
        }
        int iZ = z();
        this.N = iZ;
        this.D.g(ColorStateList.valueOf(iZ));
        if (this.ae == 3) {
            this.f8830a.getBackground().invalidateSelf();
        }
        B();
        invalidate();
    }

    private void B() {
        if (this.E == null) {
            return;
        }
        if (D()) {
            this.E.g(ColorStateList.valueOf(this.M));
        }
        invalidate();
    }

    private boolean C() {
        return this.H == 2 && D();
    }

    private boolean D() {
        return this.J > -1 && this.M != 0;
    }

    void c() {
        Drawable background;
        TextView textView;
        EditText editText = this.f8830a;
        if (editText == null || this.H != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (z.c(background)) {
            background = background.mutate();
        }
        if (this.j.g()) {
            background.setColorFilter(androidx.appcompat.widget.i.a(this.j.j(), PorterDuff.Mode.SRC_IN));
        } else if (this.l && (textView = this.m) != null) {
            background.setColorFilter(androidx.appcompat.widget.i.a(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            androidx.core.graphics.drawable.a.f(background);
            this.f8830a.refreshDrawableState();
        }
    }

    static class d extends androidx.e.a.a {
        public static final Parcelable.Creator<d> CREATOR = new Parcelable.ClassLoaderCreator<d>() { // from class: com.google.android.material.textfield.TextInputLayout.d.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i) {
                return new d[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f8838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f8839b;

        d(Parcelable parcelable) {
            super(parcelable);
        }

        d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8838a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f8839b = parcel.readInt() == 1;
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.f8838a, parcel, i);
            parcel.writeInt(this.f8839b ? 1 : 0);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f8838a) + "}";
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        if (this.j.g()) {
            dVar.f8838a = getError();
        }
        dVar.f8839b = I() && this.ag.isChecked();
        return dVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.a());
        setError(dVar.f8838a);
        if (dVar.f8839b) {
            this.ag.post(new Runnable() { // from class: com.google.android.material.textfield.TextInputLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    TextInputLayout.this.ag.performClick();
                    TextInputLayout.this.ag.jumpDrawablesToCurrentState();
                }
            });
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.aI = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.aI = false;
    }

    public CharSequence getError() {
        if (this.j.e()) {
            return this.j.h();
        }
        return null;
    }

    public CharSequence getHelperText() {
        if (this.j.f()) {
            return this.j.i();
        }
        return null;
    }

    public void setHintAnimationEnabled(boolean z) {
        this.aF = z;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean zE = E();
        boolean zK = K();
        if (zE || zK) {
            this.f8830a.post(new Runnable() { // from class: com.google.android.material.textfield.TextInputLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    TextInputLayout.this.f8830a.requestLayout();
                }
            });
        }
        F();
        t();
        v();
    }

    private boolean E() {
        int iMax;
        if (this.f8830a == null || this.f8830a.getMeasuredHeight() >= (iMax = Math.max(this.g.getMeasuredHeight(), this.f.getMeasuredHeight()))) {
            return false;
        }
        this.f8830a.setMinimumHeight(iMax);
        return true;
    }

    private void F() {
        EditText editText;
        if (this.r == null || (editText = this.f8830a) == null) {
            return;
        }
        this.r.setGravity(editText.getGravity());
        this.r.setPadding(this.f8830a.getCompoundPaddingLeft(), this.f8830a.getCompoundPaddingTop(), this.f8830a.getCompoundPaddingRight(), this.f8830a.getCompoundPaddingBottom());
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? androidx.appcompat.a.a.a.b(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.S.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            H();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public Drawable getStartIconDrawable() {
        return this.S.getDrawable();
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        a(this.S, onClickListener, this.ac);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.ac = onLongClickListener;
        a(this.S, onLongClickListener);
    }

    public void setStartIconVisible(boolean z) {
        if (d() != z) {
            this.S.setVisibility(z ? 0 : 8);
            t();
            K();
        }
    }

    public boolean d() {
        return this.S.getVisibility() == 0;
    }

    public void setStartIconCheckable(boolean z) {
        this.S.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.S.setContentDescription(charSequence);
        }
    }

    public CharSequence getStartIconContentDescription() {
        return this.S.getContentDescription();
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            this.U = true;
            H();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.V != mode) {
            this.V = mode;
            this.W = true;
            H();
        }
    }

    public void setEndIconMode(int i) {
        int i2 = this.ae;
        this.ae = i;
        c(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().a(this.H)) {
            getEndIconDelegate().a();
            J();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.H + " is not supported by the end icon mode " + i);
    }

    public int getEndIconMode() {
        return this.ae;
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        a(this.ag, onClickListener, this.ap);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        a(this.ar, onClickListener, this.aq);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.ap = onLongClickListener;
        a(this.ag, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.aq = onLongClickListener;
        a(this.ar, onLongClickListener);
    }

    public void setEndIconVisible(boolean z) {
        if (e() != z) {
            this.ag.setVisibility(z ? 0 : 8);
            v();
            K();
        }
    }

    public boolean e() {
        return this.h.getVisibility() == 0 && this.ag.getVisibility() == 0;
    }

    public void setEndIconActivated(boolean z) {
        this.ag.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.ag.setCheckable(z);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? androidx.appcompat.a.a.a.b(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.ag.setImageDrawable(drawable);
    }

    public Drawable getEndIconDrawable() {
        return this.ag.getDrawable();
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.ag.setContentDescription(charSequence);
        }
    }

    public CharSequence getEndIconContentDescription() {
        return this.ag.getContentDescription();
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.ai != colorStateList) {
            this.ai = colorStateList;
            this.aj = true;
            J();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.ak != mode) {
            this.ak = mode;
            this.al = true;
            J();
        }
    }

    public void a(c cVar) {
        this.ah.add(cVar);
    }

    public void a(b bVar) {
        this.ad.add(bVar);
        if (this.f8830a != null) {
            bVar.a(this);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? androidx.appcompat.a.a.a.b(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.ag.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.ag.setContentDescription(charSequence);
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.ag.getDrawable();
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.ag.getContentDescription();
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.ae != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.ai = colorStateList;
        this.aj = true;
        J();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.ak = mode;
        this.al = true;
        J();
    }

    public void setTextInputAccessibilityDelegate(a aVar) {
        EditText editText = this.f8830a;
        if (editText != null) {
            v.a(editText, aVar);
        }
    }

    CheckableImageButton getEndIconView() {
        return this.ag;
    }

    private e getEndIconDelegate() {
        e eVar = this.af.get(this.ae);
        return eVar != null ? eVar : this.af.get(0);
    }

    private void G() {
        Iterator<b> it = this.ad.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void H() {
        a(this.S, this.U, this.T, this.W, this.V);
    }

    private boolean I() {
        return this.ae != 0;
    }

    private void c(int i) {
        Iterator<c> it = this.ah.iterator();
        while (it.hasNext()) {
            it.next().a(this, i);
        }
    }

    private void b(boolean z) {
        if (z && getEndIconDrawable() != null) {
            Drawable drawableMutate = androidx.core.graphics.drawable.a.g(getEndIconDrawable()).mutate();
            androidx.core.graphics.drawable.a.a(drawableMutate, this.j.j());
            this.ag.setImageDrawable(drawableMutate);
            return;
        }
        J();
    }

    private void J() {
        a(this.ag, this.aj, this.ai, this.al, this.ak);
    }

    private boolean K() {
        boolean z;
        if (this.f8830a == null) {
            return false;
        }
        boolean z2 = true;
        if (L()) {
            int measuredWidth = this.f.getMeasuredWidth() - this.f8830a.getPaddingLeft();
            if (this.aa == null || this.ab != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.aa = colorDrawable;
                this.ab = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrB = i.b(this.f8830a);
            Drawable drawable = drawableArrB[0];
            Drawable drawable2 = this.aa;
            if (drawable != drawable2) {
                i.a(this.f8830a, drawable2, drawableArrB[1], drawableArrB[2], drawableArrB[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.aa != null) {
                Drawable[] drawableArrB2 = i.b(this.f8830a);
                i.a(this.f8830a, null, drawableArrB2[1], drawableArrB2[2], drawableArrB2[3]);
                this.aa = null;
                z = true;
            }
            z = false;
        }
        if (M()) {
            int measuredWidth2 = this.z.getMeasuredWidth() - this.f8830a.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + androidx.core.g.g.a((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrB3 = i.b(this.f8830a);
            Drawable drawable3 = this.am;
            if (drawable3 != null && this.an != measuredWidth2) {
                this.an = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                i.a(this.f8830a, drawableArrB3[0], drawableArrB3[1], this.am, drawableArrB3[3]);
            } else {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.am = colorDrawable2;
                    this.an = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrB3[2];
                Drawable drawable5 = this.am;
                if (drawable4 != drawable5) {
                    this.ao = drawableArrB3[2];
                    i.a(this.f8830a, drawableArrB3[0], drawableArrB3[1], drawable5, drawableArrB3[3]);
                } else {
                    z2 = z;
                }
            }
        } else {
            if (this.am == null) {
                return z;
            }
            Drawable[] drawableArrB4 = i.b(this.f8830a);
            if (drawableArrB4[2] == this.am) {
                i.a(this.f8830a, drawableArrB4[0], drawableArrB4[1], this.ao, drawableArrB4[3]);
            } else {
                z2 = z;
            }
            this.am = null;
        }
        return z2;
    }

    private boolean L() {
        return !(getStartIconDrawable() == null && this.w == null) && this.f.getMeasuredWidth() > 0;
    }

    private boolean M() {
        return (this.ar.getVisibility() == 0 || ((I() && e()) || this.y != null)) && this.g.getMeasuredWidth() > 0;
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.ar.getVisibility() == 0) {
            return this.ar;
        }
        if (I() && e()) {
            return this.ag;
        }
        return null;
    }

    private void a(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = androidx.core.graphics.drawable.a.g(drawable).mutate();
            if (z) {
                androidx.core.graphics.drawable.a.a(drawable, colorStateList);
            }
            if (z2) {
                androidx.core.graphics.drawable.a.a(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private static void a(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        b(checkableImageButton, onLongClickListener);
    }

    private static void a(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b(checkableImageButton, onLongClickListener);
    }

    private static void b(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zD = v.D(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zD || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zD);
        checkableImageButton.setPressable(zD);
        checkableImageButton.setLongClickable(z);
        v.b((View) checkableImageButton, z2 ? 1 : 2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f8830a;
        if (editText != null) {
            Rect rect = this.O;
            com.google.android.material.internal.b.b(this, editText, rect);
            c(rect);
            if (this.A) {
                this.f8832c.a(this.f8830a.getTextSize());
                int gravity = this.f8830a.getGravity();
                this.f8832c.b((gravity & (-113)) | 48);
                this.f8832c.a(gravity);
                this.f8832c.b(a(rect));
                this.f8832c.a(b(rect));
                this.f8832c.h();
                if (!N() || this.aE) {
                    return;
                }
                O();
            }
        }
    }

    private void c(Rect rect) {
        if (this.E != null) {
            this.E.setBounds(rect.left, rect.bottom - this.L, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        a(canvas);
        b(canvas);
    }

    private void a(Canvas canvas) {
        if (this.A) {
            this.f8832c.a(canvas);
        }
    }

    private void b(Canvas canvas) {
        com.google.android.material.q.g gVar = this.E;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.J;
            this.E.draw(canvas);
        }
    }

    private void c(boolean z) {
        ValueAnimator valueAnimator = this.aG;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.aG.cancel();
        }
        if (z && this.aF) {
            a(1.0f);
        } else {
            this.f8832c.b(1.0f);
        }
        this.aE = false;
        if (N()) {
            O();
        }
        n();
        s();
        u();
    }

    private boolean N() {
        return this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof com.google.android.material.textfield.c);
    }

    private void O() {
        if (N()) {
            RectF rectF = this.Q;
            this.f8832c.a(rectF, this.f8830a.getWidth(), this.f8830a.getGravity());
            a(rectF);
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            ((com.google.android.material.textfield.c) this.D).a(rectF);
        }
    }

    private void P() {
        if (N()) {
            ((com.google.android.material.textfield.c) this.D).b();
        }
    }

    private void a(RectF rectF) {
        rectF.left -= this.G;
        rectF.top -= this.G;
        rectF.right += this.G;
        rectF.bottom += this.G;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.aH) {
            return;
        }
        this.aH = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f8832c;
        boolean zA = aVar != null ? aVar.a(drawableState) | false : false;
        if (this.f8830a != null) {
            a(v.z(this) && isEnabled());
        }
        c();
        f();
        if (zA) {
            invalidate();
        }
        this.aH = false;
    }

    void f() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.D == null || this.H == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f8830a) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f8830a) != null && editText.isHovered());
        if (!isEnabled()) {
            this.M = this.aD;
        } else if (this.j.g()) {
            if (this.ay != null) {
                b(z2, z3);
            } else {
                this.M = this.j.j();
            }
        } else if (!this.l || (textView = this.m) == null) {
            if (z2) {
                this.M = this.ax;
            } else if (z3) {
                this.M = this.aw;
            } else {
                this.M = this.av;
            }
        } else if (this.ay != null) {
            b(z2, z3);
        } else {
            this.M = textView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null && this.j.e() && this.j.g()) {
            z = true;
        }
        setErrorIconVisible(z);
        a(this.ar, this.as);
        a(this.S, this.T);
        a(this.ag, this.ai);
        if (getEndIconDelegate().b()) {
            b(this.j.g());
        }
        if (z2 && isEnabled()) {
            this.J = this.L;
        } else {
            this.J = this.K;
        }
        if (this.H == 1) {
            if (!isEnabled()) {
                this.N = this.aA;
            } else if (z3 && !z2) {
                this.N = this.aC;
            } else if (z2) {
                this.N = this.aB;
            } else {
                this.N = this.az;
            }
        }
        A();
    }

    private void b(boolean z, boolean z2) {
        int defaultColor = this.ay.getDefaultColor();
        int colorForState = this.ay.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.ay.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.M = colorForState2;
        } else if (z2) {
            this.M = colorForState;
        } else {
            this.M = defaultColor;
        }
    }

    private void setErrorIconVisible(boolean z) {
        this.ar.setVisibility(z ? 0 : 8);
        this.h.setVisibility(z ? 8 : 0);
        v();
        if (I()) {
            return;
        }
        K();
    }

    private boolean Q() {
        return this.ar.getVisibility() == 0;
    }

    private void a(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
        Drawable drawableMutate = androidx.core.graphics.drawable.a.g(drawable).mutate();
        androidx.core.graphics.drawable.a.a(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    private void d(boolean z) {
        ValueAnimator valueAnimator = this.aG;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.aG.cancel();
        }
        if (z && this.aF) {
            a(0.0f);
        } else {
            this.f8832c.b(0.0f);
        }
        if (N() && ((com.google.android.material.textfield.c) this.D).a()) {
            P();
        }
        this.aE = true;
        p();
        s();
        u();
    }

    void a(float f) {
        if (this.f8832c.f() == f) {
            return;
        }
        if (this.aG == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.aG = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.a.a.f8237b);
            this.aG.setDuration(167L);
            this.aG.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.TextInputLayout.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TextInputLayout.this.f8832c.b(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                }
            });
        }
        this.aG.setFloatValues(this.f8832c.f(), f);
        this.aG.start();
    }

    final boolean g() {
        return this.aE;
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f8832c.g();
    }

    final float getHintCollapsedTextHeight() {
        return this.f8832c.c();
    }

    final int getErrorTextCurrentColor() {
        return this.j.j();
    }

    public static class a extends androidx.core.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextInputLayout f8837a;

        public a(TextInputLayout textInputLayout) {
            this.f8837a = textInputLayout;
        }

        @Override // androidx.core.g.a
        public void a(View view, androidx.core.g.a.c cVar) {
            super.a(view, cVar);
            EditText editText = this.f8837a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f8837a.getHint();
            CharSequence helperText = this.f8837a.getHelperText();
            CharSequence error = this.f8837a.getError();
            int counterMaxLength = this.f8837a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f8837a.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !TextUtils.isEmpty(helperText);
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z2 ? hint.toString() : BuildConfig.FLAVOR;
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(((z4 || z3) && !TextUtils.isEmpty(string)) ? ", " : BuildConfig.FLAVOR);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            if (z4) {
                helperText = error;
            } else if (!z3) {
                helperText = BuildConfig.FLAVOR;
            }
            sb2.append((Object) helperText);
            String string3 = sb2.toString();
            if (z) {
                cVar.c(text);
            } else if (!TextUtils.isEmpty(string3)) {
                cVar.c(string3);
            }
            if (!TextUtils.isEmpty(string3)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    cVar.f(string3);
                } else {
                    if (z) {
                        string3 = ((Object) text) + ", " + string3;
                    }
                    cVar.c(string3);
                }
                cVar.l(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            cVar.b(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                cVar.g(error);
            }
        }
    }
}
