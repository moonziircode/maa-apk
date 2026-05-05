package id.anteraja.maa.common.utils.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J0\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"R\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "actionX", "Ljava/lang/Integer;", "actionY", "clickListener", "Lid/anteraja/maa/common/utils/ui/FontTextView$DrawableClickListener;", "drawableBottom", "Landroid/graphics/drawable/Drawable;", "drawableLeft", "drawableRight", "init", BuildConfig.FLAVOR, "onTouchEvent", BuildConfig.FLAVOR, "event", "Landroid/view/MotionEvent;", "setCompoundDrawablesRelative", "start", "top", "end", "bottom", "setDrawableClickListener", "listener", "setFontName", "fontName", BuildConfig.FLAVOR, "DrawableClickListener", "common_release"}, k = 1, mv = {1, 1, 15})
public final class FontTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f16636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f16637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f16638c;
    private Integer e;
    private Integer f;
    private a g;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontTextView$DrawableClickListener;", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "target", "Lid/anteraja/maa/common/utils/ui/FontTextView$DrawableClickListener$DrawablePosition;", "DrawablePosition", "common_release"}, k = 1, mv = {1, 1, 15})
    public interface a {

        /* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.FontTextView$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontTextView$DrawableClickListener$DrawablePosition;", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "common_release"}, k = 1, mv = {1, 1, 15})
        public enum EnumC0251a {
            LEFT,
            RIGHT
        }

        void a(EnumC0251a enumC0251a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.c(context, "context");
        j.c(attributeSet, "attrs");
        a(attributeSet);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable start, Drawable top, Drawable end, Drawable bottom) {
        if (start != null) {
            this.f16636a = start;
        }
        if (end != null) {
            this.f16637b = end;
        }
        if (bottom != null) {
            this.f16638c = bottom;
        }
        super.setCompoundDrawablesRelative(start, top, end, bottom);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        a aVar;
        a aVar2;
        j.c(event, "event");
        if (event.getAction() == 0) {
            this.e = Integer.valueOf((int) event.getX());
            this.f = Integer.valueOf((int) event.getY());
            Drawable drawable = this.f16636a;
            if (drawable != null) {
                if (drawable == null) {
                    j.a();
                }
                Rect bounds = drawable.getBounds();
                Resources resources = getResources();
                j.a((Object) resources, "resources");
                int i = (int) (((double) (13 * resources.getDisplayMetrics().density)) + 0.5d);
                Integer num = this.e;
                if (num == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                int iIntValue = num.intValue();
                Integer num2 = this.f;
                if (num2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                int iIntValue2 = num2.intValue();
                if (bounds == null) {
                    j.a();
                }
                Integer num3 = this.e;
                if (num3 == null) {
                    j.a();
                }
                int iIntValue3 = num3.intValue();
                Integer num4 = this.f;
                if (num4 == null) {
                    j.a();
                }
                if (!bounds.contains(iIntValue3, num4.intValue())) {
                    Integer num5 = this.e;
                    if (num5 == null) {
                        j.a();
                    }
                    iIntValue = num5.intValue() - i;
                    Integer num6 = this.f;
                    if (num6 == null) {
                        j.a();
                    }
                    iIntValue2 = num6.intValue() - i;
                    if (iIntValue <= 0) {
                        Integer num7 = this.e;
                        if (num7 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                        }
                        iIntValue = num7.intValue();
                    }
                    if (iIntValue2 <= 0) {
                        Integer num8 = this.f;
                        if (num8 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                        }
                        iIntValue2 = num8.intValue();
                    }
                    if (iIntValue < iIntValue2) {
                        iIntValue2 = iIntValue;
                    }
                }
                if (bounds.contains(iIntValue, iIntValue2) && (aVar2 = this.g) != null) {
                    if (aVar2 == null) {
                        j.a();
                    }
                    aVar2.a(a.EnumC0251a.LEFT);
                    event.setAction(3);
                    return false;
                }
            }
            Drawable drawable2 = this.f16637b;
            if (drawable2 != null) {
                if (drawable2 == null) {
                    j.a();
                }
                Rect bounds2 = drawable2.getBounds();
                Integer num9 = this.e;
                if (num9 == null) {
                    j.a();
                }
                int iIntValue4 = num9.intValue() + 50;
                Integer num10 = this.f;
                if (num10 == null) {
                    j.a();
                }
                int iIntValue5 = num10.intValue() - 50;
                int width = getWidth() - iIntValue4;
                if (width <= 0) {
                    width += 50;
                }
                if (iIntValue5 <= 0) {
                    Integer num11 = this.f;
                    if (num11 == null) {
                        j.a();
                    }
                    iIntValue5 = num11.intValue();
                }
                if (bounds2 == null) {
                    j.a();
                }
                if (bounds2.contains(width, iIntValue5) && (aVar = this.g) != null) {
                    if (aVar == null) {
                        j.a();
                    }
                    aVar.a(a.EnumC0251a.RIGHT);
                    event.setAction(3);
                    return false;
                }
                return super.onTouchEvent(event);
            }
        }
        return super.onTouchEvent(event);
    }

    private final void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a.f.K);
        String string = typedArrayObtainStyledAttributes.getString(a.f.L);
        if (string != null) {
            Context context = getContext();
            j.a((Object) context, "context");
            setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/" + string));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setDrawableClickListener(a aVar) {
        j.c(aVar, "listener");
        this.g = aVar;
    }

    public final void setFontName(String fontName) {
        j.c(fontName, "fontName");
        Context context = getContext();
        j.a((Object) context, "context");
        setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/" + fontName));
    }
}
