package androidx.o;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class h<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Property<T, PointF> f2939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathMeasure f2940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f2941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f2942d;
    private final PointF e;
    private float f;

    h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f2942d = new float[2];
        this.e = new PointF();
        this.f2939a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f2940b = pathMeasure;
        this.f2941c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void set(T t, Float f) {
        this.f = f.floatValue();
        this.f2940b.getPosTan(this.f2941c * f.floatValue(), this.f2942d, null);
        this.e.x = this.f2942d[0];
        this.e.y = this.f2942d[1];
        this.f2939a.set(t, this.e);
    }
}
