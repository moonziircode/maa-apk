package org.apache.b.a;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import org.apache.b.a.d;

/* JADX INFO: loaded from: classes2.dex */
public class u extends ZipEntry implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f18275a = new byte[0];
    private static final v[] l = new v[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f18277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18278d;
    private int e;
    private long f;
    private v[] g;
    private l h;
    private String i;
    private byte[] j;
    private f k;

    public u(String str) {
        super(str);
        this.f18276b = -1;
        this.f18277c = -1L;
        this.f18278d = 0;
        this.e = 0;
        this.f = 0L;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = new f();
        a(str);
    }

    protected u() {
        this(BuildConfig.FLAVOR);
    }

    @Override // java.util.zip.ZipEntry
    public Object clone() {
        u uVar = (u) super.clone();
        uVar.a(a());
        uVar.a(b());
        uVar.a(m());
        return uVar;
    }

    @Override // java.util.zip.ZipEntry
    public int getMethod() {
        return this.f18276b;
    }

    @Override // java.util.zip.ZipEntry
    public void setMethod(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("ZIP compression method can not be negative: " + i);
        }
        this.f18276b = i;
    }

    public int a() {
        return this.f18278d;
    }

    public void a(int i) {
        this.f18278d = i;
    }

    public long b() {
        return this.f;
    }

    public void a(long j) {
        this.f = j;
    }

    public int c() {
        return this.e;
    }

    protected void b(int i) {
        this.e = i;
    }

    public void a(v[] vVarArr) {
        ArrayList arrayList = new ArrayList();
        for (v vVar : vVarArr) {
            if (vVar instanceof l) {
                this.h = (l) vVar;
            } else {
                arrayList.add(vVar);
            }
        }
        this.g = (v[]) arrayList.toArray(new v[arrayList.size()]);
        d();
    }

    public v[] a(boolean z) {
        if (z) {
            return l();
        }
        return i();
    }

    private v[] h() {
        v[] vVarArr = this.g;
        return vVarArr == null ? l : vVarArr;
    }

    private v[] i() {
        v[] vVarArrH = h();
        return vVarArrH == this.g ? b(vVarArrH) : vVarArrH;
    }

    private v[] b(v[] vVarArr) {
        return a(vVarArr, vVarArr.length);
    }

    private v[] a(v[] vVarArr, int i) {
        v[] vVarArr2 = new v[i];
        System.arraycopy(vVarArr, 0, vVarArr2, 0, Math.min(vVarArr.length, i));
        return vVarArr2;
    }

    private v[] j() {
        v[] vVarArr = this.g;
        v[] vVarArrA = a(vVarArr, vVarArr.length + 1);
        vVarArrA[this.g.length] = this.h;
        return vVarArrA;
    }

    private v[] k() {
        l lVar = this.h;
        return lVar == null ? l : new v[]{lVar};
    }

    private v[] l() {
        v[] vVarArrM = m();
        return vVarArrM == this.g ? b(vVarArrM) : vVarArrM;
    }

    private v[] m() {
        v[] vVarArr = this.g;
        if (vVarArr == null) {
            return k();
        }
        return this.h != null ? j() : vVarArr;
    }

    public void a(v vVar) {
        if (vVar instanceof l) {
            this.h = (l) vVar;
        } else if (this.g == null) {
            this.g = new v[]{vVar};
        } else {
            if (b(vVar.a()) != null) {
                a(vVar.a());
            }
            v[] vVarArr = this.g;
            v[] vVarArrA = a(vVarArr, vVarArr.length + 1);
            vVarArrA[this.g.length] = vVar;
            this.g = vVarArrA;
        }
        d();
    }

    public void b(v vVar) {
        if (vVar instanceof l) {
            this.h = (l) vVar;
        } else {
            if (b(vVar.a()) != null) {
                a(vVar.a());
            }
            v[] vVarArr = this.g;
            v[] vVarArr2 = new v[vVarArr != null ? vVarArr.length + 1 : 1];
            this.g = vVarArr2;
            vVarArr2[0] = vVar;
            if (vVarArr != null) {
                System.arraycopy(vVarArr, 0, vVarArr2, 1, vVarArr2.length - 1);
            }
        }
        d();
    }

    public void a(z zVar) {
        if (this.g == null) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.g) {
            if (!zVar.equals(vVar.a())) {
                arrayList.add(vVar);
            }
        }
        if (this.g.length == arrayList.size()) {
            throw new NoSuchElementException();
        }
        this.g = (v[]) arrayList.toArray(new v[arrayList.size()]);
        d();
    }

    public v b(z zVar) {
        v[] vVarArr = this.g;
        if (vVarArr == null) {
            return null;
        }
        for (v vVar : vVarArr) {
            if (zVar.equals(vVar.a())) {
                return vVar;
            }
        }
        return null;
    }

    @Override // java.util.zip.ZipEntry
    public void setExtra(byte[] bArr) throws RuntimeException {
        try {
            a(d.a(bArr, true, d.a.f18230c), true);
        } catch (ZipException e) {
            throw new RuntimeException("Error parsing extra fields for entry: " + getName() + " - " + e.getMessage(), e);
        }
    }

    protected void d() {
        super.setExtra(d.a(a(true)));
    }

    public void a(byte[] bArr) {
        try {
            a(d.a(bArr, false, d.a.f18230c), false);
        } catch (ZipException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    public byte[] e() {
        byte[] extra = getExtra();
        return extra != null ? extra : f18275a;
    }

    public byte[] f() {
        return d.b(a(true));
    }

    @Override // java.util.zip.ZipEntry
    public String getName() {
        String str = this.i;
        return str == null ? super.getName() : str;
    }

    @Override // java.util.zip.ZipEntry
    public boolean isDirectory() {
        return getName().endsWith("/");
    }

    protected void a(String str) {
        if (str != null && c() == 0 && str.indexOf("/") == -1) {
            str = str.replace('\\', '/');
        }
        this.i = str;
    }

    @Override // java.util.zip.ZipEntry
    public long getSize() {
        return this.f18277c;
    }

    @Override // java.util.zip.ZipEntry
    public void setSize(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("invalid entry size");
        }
        this.f18277c = j;
    }

    protected void a(String str, byte[] bArr) {
        a(str);
        this.j = bArr;
    }

    @Override // java.util.zip.ZipEntry
    public int hashCode() {
        return getName().hashCode();
    }

    public f g() {
        return this.k;
    }

    public void a(f fVar) {
        this.k = fVar;
    }

    private void a(v[] vVarArr, boolean z) throws ZipException {
        v vVarB;
        if (this.g == null) {
            a(vVarArr);
            return;
        }
        for (v vVar : vVarArr) {
            if (vVar instanceof l) {
                vVarB = this.h;
            } else {
                vVarB = b(vVar.a());
            }
            if (vVarB == null) {
                a(vVar);
            } else if (z || !(vVarB instanceof c)) {
                byte[] bArrE = vVar.e();
                vVarB.a(bArrE, 0, bArrE.length);
            } else {
                byte[] bArrC = vVar.c();
                ((c) vVarB).b(bArrC, 0, bArrC.length);
            }
        }
        d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        String name = getName();
        String name2 = uVar.getName();
        if (name == null) {
            if (name2 != null) {
                return false;
            }
        } else if (!name.equals(name2)) {
            return false;
        }
        String comment = getComment();
        String comment2 = uVar.getComment();
        if (comment == null) {
            comment = BuildConfig.FLAVOR;
        }
        if (comment2 == null) {
            comment2 = BuildConfig.FLAVOR;
        }
        return getTime() == uVar.getTime() && comment.equals(comment2) && a() == uVar.a() && c() == uVar.c() && b() == uVar.b() && getMethod() == uVar.getMethod() && getSize() == uVar.getSize() && getCrc() == uVar.getCrc() && getCompressedSize() == uVar.getCompressedSize() && Arrays.equals(f(), uVar.f()) && Arrays.equals(e(), uVar.e()) && this.k.equals(uVar.k);
    }
}
