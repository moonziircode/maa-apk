package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.as;
import androidx.core.g.v;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RadioButton f379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f380d;
    private CheckBox e;
    private TextView f;
    private ImageView g;
    private ImageView h;
    private LinearLayout i;
    private Drawable j;
    private int k;
    private Context l;
    private boolean m;
    private Drawable n;
    private boolean o;
    private LayoutInflater p;
    private boolean q;

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0008a.D);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        as asVarA = as.a(getContext(), attributeSet, a.j.bW, i, 0);
        this.j = asVarA.a(a.j.bY);
        this.k = asVarA.g(a.j.bX, -1);
        this.m = asVarA.a(a.j.bZ, false);
        this.l = context;
        this.n = asVarA.a(a.j.ca);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, a.C0008a.A, 0);
        this.o = typedArrayObtainStyledAttributes.hasValue(0);
        asVarA.b();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        v.a(this, this.j);
        TextView textView = (TextView) findViewById(a.f.O);
        this.f380d = textView;
        int i = this.k;
        if (i != -1) {
            textView.setTextAppearance(this.l, i);
        }
        this.f = (TextView) findViewById(a.f.H);
        ImageView imageView = (ImageView) findViewById(a.f.K);
        this.g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.h = (ImageView) findViewById(a.f.r);
        this.i = (LinearLayout) findViewById(a.f.l);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(i iVar, int i) {
        this.f377a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.a((n.a) this));
        setCheckable(iVar.isCheckable());
        a(iVar.f(), iVar.d());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    private void a(View view) {
        a(view, -1);
    }

    private void a(View view, int i) {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    public void setForceShowIcon(boolean z) {
        this.q = z;
        this.m = z;
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f380d.setText(charSequence);
            if (this.f380d.getVisibility() != 0) {
                this.f380d.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f380d.getVisibility() != 8) {
            this.f380d.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f377a;
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z && this.f379c == null && this.e == null) {
            return;
        }
        if (this.f377a.g()) {
            if (this.f379c == null) {
                c();
            }
            compoundButton = this.f379c;
            compoundButton2 = this.e;
        } else {
            if (this.e == null) {
                d();
            }
            compoundButton = this.e;
            compoundButton2 = this.f379c;
        }
        if (z) {
            compoundButton.setChecked(this.f377a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f379c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.f377a.g()) {
            if (this.f379c == null) {
                c();
            }
            compoundButton = this.f379c;
        } else {
            if (this.e == null) {
                d();
            }
            compoundButton = this.e;
        }
        compoundButton.setChecked(z);
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public void a(boolean z, char c2) {
        int i = (z && this.f377a.f()) ? 0 : 8;
        if (i == 0) {
            this.f.setText(this.f377a.e());
        }
        if (this.f.getVisibility() != i) {
            this.f.setVisibility(i);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f377a.i() || this.q;
        if (z || this.m) {
            ImageView imageView = this.f378b;
            if (imageView == null && drawable == null && !this.m) {
                return;
            }
            if (imageView == null) {
                b();
            }
            if (drawable != null || this.m) {
                ImageView imageView2 = this.f378b;
                if (!z) {
                    drawable = null;
                }
                imageView2.setImageDrawable(drawable);
                if (this.f378b.getVisibility() != 0) {
                    this.f378b.setVisibility(0);
                    return;
                }
                return;
            }
            this.f378b.setVisibility(8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f378b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f378b.getLayoutParams();
            if (layoutParams.height > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = layoutParams.height;
            }
        }
        super.onMeasure(i, i2);
    }

    private void b() {
        ImageView imageView = (ImageView) getInflater().inflate(a.g.j, (ViewGroup) this, false);
        this.f378b = imageView;
        a(imageView, 0);
    }

    private void c() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(a.g.l, (ViewGroup) this, false);
        this.f379c = radioButton;
        a(radioButton);
    }

    private void d() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(a.g.i, (ViewGroup) this, false);
        this.e = checkBox;
        a(checkBox);
    }

    private LayoutInflater getInflater() {
        if (this.p == null) {
            this.p = LayoutInflater.from(getContext());
        }
        return this.p;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility((this.o || !z) ? 8 : 0);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        rect.top += this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }
}
