package id.anteraja.maa.common.utils.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002-.B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0017J0\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u00102\b\u0010)\u001a\u0004\u0018\u00010\u00102\b\u0010*\u001a\u0004\u0018\u00010\u00102\b\u0010+\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eR\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "actionX", "Ljava/lang/Integer;", "actionY", "clickListener", "Lid/anteraja/maa/common/utils/ui/FontEditText$DrawableClickListener;", "drawableLeft", "Landroid/graphics/drawable/Drawable;", "drawableRight", "pasteTextListeners", "Ljava/util/ArrayList;", "Lid/anteraja/maa/common/utils/ui/FontEditText$PasteTextListener;", "Lkotlin/collections/ArrayList;", "getPasteTextListeners", "()Ljava/util/ArrayList;", "setPasteTextListeners", "(Ljava/util/ArrayList;)V", "addPasteTextListener", BuildConfig.FLAVOR, "listener", "init", "onTextContextMenuItem", BuildConfig.FLAVOR, "id", "onTextCopy", "onTextCut", "onTextPaste", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setCompoundDrawables", "left", "top", "right", "bottom", "setDrawableClickListener", "DrawableClickListener", "PasteTextListener", "common_release"}, k = 1, mv = {1, 1, 15})
public final class FontEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f16629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f16630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f16631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f16632d;
    private a e;
    private ArrayList<b> f;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontEditText$DrawableClickListener;", BuildConfig.FLAVOR, "onClick", BuildConfig.FLAVOR, "target", "Lid/anteraja/maa/common/utils/ui/FontEditText$DrawableClickListener$DrawablePosition;", "DrawablePosition", "common_release"}, k = 1, mv = {1, 1, 15})
    public interface a {

        /* JADX INFO: renamed from: id.anteraja.maa.common.utils.ui.FontEditText$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontEditText$DrawableClickListener$DrawablePosition;", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "common_release"}, k = 1, mv = {1, 1, 15})
        public enum EnumC0250a {
            LEFT,
            RIGHT
        }

        void a(EnumC0250a enumC0250a);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lid/anteraja/maa/common/utils/ui/FontEditText$PasteTextListener;", BuildConfig.FLAVOR, "onUpdate", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a();
    }

    private final void a() {
    }

    private final void b() {
    }

    public final ArrayList<b> getPasteTextListeners() {
        return this.f;
    }

    public final void setPasteTextListeners(ArrayList<b> arrayList) {
        this.f = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.c(context, "context");
        j.c(attributeSet, "attrs");
        a(attributeSet);
        this.f = new ArrayList<>();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        if (left != null) {
            this.f16629a = left;
        }
        if (right != null) {
            this.f16630b = right;
        }
        super.setCompoundDrawables(left, top, right, bottom);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        a aVar;
        a aVar2;
        j.c(event, "event");
        if (event.getAction() == 0) {
            this.f16631c = Integer.valueOf((int) event.getX());
            this.f16632d = Integer.valueOf((int) event.getY());
            Drawable drawable = this.f16629a;
            if (drawable != null) {
                if (drawable == null) {
                    j.a();
                }
                Rect bounds = drawable.getBounds();
                Resources resources = getResources();
                j.a((Object) resources, "resources");
                int i = (int) (((double) (13 * resources.getDisplayMetrics().density)) + 0.5d);
                Integer num = this.f16631c;
                if (num == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                int iIntValue = num.intValue();
                Integer num2 = this.f16632d;
                if (num2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                int iIntValue2 = num2.intValue();
                if (bounds == null) {
                    j.a();
                }
                Integer num3 = this.f16631c;
                if (num3 == null) {
                    j.a();
                }
                int iIntValue3 = num3.intValue();
                Integer num4 = this.f16632d;
                if (num4 == null) {
                    j.a();
                }
                if (!bounds.contains(iIntValue3, num4.intValue())) {
                    Integer num5 = this.f16631c;
                    if (num5 == null) {
                        j.a();
                    }
                    iIntValue = num5.intValue() - i;
                    Integer num6 = this.f16632d;
                    if (num6 == null) {
                        j.a();
                    }
                    iIntValue2 = num6.intValue() - i;
                    if (iIntValue <= 0) {
                        Integer num7 = this.f16631c;
                        if (num7 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                        }
                        iIntValue = num7.intValue();
                    }
                    if (iIntValue2 <= 0) {
                        Integer num8 = this.f16632d;
                        if (num8 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                        }
                        iIntValue2 = num8.intValue();
                    }
                    if (iIntValue < iIntValue2) {
                        iIntValue2 = iIntValue;
                    }
                }
                if (bounds.contains(iIntValue, iIntValue2) && (aVar2 = this.e) != null) {
                    if (aVar2 == null) {
                        j.a();
                    }
                    aVar2.a(a.EnumC0250a.LEFT);
                    event.setAction(3);
                    return false;
                }
            }
            Drawable drawable2 = this.f16630b;
            if (drawable2 != null) {
                if (drawable2 == null) {
                    j.a();
                }
                Rect bounds2 = drawable2.getBounds();
                Integer num9 = this.f16631c;
                if (num9 == null) {
                    j.a();
                }
                int iIntValue4 = num9.intValue() + 50;
                Integer num10 = this.f16632d;
                if (num10 == null) {
                    j.a();
                }
                int iIntValue5 = num10.intValue() - 50;
                int width = getWidth() - iIntValue4;
                if (width <= 0) {
                    width += 50;
                }
                if (iIntValue5 <= 0) {
                    Integer num11 = this.f16632d;
                    if (num11 == null) {
                        j.a();
                    }
                    iIntValue5 = num11.intValue();
                }
                if (bounds2 == null) {
                    j.a();
                }
                if (bounds2.contains(width, iIntValue5) && (aVar = this.e) != null) {
                    if (aVar == null) {
                        j.a();
                    }
                    aVar.a(a.EnumC0250a.RIGHT);
                    event.setAction(3);
                    return false;
                }
                return super.onTouchEvent(event);
            }
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(id2);
        switch (id2) {
            case R.id.cut:
                a();
                return zOnTextContextMenuItem;
            case R.id.copy:
                b();
                return zOnTextContextMenuItem;
            case R.id.paste:
                c();
                return zOnTextContextMenuItem;
            default:
                return zOnTextContextMenuItem;
        }
    }

    private final void c() {
        ArrayList<b> arrayList = this.f;
        if (arrayList == null) {
            j.a();
        }
        Iterator<b> it = arrayList.iterator();
        j.a((Object) it, "pasteTextListeners!!.iterator()");
        while (it.hasNext()) {
            it.next().a();
        }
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
        this.e = aVar;
    }
}
