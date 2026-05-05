package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
public class e extends AutoCompleteTextView implements androidx.core.g.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f688a = {R.attr.popupBackground};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f690c;

    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0008a.p);
    }

    public e(Context context, AttributeSet attributeSet, int i) {
        super(ap.a(context), attributeSet, i);
        an.a(this, getContext());
        as asVarA = as.a(getContext(), attributeSet, f688a, i, 0);
        if (asVarA.g(0)) {
            setDropDownBackgroundDrawable(asVarA.a(0));
        }
        asVarA.b();
        f fVar = new f(this);
        this.f689b = fVar;
        fVar.a(attributeSet, i);
        u uVar = new u(this);
        this.f690c = uVar;
        uVar.a(attributeSet, i);
        uVar.b();
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(androidx.appcompat.a.a.a.b(getContext(), i));
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        f fVar = this.f689b;
        if (fVar != null) {
            fVar.a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        f fVar = this.f689b;
        if (fVar != null) {
            fVar.a(drawable);
        }
    }

    @Override // androidx.core.g.u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        f fVar = this.f689b;
        if (fVar != null) {
            fVar.a(colorStateList);
        }
    }

    @Override // androidx.core.g.u
    public ColorStateList getSupportBackgroundTintList() {
        f fVar = this.f689b;
        if (fVar != null) {
            return fVar.a();
        }
        return null;
    }

    @Override // androidx.core.g.u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        f fVar = this.f689b;
        if (fVar != null) {
            fVar.a(mode);
        }
    }

    @Override // androidx.core.g.u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        f fVar = this.f689b;
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        f fVar = this.f689b;
        if (fVar != null) {
            fVar.c();
        }
        u uVar = this.f690c;
        if (uVar != null) {
            uVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        u uVar = this.f690c;
        if (uVar != null) {
            uVar.a(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return j.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.a(this, callback));
    }
}
