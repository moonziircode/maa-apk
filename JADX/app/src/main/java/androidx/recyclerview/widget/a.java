package androidx.recyclerview.widget;

import androidx.core.f.e;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<b> f3146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f3147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InterfaceC0076a f3148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Runnable f3149d;
    final boolean e;
    final j f;
    private e.a<b> g;
    private int h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0076a {
        RecyclerView.x a(int i);

        void a(int i, int i2);

        void a(int i, int i2, Object obj);

        void a(b bVar);

        void b(int i, int i2);

        void b(b bVar);

        void c(int i, int i2);

        void d(int i, int i2);
    }

    a(InterfaceC0076a interfaceC0076a) {
        this(interfaceC0076a, false);
    }

    a(InterfaceC0076a interfaceC0076a, boolean z) {
        this.g = new e.b(30);
        this.f3146a = new ArrayList<>();
        this.f3147b = new ArrayList<>();
        this.h = 0;
        this.f3148c = interfaceC0076a;
        this.e = z;
        this.f = new j(this);
    }

    void a() {
        a(this.f3146a);
        a(this.f3147b);
        this.h = 0;
    }

    void b() {
        this.f.a(this.f3146a);
        int size = this.f3146a.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f3146a.get(i);
            int i2 = bVar.f3150a;
            if (i2 == 1) {
                f(bVar);
            } else if (i2 == 2) {
                c(bVar);
            } else if (i2 == 4) {
                d(bVar);
            } else if (i2 == 8) {
                b(bVar);
            }
            Runnable runnable = this.f3149d;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f3146a.clear();
    }

    void c() {
        int size = this.f3147b.size();
        for (int i = 0; i < size; i++) {
            this.f3148c.b(this.f3147b.get(i));
        }
        a(this.f3147b);
        this.h = 0;
    }

    private void b(b bVar) {
        g(bVar);
    }

    private void c(b bVar) {
        boolean z;
        byte b2;
        int i = bVar.f3151b;
        int i2 = bVar.f3151b + bVar.f3153d;
        int i3 = bVar.f3151b;
        byte b3 = -1;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f3148c.a(i3) != null || d(i3)) {
                if (b3 == 0) {
                    e(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 1;
            } else {
                if (b3 == 1) {
                    g(a(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b3 = b2;
        }
        if (i4 != bVar.f3153d) {
            a(bVar);
            bVar = a(2, i, i4, null);
        }
        if (b3 == 0) {
            e(bVar);
        } else {
            g(bVar);
        }
    }

    private void d(b bVar) {
        int i = bVar.f3151b;
        int i2 = bVar.f3151b + bVar.f3153d;
        byte b2 = -1;
        int i3 = 0;
        for (int i4 = bVar.f3151b; i4 < i2; i4++) {
            if (this.f3148c.a(i4) != null || d(i4)) {
                if (b2 == 0) {
                    e(a(4, i, i3, bVar.f3152c));
                    i = i4;
                    i3 = 0;
                }
                b2 = 1;
            } else {
                if (b2 == 1) {
                    g(a(4, i, i3, bVar.f3152c));
                    i = i4;
                    i3 = 0;
                }
                b2 = 0;
            }
            i3++;
        }
        if (i3 != bVar.f3153d) {
            Object obj = bVar.f3152c;
            a(bVar);
            bVar = a(4, i, i3, obj);
        }
        if (b2 == 0) {
            e(bVar);
        } else {
            g(bVar);
        }
    }

    private void e(b bVar) {
        int i;
        if (bVar.f3150a == 1 || bVar.f3150a == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iD = d(bVar.f3151b, bVar.f3150a);
        int i2 = bVar.f3151b;
        int i3 = bVar.f3150a;
        if (i3 == 2) {
            i = 0;
        } else {
            if (i3 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < bVar.f3153d; i5++) {
            int iD2 = d(bVar.f3151b + (i * i5), bVar.f3150a);
            int i6 = bVar.f3150a;
            if (i6 == 2 ? iD2 == iD : i6 == 4 && iD2 == iD + 1) {
                i4++;
            } else {
                b bVarA = a(bVar.f3150a, iD, i4, bVar.f3152c);
                a(bVarA, i2);
                a(bVarA);
                if (bVar.f3150a == 4) {
                    i2 += i4;
                }
                iD = iD2;
                i4 = 1;
            }
        }
        Object obj = bVar.f3152c;
        a(bVar);
        if (i4 > 0) {
            b bVarA2 = a(bVar.f3150a, iD, i4, obj);
            a(bVarA2, i2);
            a(bVarA2);
        }
    }

    void a(b bVar, int i) {
        this.f3148c.a(bVar);
        int i2 = bVar.f3150a;
        if (i2 == 2) {
            this.f3148c.a(i, bVar.f3153d);
        } else {
            if (i2 == 4) {
                this.f3148c.a(i, bVar.f3153d, bVar.f3152c);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    private int d(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f3147b.size() - 1; size >= 0; size--) {
            b bVar = this.f3147b.get(size);
            if (bVar.f3150a == 8) {
                if (bVar.f3151b < bVar.f3153d) {
                    i3 = bVar.f3151b;
                    i4 = bVar.f3153d;
                } else {
                    i3 = bVar.f3153d;
                    i4 = bVar.f3151b;
                }
                if (i >= i3 && i <= i4) {
                    if (i3 == bVar.f3151b) {
                        if (i2 == 1) {
                            bVar.f3153d++;
                        } else if (i2 == 2) {
                            bVar.f3153d--;
                        }
                        i++;
                    } else {
                        if (i2 == 1) {
                            bVar.f3151b++;
                        } else if (i2 == 2) {
                            bVar.f3151b--;
                        }
                        i--;
                    }
                } else if (i < bVar.f3151b) {
                    if (i2 == 1) {
                        bVar.f3151b++;
                        bVar.f3153d++;
                    } else if (i2 == 2) {
                        bVar.f3151b--;
                        bVar.f3153d--;
                    }
                }
            } else if (bVar.f3151b <= i) {
                if (bVar.f3150a == 1) {
                    i -= bVar.f3153d;
                } else if (bVar.f3150a == 2) {
                    i += bVar.f3153d;
                }
            } else if (i2 == 1) {
                bVar.f3151b++;
            } else if (i2 == 2) {
                bVar.f3151b--;
            }
        }
        for (int size2 = this.f3147b.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f3147b.get(size2);
            if (bVar2.f3150a == 8) {
                if (bVar2.f3153d == bVar2.f3151b || bVar2.f3153d < 0) {
                    this.f3147b.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f3153d <= 0) {
                this.f3147b.remove(size2);
                a(bVar2);
            }
        }
        return i;
    }

    private boolean d(int i) {
        int size = this.f3147b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f3147b.get(i2);
            if (bVar.f3150a == 8) {
                if (a(bVar.f3153d, i2 + 1) == i) {
                    return true;
                }
            } else if (bVar.f3150a == 1) {
                int i3 = bVar.f3151b + bVar.f3153d;
                for (int i4 = bVar.f3151b; i4 < i3; i4++) {
                    if (a(i4, i2 + 1) == i) {
                        return true;
                    }
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void f(b bVar) {
        g(bVar);
    }

    private void g(b bVar) {
        this.f3147b.add(bVar);
        int i = bVar.f3150a;
        if (i == 1) {
            this.f3148c.c(bVar.f3151b, bVar.f3153d);
            return;
        }
        if (i == 2) {
            this.f3148c.b(bVar.f3151b, bVar.f3153d);
            return;
        }
        if (i == 4) {
            this.f3148c.a(bVar.f3151b, bVar.f3153d, bVar.f3152c);
        } else {
            if (i == 8) {
                this.f3148c.d(bVar.f3151b, bVar.f3153d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    boolean d() {
        return this.f3146a.size() > 0;
    }

    boolean a(int i) {
        return (i & this.h) != 0;
    }

    int b(int i) {
        return a(i, 0);
    }

    int a(int i, int i2) {
        int size = this.f3147b.size();
        while (i2 < size) {
            b bVar = this.f3147b.get(i2);
            if (bVar.f3150a == 8) {
                if (bVar.f3151b == i) {
                    i = bVar.f3153d;
                } else {
                    if (bVar.f3151b < i) {
                        i--;
                    }
                    if (bVar.f3153d <= i) {
                        i++;
                    }
                }
            } else if (bVar.f3151b > i) {
                continue;
            } else if (bVar.f3150a == 2) {
                if (i < bVar.f3151b + bVar.f3153d) {
                    return -1;
                }
                i -= bVar.f3153d;
            } else if (bVar.f3150a == 1) {
                i += bVar.f3153d;
            }
            i2++;
        }
        return i;
    }

    boolean a(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f3146a.add(a(4, i, i2, obj));
        this.h |= 4;
        return this.f3146a.size() == 1;
    }

    boolean b(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3146a.add(a(1, i, i2, null));
        this.h |= 1;
        return this.f3146a.size() == 1;
    }

    boolean c(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f3146a.add(a(2, i, i2, null));
        this.h |= 2;
        return this.f3146a.size() == 1;
    }

    boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f3146a.add(a(8, i, i2, null));
        this.h |= 8;
        return this.f3146a.size() == 1;
    }

    void e() {
        c();
        int size = this.f3146a.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f3146a.get(i);
            int i2 = bVar.f3150a;
            if (i2 == 1) {
                this.f3148c.b(bVar);
                this.f3148c.c(bVar.f3151b, bVar.f3153d);
            } else if (i2 == 2) {
                this.f3148c.b(bVar);
                this.f3148c.a(bVar.f3151b, bVar.f3153d);
            } else if (i2 == 4) {
                this.f3148c.b(bVar);
                this.f3148c.a(bVar.f3151b, bVar.f3153d, bVar.f3152c);
            } else if (i2 == 8) {
                this.f3148c.b(bVar);
                this.f3148c.d(bVar.f3151b, bVar.f3153d);
            }
            Runnable runnable = this.f3149d;
            if (runnable != null) {
                runnable.run();
            }
        }
        a(this.f3146a);
        this.h = 0;
    }

    public int c(int i) {
        int size = this.f3146a.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f3146a.get(i2);
            int i3 = bVar.f3150a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 8) {
                        if (bVar.f3151b == i) {
                            i = bVar.f3153d;
                        } else {
                            if (bVar.f3151b < i) {
                                i--;
                            }
                            if (bVar.f3153d <= i) {
                                i++;
                            }
                        }
                    }
                } else if (bVar.f3151b > i) {
                    continue;
                } else {
                    if (bVar.f3151b + bVar.f3153d > i) {
                        return -1;
                    }
                    i -= bVar.f3153d;
                }
            } else if (bVar.f3151b <= i) {
                i += bVar.f3153d;
            }
        }
        return i;
    }

    boolean f() {
        return (this.f3147b.isEmpty() || this.f3146a.isEmpty()) ? false : true;
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f3152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3153d;

        b(int i, int i2, int i3, Object obj) {
            this.f3150a = i;
            this.f3151b = i2;
            this.f3153d = i3;
            this.f3152c = obj;
        }

        String a() {
            int i = this.f3150a;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f3151b + "c:" + this.f3153d + ",p:" + this.f3152c + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.f3150a;
            if (i != bVar.f3150a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f3153d - this.f3151b) == 1 && this.f3153d == bVar.f3151b && this.f3151b == bVar.f3153d) {
                return true;
            }
            if (this.f3153d != bVar.f3153d || this.f3151b != bVar.f3151b) {
                return false;
            }
            Object obj2 = this.f3152c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f3152c)) {
                    return false;
                }
            } else if (bVar.f3152c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f3150a * 31) + this.f3151b) * 31) + this.f3153d;
        }
    }

    @Override // androidx.recyclerview.widget.j.a
    public b a(int i, int i2, int i3, Object obj) {
        b bVarA = this.g.a();
        if (bVarA == null) {
            return new b(i, i2, i3, obj);
        }
        bVarA.f3150a = i;
        bVarA.f3151b = i2;
        bVarA.f3153d = i3;
        bVarA.f3152c = obj;
        return bVarA;
    }

    @Override // androidx.recyclerview.widget.j.a
    public void a(b bVar) {
        if (this.e) {
            return;
        }
        bVar.f3152c = null;
        this.g.a(bVar);
    }

    void a(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a(list.get(i));
        }
        list.clear();
    }
}
