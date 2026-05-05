package com.bumptech.glide.load.b.a;

import android.graphics.Bitmap;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class n implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Bitmap.Config[] f4008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Bitmap.Config[] f4009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Bitmap.Config[] f4010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f4011d;
    private static final Bitmap.Config[] e;
    private final b f = new b();
    private final h<a, Bitmap> g = new h<>();
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> h = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f4008a = configArr;
        f4009b = configArr;
        f4010c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f4011d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.b.a.l
    public void a(Bitmap bitmap) {
        a aVarA = this.f.a(com.bumptech.glide.h.k.a(bitmap), bitmap.getConfig());
        this.g.a(aVarA, bitmap);
        NavigableMap<Integer, Integer> navigableMapA = a(bitmap.getConfig());
        Integer num = (Integer) navigableMapA.get(Integer.valueOf(aVarA.f4013a));
        navigableMapA.put(Integer.valueOf(aVarA.f4013a), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.bumptech.glide.load.b.a.l
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        a aVarB = b(com.bumptech.glide.h.k.a(i, i2, config), config);
        Bitmap bitmapA = this.g.a(aVarB);
        if (bitmapA != null) {
            a(Integer.valueOf(aVarB.f4013a), bitmapA);
            bitmapA.reconfigure(i, i2, config);
        }
        return bitmapA;
    }

    private a b(int i, Bitmap.Config config) {
        a aVarA = this.f.a(i, config);
        for (Bitmap.Config config2 : b(config)) {
            Integer numCeilingKey = a(config2).ceilingKey(Integer.valueOf(i));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i * 8) {
                if (numCeilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return aVarA;
                        }
                    } else if (config2.equals(config)) {
                        return aVarA;
                    }
                }
                this.f.a(aVarA);
                return this.f.a(numCeilingKey.intValue(), config2);
            }
        }
        return aVarA;
    }

    @Override // com.bumptech.glide.load.b.a.l
    public Bitmap a() {
        Bitmap bitmapA = this.g.a();
        if (bitmapA != null) {
            a(Integer.valueOf(com.bumptech.glide.h.k.a(bitmapA)), bitmapA);
        }
        return bitmapA;
    }

    private void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapA = a(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapA.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + b(bitmap) + ", this: " + this);
        }
        if (num2.intValue() == 1) {
            navigableMapA.remove(num);
        } else {
            navigableMapA.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    private NavigableMap<Integer, Integer> a(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.h.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.h.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.b.a.l
    public String b(Bitmap bitmap) {
        return a(com.bumptech.glide.h.k.a(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.b.a.l
    public String b(int i, int i2, Bitmap.Config config) {
        return a(com.bumptech.glide.h.k.a(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.b.a.l
    public int c(Bitmap bitmap) {
        return com.bumptech.glide.h.k.a(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), BuildConfig.FLAVOR);
        }
        sb.append(")}");
        return sb.toString();
    }

    static class b extends d<a> {
        b() {
        }

        public a a(int i, Bitmap.Config config) {
            a aVarC = c();
            aVarC.a(i, config);
            return aVarC;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.b.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a(this);
        }
    }

    static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f4014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f4015c;

        public a(b bVar) {
            this.f4014b = bVar;
        }

        public void a(int i, Bitmap.Config config) {
            this.f4013a = i;
            this.f4015c = config;
        }

        @Override // com.bumptech.glide.load.b.a.m
        public void a() {
            this.f4014b.a(this);
        }

        public String toString() {
            return n.a(this.f4013a, this.f4015c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4013a == aVar.f4013a && com.bumptech.glide.h.k.a(this.f4015c, aVar.f4015c);
        }

        public int hashCode() {
            int i = this.f4013a * 31;
            Bitmap.Config config = this.f4015c;
            return i + (config != null ? config.hashCode() : 0);
        }
    }

    static String a(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    private static Bitmap.Config[] b(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f4009b;
        }
        int i = AnonymousClass1.f4012a[config.ordinal()];
        if (i == 1) {
            return f4008a;
        }
        if (i == 2) {
            return f4010c;
        }
        if (i != 3) {
            return i != 4 ? new Bitmap.Config[]{config} : e;
        }
        return f4011d;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.b.a.n$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4012a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f4012a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4012a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4012a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4012a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
