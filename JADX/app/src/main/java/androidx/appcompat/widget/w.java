package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: loaded from: classes.dex */
public class w extends ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f764a;

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        an.a(this, getContext());
        u uVar = new u(this);
        this.f764a = uVar;
        uVar.a(attributeSet, i);
    }
}
