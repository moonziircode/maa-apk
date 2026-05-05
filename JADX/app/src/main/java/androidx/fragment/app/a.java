package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.fragment.app.z;
import androidx.lifecycle.i;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class a extends z implements n.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n f2295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2297c;

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f2297c >= 0) {
            sb.append(" #");
            sb.append(this.f2297c);
        }
        if (this.l != null) {
            sb.append(" ");
            sb.append(this.l);
        }
        sb.append("}");
        return sb.toString();
    }

    public void a(String str, PrintWriter printWriter) {
        a(str, printWriter, true);
    }

    public void a(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.l);
            printWriter.print(" mIndex=");
            printWriter.print(this.f2297c);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f2296b);
            if (this.i != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.i));
            }
            if (this.e != 0 || this.f != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.e));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f));
            }
            if (this.g != 0 || this.h != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.g));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.h));
            }
            if (this.m != 0 || this.n != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.m));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.n);
            }
            if (this.o != 0 || this.p != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.o));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.p);
            }
        }
        if (this.f2502d.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f2502d.size();
        for (int i = 0; i < size; i++) {
            z.a aVar = this.f2502d.get(i);
            switch (aVar.f2503a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f2503a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f2504b);
            if (z) {
                if (aVar.f2505c != 0 || aVar.f2506d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f2505c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f2506d));
                }
                if (aVar.e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    a(n nVar) {
        super(nVar.C(), nVar.l() != null ? nVar.l().g().getClassLoader() : null);
        this.f2297c = -1;
        this.f2295a = nVar;
    }

    @Override // androidx.fragment.app.z
    void a(int i, e eVar, String str, int i2) {
        super.a(i, eVar, str, i2);
        eVar.mFragmentManager = this.f2295a;
    }

    @Override // androidx.fragment.app.z
    public z a(e eVar) {
        if (eVar.mFragmentManager != null && eVar.mFragmentManager != this.f2295a) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + eVar.toString() + " is already attached to a FragmentManager.");
        }
        return super.a(eVar);
    }

    @Override // androidx.fragment.app.z
    public z b(e eVar) {
        if (eVar != null && eVar.mFragmentManager != null && eVar.mFragmentManager != this.f2295a) {
            throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + eVar.toString() + " is already attached to a FragmentManager.");
        }
        return super.b(eVar);
    }

    @Override // androidx.fragment.app.z
    public z a(e eVar, i.b bVar) {
        if (eVar.mFragmentManager != this.f2295a) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f2295a);
        }
        if (!bVar.a(i.b.CREATED)) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + i.b.CREATED);
        }
        return super.a(eVar, bVar);
    }

    void a(int i) {
        if (this.j) {
            if (n.a(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f2502d.size();
            for (int i2 = 0; i2 < size; i2++) {
                z.a aVar = this.f2502d.get(i2);
                if (aVar.f2504b != null) {
                    aVar.f2504b.mBackStackNesting += i;
                    if (n.a(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f2504b + " to " + aVar.f2504b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public void a() {
        if (this.t != null) {
            for (int i = 0; i < this.t.size(); i++) {
                this.t.get(i).run();
            }
            this.t = null;
        }
    }

    @Override // androidx.fragment.app.z
    public int b() {
        return a(false);
    }

    @Override // androidx.fragment.app.z
    public int c() {
        return a(true);
    }

    @Override // androidx.fragment.app.z
    public void d() {
        j();
        this.f2295a.b((n.d) this, false);
    }

    @Override // androidx.fragment.app.z
    public void e() {
        j();
        this.f2295a.b((n.d) this, true);
    }

    int a(boolean z) {
        if (this.f2296b) {
            throw new IllegalStateException("commit already called");
        }
        if (n.a(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new ag("FragmentManager"));
            a("  ", printWriter);
            printWriter.close();
        }
        this.f2296b = true;
        if (this.j) {
            this.f2297c = this.f2295a.j();
        } else {
            this.f2297c = -1;
        }
        this.f2295a.a(this, z);
        return this.f2297c;
    }

    @Override // androidx.fragment.app.n.d
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (n.a(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (!this.j) {
            return true;
        }
        this.f2295a.a(this);
        return true;
    }

    boolean b(int i) {
        int size = this.f2502d.size();
        for (int i2 = 0; i2 < size; i2++) {
            z.a aVar = this.f2502d.get(i2);
            int i3 = aVar.f2504b != null ? aVar.f2504b.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    boolean a(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f2502d.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            z.a aVar = this.f2502d.get(i4);
            int i5 = aVar.f2504b != null ? aVar.f2504b.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar2 = arrayList.get(i6);
                    int size2 = aVar2.f2502d.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        z.a aVar3 = aVar2.f2502d.get(i7);
                        if ((aVar3.f2504b != null ? aVar3.f2504b.mContainerId : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    void f() {
        int size = this.f2502d.size();
        for (int i = 0; i < size; i++) {
            z.a aVar = this.f2502d.get(i);
            e eVar = aVar.f2504b;
            if (eVar != null) {
                eVar.setNextTransition(this.i);
            }
            switch (aVar.f2503a) {
                case 1:
                    eVar.setNextAnim(aVar.f2505c);
                    this.f2295a.a(eVar, false);
                    this.f2295a.j(eVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2503a);
                case 3:
                    eVar.setNextAnim(aVar.f2506d);
                    this.f2295a.k(eVar);
                    break;
                case 4:
                    eVar.setNextAnim(aVar.f2506d);
                    this.f2295a.l(eVar);
                    break;
                case 5:
                    eVar.setNextAnim(aVar.f2505c);
                    this.f2295a.a(eVar, false);
                    this.f2295a.m(eVar);
                    break;
                case 6:
                    eVar.setNextAnim(aVar.f2506d);
                    this.f2295a.n(eVar);
                    break;
                case 7:
                    eVar.setNextAnim(aVar.f2505c);
                    this.f2295a.a(eVar, false);
                    this.f2295a.o(eVar);
                    break;
                case 8:
                    this.f2295a.p(eVar);
                    break;
                case 9:
                    this.f2295a.p(null);
                    break;
                case 10:
                    this.f2295a.a(eVar, aVar.h);
                    break;
            }
            if (!this.s && aVar.f2503a != 1 && eVar != null) {
                if (n.f2453a) {
                    this.f2295a.i(eVar).c();
                } else {
                    this.f2295a.h(eVar);
                }
            }
        }
        if (this.s) {
            return;
        }
        n nVar = this.f2295a;
        nVar.a(nVar.f2455c, true);
    }

    void b(boolean z) {
        for (int size = this.f2502d.size() - 1; size >= 0; size--) {
            z.a aVar = this.f2502d.get(size);
            e eVar = aVar.f2504b;
            if (eVar != null) {
                eVar.setNextTransition(n.d(this.i));
            }
            switch (aVar.f2503a) {
                case 1:
                    eVar.setNextAnim(aVar.f);
                    this.f2295a.a(eVar, true);
                    this.f2295a.k(eVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2503a);
                case 3:
                    eVar.setNextAnim(aVar.e);
                    this.f2295a.j(eVar);
                    break;
                case 4:
                    eVar.setNextAnim(aVar.e);
                    this.f2295a.m(eVar);
                    break;
                case 5:
                    eVar.setNextAnim(aVar.f);
                    this.f2295a.a(eVar, true);
                    this.f2295a.l(eVar);
                    break;
                case 6:
                    eVar.setNextAnim(aVar.e);
                    this.f2295a.o(eVar);
                    break;
                case 7:
                    eVar.setNextAnim(aVar.f);
                    this.f2295a.a(eVar, true);
                    this.f2295a.n(eVar);
                    break;
                case 8:
                    this.f2295a.p(null);
                    break;
                case 9:
                    this.f2295a.p(eVar);
                    break;
                case 10:
                    this.f2295a.a(eVar, aVar.g);
                    break;
            }
            if (!this.s && aVar.f2503a != 3 && eVar != null) {
                if (n.f2453a) {
                    this.f2295a.i(eVar).c();
                } else {
                    this.f2295a.h(eVar);
                }
            }
        }
        if (this.s || !z) {
            return;
        }
        n nVar = this.f2295a;
        nVar.a(nVar.f2455c, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.e a(java.util.ArrayList<androidx.fragment.app.e> r17, androidx.fragment.app.e r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<androidx.fragment.app.z$a> r5 = r0.f2502d
            int r5 = r5.size()
            if (r4 >= r5) goto Lbc
            java.util.ArrayList<androidx.fragment.app.z$a> r5 = r0.f2502d
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.z$a r5 = (androidx.fragment.app.z.a) r5
            int r6 = r5.f2503a
            r7 = 0
            r8 = 1
            if (r6 == r8) goto Lb4
            r9 = 2
            r10 = 3
            r11 = 9
            if (r6 == r9) goto L5a
            if (r6 == r10) goto L41
            r9 = 6
            if (r6 == r9) goto L41
            r7 = 7
            if (r6 == r7) goto Lb4
            r7 = 8
            if (r6 == r7) goto L31
            goto Lb9
        L31:
            java.util.ArrayList<androidx.fragment.app.z$a> r6 = r0.f2502d
            androidx.fragment.app.z$a r7 = new androidx.fragment.app.z$a
            r7.<init>(r11, r3)
            r6.add(r4, r7)
            int r4 = r4 + 1
            androidx.fragment.app.e r3 = r5.f2504b
            goto Lb9
        L41:
            androidx.fragment.app.e r6 = r5.f2504b
            r1.remove(r6)
            androidx.fragment.app.e r6 = r5.f2504b
            if (r6 != r3) goto Lb9
            java.util.ArrayList<androidx.fragment.app.z$a> r3 = r0.f2502d
            androidx.fragment.app.z$a r6 = new androidx.fragment.app.z$a
            androidx.fragment.app.e r5 = r5.f2504b
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r7
            goto Lb9
        L5a:
            androidx.fragment.app.e r6 = r5.f2504b
            int r9 = r6.mContainerId
            int r12 = r17.size()
            int r12 = r12 - r8
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.e r14 = (androidx.fragment.app.e) r14
            int r15 = r14.mContainerId
            if (r15 != r9) goto La1
            if (r14 != r6) goto L74
            r13 = 1
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList<androidx.fragment.app.z$a> r3 = r0.f2502d
            androidx.fragment.app.z$a r15 = new androidx.fragment.app.z$a
            r15.<init>(r11, r14)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r7
        L83:
            androidx.fragment.app.z$a r15 = new androidx.fragment.app.z$a
            r15.<init>(r10, r14)
            int r2 = r5.f2505c
            r15.f2505c = r2
            int r2 = r5.e
            r15.e = r2
            int r2 = r5.f2506d
            r15.f2506d = r2
            int r2 = r5.f
            r15.f = r2
            java.util.ArrayList<androidx.fragment.app.z$a> r2 = r0.f2502d
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r8
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList<androidx.fragment.app.z$a> r2 = r0.f2502d
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lb9
        Lae:
            r5.f2503a = r8
            r1.add(r6)
            goto Lb9
        Lb4:
            androidx.fragment.app.e r2 = r5.f2504b
            r1.add(r2)
        Lb9:
            int r4 = r4 + r8
            goto L7
        Lbc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.a(java.util.ArrayList, androidx.fragment.app.e):androidx.fragment.app.e");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.fragment.app.e b(java.util.ArrayList<androidx.fragment.app.e> r6, androidx.fragment.app.e r7) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.z$a> r0 = r5.f2502d
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<androidx.fragment.app.z$a> r2 = r5.f2502d
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.z$a r2 = (androidx.fragment.app.z.a) r2
            int r3 = r2.f2503a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.i$b r3 = r2.g
            r2.h = r3
            goto L32
        L22:
            androidx.fragment.app.e r7 = r2.f2504b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.e r2 = r2.f2504b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.e r2 = r2.f2504b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.b(java.util.ArrayList, androidx.fragment.app.e):androidx.fragment.app.e");
    }

    boolean g() {
        for (int i = 0; i < this.f2502d.size(); i++) {
            if (b(this.f2502d.get(i))) {
                return true;
            }
        }
        return false;
    }

    void a(e.c cVar) {
        for (int i = 0; i < this.f2502d.size(); i++) {
            z.a aVar = this.f2502d.get(i);
            if (b(aVar)) {
                aVar.f2504b.setOnStartEnterTransitionListener(cVar);
            }
        }
    }

    private static boolean b(z.a aVar) {
        e eVar = aVar.f2504b;
        return (eVar == null || !eVar.mAdded || eVar.mView == null || eVar.mDetached || eVar.mHidden || !eVar.isPostponed()) ? false : true;
    }

    public String h() {
        return this.l;
    }

    @Override // androidx.fragment.app.z
    public boolean i() {
        return this.f2502d.isEmpty();
    }
}
