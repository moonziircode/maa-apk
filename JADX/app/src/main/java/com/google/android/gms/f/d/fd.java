package com.google.android.gms.f.d;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class fd implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fb<?, ?> f5579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f5580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Object> f5581c = new ArrayList();

    fd() {
    }

    private final byte[] b() throws IOException {
        byte[] bArr = new byte[a()];
        a(ey.a(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final fd clone() {
        Object objClone;
        fd fdVar = new fd();
        try {
            fdVar.f5579a = this.f5579a;
            List<Object> list = this.f5581c;
            if (list == null) {
                fdVar.f5581c = null;
            } else {
                fdVar.f5581c.addAll(list);
            }
            Object obj = this.f5580b;
            if (obj != null) {
                if (obj instanceof ff) {
                    objClone = (ff) ((ff) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        fdVar.f5580b = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof ff[]) {
                        ff[] ffVarArr = (ff[]) obj;
                        ff[] ffVarArr2 = new ff[ffVarArr.length];
                        fdVar.f5580b = ffVarArr2;
                        while (i < ffVarArr.length) {
                            ffVarArr2[i] = (ff) ffVarArr[i].clone();
                            i++;
                        }
                    }
                }
                fdVar.f5580b = objClone;
            }
            return fdVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    final int a() {
        if (this.f5580b != null) {
            throw new NoSuchMethodError();
        }
        Iterator<Object> it = this.f5581c.iterator();
        if (!it.hasNext()) {
            return 0;
        }
        it.next();
        throw new NoSuchMethodError();
    }

    final void a(ey eyVar) throws IOException {
        if (this.f5580b != null) {
            throw new NoSuchMethodError();
        }
        Iterator<Object> it = this.f5581c.iterator();
        if (it.hasNext()) {
            it.next();
            throw new NoSuchMethodError();
        }
    }

    public final boolean equals(Object obj) {
        List<Object> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fd)) {
            return false;
        }
        fd fdVar = (fd) obj;
        if (this.f5580b == null || fdVar.f5580b == null) {
            List<Object> list2 = this.f5581c;
            if (list2 != null && (list = fdVar.f5581c) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(b(), fdVar.b());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        fb<?, ?> fbVar = this.f5579a;
        if (fbVar != fdVar.f5579a) {
            return false;
        }
        if (!fbVar.f5574a.isArray()) {
            return this.f5580b.equals(fdVar.f5580b);
        }
        Object obj2 = this.f5580b;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) fdVar.f5580b) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) fdVar.f5580b) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) fdVar.f5580b) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) fdVar.f5580b) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) fdVar.f5580b) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) fdVar.f5580b) : Arrays.deepEquals((Object[]) obj2, (Object[]) fdVar.f5580b);
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(b()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
