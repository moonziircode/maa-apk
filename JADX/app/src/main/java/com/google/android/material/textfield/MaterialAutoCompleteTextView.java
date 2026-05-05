package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import androidx.appcompat.widget.ad;
import com.google.android.material.a;
import com.google.android.material.internal.k;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class MaterialAutoCompleteTextView extends androidx.appcompat.widget.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad f8823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AccessibilityManager f8824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f8825c;

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f8197a);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, 0), attributeSet, i);
        this.f8825c = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayA = k.a(context2, attributeSet, a.l.ck, i, a.k.e, new int[0]);
        if (typedArrayA.hasValue(a.l.cl) && typedArrayA.getInt(a.l.cl, 0) == 0) {
            setKeyListener(null);
        }
        this.f8824b = (AccessibilityManager) context2.getSystemService("accessibility");
        ad adVar = new ad(context2);
        this.f8823a = adVar;
        adVar.a(true);
        adVar.b(this);
        adVar.i(2);
        adVar.a(getAdapter());
        adVar.a(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.textfield.MaterialAutoCompleteTextView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                MaterialAutoCompleteTextView.this.a(i2 < 0 ? MaterialAutoCompleteTextView.this.f8823a.o() : MaterialAutoCompleteTextView.this.getAdapter().getItem(i2));
                AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i2 < 0) {
                        view = MaterialAutoCompleteTextView.this.f8823a.r();
                        i2 = MaterialAutoCompleteTextView.this.f8823a.p();
                        j = MaterialAutoCompleteTextView.this.f8823a.q();
                    }
                    onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f8823a.g(), view, i2, j);
                }
                MaterialAutoCompleteTextView.this.f8823a.d();
            }
        });
        typedArrayA.recycle();
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        AccessibilityManager accessibilityManager;
        if (getInputType() == 0 && (accessibilityManager = this.f8824b) != null && accessibilityManager.isTouchExplorationEnabled()) {
            this.f8823a.a_();
        } else {
            super.showDropDown();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f8823a.a(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null && textInputLayoutB.a() && super.getHint() == null && com.google.android.material.internal.e.a()) {
            setHint(BuildConfig.FLAVOR);
        }
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutB = b();
        if (textInputLayoutB != null && textInputLayoutB.a()) {
            return textInputLayoutB.getHint();
        }
        return super.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    private int a() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutB = b();
        int i = 0;
        if (adapter == null || textInputLayoutB == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f8823a.p()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutB);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableB = this.f8823a.b();
        if (drawableB != null) {
            drawableB.getPadding(this.f8825c);
            iMax += this.f8825c.left + this.f8825c.right;
        }
        return iMax + textInputLayoutB.getEndIconView().getMeasuredWidth();
    }

    private TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends ListAdapter & Filterable> void a(Object obj) {
        if (Build.VERSION.SDK_INT >= 17) {
            setText(convertSelectionToString(obj), false);
            return;
        }
        ListAdapter adapter = getAdapter();
        setAdapter(null);
        setText(convertSelectionToString(obj));
        setAdapter(adapter);
    }
}
