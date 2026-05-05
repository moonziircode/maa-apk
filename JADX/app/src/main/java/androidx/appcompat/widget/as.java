package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.b.f;

/* JADX INFO: loaded from: classes.dex */
public class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f644c;

    public static as a(Context context, AttributeSet attributeSet, int[] iArr) {
        return new as(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static as a(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new as(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static as a(Context context, int i, int[] iArr) {
        return new as(context, context.obtainStyledAttributes(i, iArr));
    }

    private as(Context context, TypedArray typedArray) {
        this.f642a = context;
        this.f643b = typedArray;
    }

    public TypedArray a() {
        return this.f643b;
    }

    public Drawable a(int i) {
        int resourceId;
        if (this.f643b.hasValue(i) && (resourceId = this.f643b.getResourceId(i, 0)) != 0) {
            return androidx.appcompat.a.a.a.b(this.f642a, resourceId);
        }
        return this.f643b.getDrawable(i);
    }

    public Drawable b(int i) {
        int resourceId;
        if (!this.f643b.hasValue(i) || (resourceId = this.f643b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return i.b().a(this.f642a, resourceId, true);
    }

    public Typeface a(int i, int i2, f.a aVar) {
        int resourceId = this.f643b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f644c == null) {
            this.f644c = new TypedValue();
        }
        return androidx.core.content.b.f.a(this.f642a, resourceId, this.f644c, i2, aVar);
    }

    public CharSequence c(int i) {
        return this.f643b.getText(i);
    }

    public String d(int i) {
        return this.f643b.getString(i);
    }

    public boolean a(int i, boolean z) {
        return this.f643b.getBoolean(i, z);
    }

    public int a(int i, int i2) {
        return this.f643b.getInt(i, i2);
    }

    public float a(int i, float f) {
        return this.f643b.getFloat(i, f);
    }

    public int b(int i, int i2) {
        return this.f643b.getColor(i, i2);
    }

    public ColorStateList e(int i) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f643b.hasValue(i) || (resourceId = this.f643b.getResourceId(i, 0)) == 0 || (colorStateListA = androidx.appcompat.a.a.a.a(this.f642a, resourceId)) == null) ? this.f643b.getColorStateList(i) : colorStateListA;
    }

    public int c(int i, int i2) {
        return this.f643b.getInteger(i, i2);
    }

    public float b(int i, float f) {
        return this.f643b.getDimension(i, f);
    }

    public int d(int i, int i2) {
        return this.f643b.getDimensionPixelOffset(i, i2);
    }

    public int e(int i, int i2) {
        return this.f643b.getDimensionPixelSize(i, i2);
    }

    public int f(int i, int i2) {
        return this.f643b.getLayoutDimension(i, i2);
    }

    public int g(int i, int i2) {
        return this.f643b.getResourceId(i, i2);
    }

    public CharSequence[] f(int i) {
        return this.f643b.getTextArray(i);
    }

    public boolean g(int i) {
        return this.f643b.hasValue(i);
    }

    public void b() {
        this.f643b.recycle();
    }
}
