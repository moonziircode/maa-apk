package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements androidx.core.g.u, androidx.core.widget.b, androidx.core.widget.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f488b;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0008a.q);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(ap.a(context), attributeSet, i);
        an.a(this, getContext());
        f fVar = new f(this);
        this.f487a = fVar;
        fVar.a(attributeSet, i);
        u uVar = new u(this);
        this.f488b = uVar;
        uVar.a(attributeSet, i);
        uVar.b();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        f fVar = this.f487a;
        if (fVar != null) {
            fVar.a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        f fVar = this.f487a;
        if (fVar != null) {
            fVar.a(drawable);
        }
    }

    @Override // androidx.core.g.u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        f fVar = this.f487a;
        if (fVar != null) {
            fVar.a(colorStateList);
        }
    }

    @Override // androidx.core.g.u
    public ColorStateList getSupportBackgroundTintList() {
        f fVar = this.f487a;
        if (fVar != null) {
            return fVar.a();
        }
        return null;
    }

    @Override // androidx.core.g.u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        f fVar = this.f487a;
        if (fVar != null) {
            fVar.a(mode);
        }
    }

    @Override // androidx.core.g.u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        f fVar = this.f487a;
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        f fVar = this.f487a;
        if (fVar != null) {
            fVar.c();
        }
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(context, i);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (f2176d) {
            super.setTextSize(i, f);
            return;
        }
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(i, f);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.f488b == null || f2176d || !this.f488b.d()) {
            return;
        }
        this.f488b.c();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (f2176d) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (f2176d) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (f2176d) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (f2176d) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        u uVar = this.f488b;
        if (uVar != null) {
            return uVar.e();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (f2176d) {
            return super.getAutoSizeStepGranularity();
        }
        u uVar = this.f488b;
        if (uVar != null) {
            return uVar.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (f2176d) {
            return super.getAutoSizeMinTextSize();
        }
        u uVar = this.f488b;
        if (uVar != null) {
            return uVar.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (f2176d) {
            return super.getAutoSizeMaxTextSize();
        }
        u uVar = this.f488b;
        if (uVar != null) {
            return uVar.h();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (f2176d) {
            return super.getAutoSizeTextAvailableSizes();
        }
        u uVar = this.f488b;
        return uVar != null ? uVar.i() : new int[0];
    }

    public void setSupportAllCaps(boolean z) {
        u uVar = this.f488b;
        if (uVar != null) {
            uVar.a(z);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.a(this, callback));
    }

    @Override // androidx.core.widget.k
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f488b.a(colorStateList);
        this.f488b.b();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f488b.j();
    }

    @Override // androidx.core.widget.k
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f488b.a(mode);
        this.f488b.b();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f488b.k();
    }
}
