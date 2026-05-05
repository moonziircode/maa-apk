package com.esafirm.imagepicker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.g.v;
import com.esafirm.imagepicker.a;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00132\b\b\u0001\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u0007J\u0018\u0010\u001c\u001a\u00020\u00132\b\b\u0001\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019R\u001c\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/esafirm/imagepicker/view/SnackBarView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "btnAction", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "getBtnAction", "()Landroid/widget/Button;", "txtCaption", "Landroid/widget/TextView;", "getTxtCaption", "()Landroid/widget/TextView;", "hide", BuildConfig.FLAVOR, "runnable", "Ljava/lang/Runnable;", "setOnActionClickListener", "textId", "onClickListener", "Landroid/view/View$OnClickListener;", "setText", "textResId", "show", "Companion", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class SnackBarView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4556a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Interpolator f4557b = new androidx.g.a.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f4558c;

    public SnackBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public View a(int i) {
        if (this.f4558c == null) {
            this.f4558c = new HashMap();
        }
        View view = (View) this.f4558c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f4558c.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ SnackBarView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? (AttributeSet) null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        j.d(context, "context");
        RelativeLayout.inflate(context, a.d.e, this);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(a.C0112a.f4443c);
        setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        if (isInEditMode()) {
            return;
        }
        setTranslationY(context.getResources().getDimensionPixelSize(a.C0112a.f4441a));
        setAlpha(0.0f);
    }

    private final TextView getTxtCaption() {
        return (TextView) a(a.c.e);
    }

    private final Button getBtnAction() {
        return (Button) a(a.c.f4451d);
    }

    public final void setText(int textResId) {
        TextView txtCaption = getTxtCaption();
        if (txtCaption != null) {
            txtCaption.setText(textResId);
        }
    }

    public final void a(int i, View.OnClickListener onClickListener) {
        j.d(onClickListener, "onClickListener");
        if (i == 0) {
            i = a.f.h;
        }
        if (getBtnAction() != null) {
            setText(i);
            setOnClickListener(new b(i, onClickListener));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "onClick", "com/esafirm/imagepicker/view/SnackBarView$setOnActionClickListener$1$1"}, k = 3, mv = {1, 4, 0})
    static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f4561c;

        b(int i, View.OnClickListener onClickListener) {
            this.f4560b = i;
            this.f4561c = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(final View view) {
            SnackBarView.this.a(new Runnable() { // from class: com.esafirm.imagepicker.view.SnackBarView.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.f4561c.onClick(view);
                }
            });
        }
    }

    public final void b(int i, View.OnClickListener onClickListener) {
        j.d(onClickListener, "onClickListener");
        setText(i);
        a(0, onClickListener);
        v.m(this).b(0.0f).a(200).a(f4557b).a(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Runnable runnable) {
        v.m(this).b(getHeight()).a(200).a(0.5f).a(runnable);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/esafirm/imagepicker/view/SnackBarView$Companion;", BuildConfig.FLAVOR, "()V", "ANIM_DURATION", BuildConfig.FLAVOR, "INTERPOLATOR", "Landroid/view/animation/Interpolator;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
