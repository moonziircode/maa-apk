package androidx.o;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.o.m;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class q extends m {
    int h;
    private ArrayList<m> j = new ArrayList<>();
    private boolean k = true;
    boolean i = false;
    private int l = 0;

    public q a(int i) {
        if (i == 0) {
            this.k = true;
        } else if (i == 1) {
            this.k = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
        }
        return this;
    }

    public q a(m mVar) {
        b(mVar);
        if (this.f2950a >= 0) {
            mVar.a(this.f2950a);
        }
        if ((this.l & 1) != 0) {
            mVar.a(d());
        }
        if ((this.l & 2) != 0) {
            mVar.a(o());
        }
        if ((this.l & 4) != 0) {
            mVar.a(m());
        }
        if ((this.l & 8) != 0) {
            mVar.a(n());
        }
        return this;
    }

    private void b(m mVar) {
        this.j.add(mVar);
        mVar.f2953d = this;
    }

    public int r() {
        return this.j.size();
    }

    public m b(int i) {
        if (i < 0 || i >= this.j.size()) {
            return null;
        }
        return this.j.get(i);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public q a(long j) {
        ArrayList<m> arrayList;
        super.a(j);
        if (this.f2950a >= 0 && (arrayList = this.j) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.j.get(i).a(j);
            }
        }
        return this;
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public q b(long j) {
        return (q) super.b(j);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q a(TimeInterpolator timeInterpolator) {
        this.l |= 1;
        ArrayList<m> arrayList = this.j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.j.get(i).a(timeInterpolator);
            }
        }
        return (q) super.a(timeInterpolator);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public q b(View view) {
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).b(view);
        }
        return (q) super.b(view);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public q a(m.c cVar) {
        return (q) super.a(cVar);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public q c(View view) {
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).c(view);
        }
        return (q) super.c(view);
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public q b(m.c cVar) {
        return (q) super.b(cVar);
    }

    @Override // androidx.o.m
    public void a(g gVar) {
        super.a(gVar);
        this.l |= 4;
        if (this.j != null) {
            for (int i = 0; i < this.j.size(); i++) {
                this.j.get(i).a(gVar);
            }
        }
    }

    private void s() {
        a aVar = new a(this);
        Iterator<m> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(aVar);
        }
        this.h = this.j.size();
    }

    static class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        q f2970a;

        a(q qVar) {
            this.f2970a = qVar;
        }

        @Override // androidx.o.n, androidx.o.m.c
        public void e(m mVar) {
            if (this.f2970a.i) {
                return;
            }
            this.f2970a.j();
            this.f2970a.i = true;
        }

        @Override // androidx.o.n, androidx.o.m.c
        public void b(m mVar) {
            q qVar = this.f2970a;
            qVar.h--;
            if (this.f2970a.h == 0) {
                this.f2970a.i = false;
                this.f2970a.k();
            }
            mVar.b(this);
        }
    }

    @Override // androidx.o.m
    protected void a(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long jC = c();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            m mVar = this.j.get(i);
            if (jC > 0 && (this.k || i == 0)) {
                long jC2 = mVar.c();
                if (jC2 > 0) {
                    mVar.b(jC2 + jC);
                } else {
                    mVar.b(jC);
                }
            }
            mVar.a(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.o.m
    protected void e() {
        if (this.j.isEmpty()) {
            j();
            k();
            return;
        }
        s();
        if (!this.k) {
            for (int i = 1; i < this.j.size(); i++) {
                m mVar = this.j.get(i - 1);
                final m mVar2 = this.j.get(i);
                mVar.a(new n() { // from class: androidx.o.q.1
                    @Override // androidx.o.n, androidx.o.m.c
                    public void b(m mVar3) {
                        mVar2.e();
                        mVar3.b(this);
                    }
                });
            }
            m mVar3 = this.j.get(0);
            if (mVar3 != null) {
                mVar3.e();
                return;
            }
            return;
        }
        Iterator<m> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    @Override // androidx.o.m
    public void a(s sVar) {
        if (a(sVar.f2975b)) {
            for (m mVar : this.j) {
                if (mVar.a(sVar.f2975b)) {
                    mVar.a(sVar);
                    sVar.f2976c.add(mVar);
                }
            }
        }
    }

    @Override // androidx.o.m
    public void b(s sVar) {
        if (a(sVar.f2975b)) {
            for (m mVar : this.j) {
                if (mVar.a(sVar.f2975b)) {
                    mVar.b(sVar);
                    sVar.f2976c.add(mVar);
                }
            }
        }
    }

    @Override // androidx.o.m
    void c(s sVar) {
        super.c(sVar);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).c(sVar);
        }
    }

    @Override // androidx.o.m
    public void d(View view) {
        super.d(view);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).d(view);
        }
    }

    @Override // androidx.o.m
    public void e(View view) {
        super.e(view);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).e(view);
        }
    }

    @Override // androidx.o.m
    protected void l() {
        super.l();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).l();
        }
    }

    @Override // androidx.o.m
    public void a(p pVar) {
        super.a(pVar);
        this.l |= 2;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).a(pVar);
        }
    }

    @Override // androidx.o.m
    public void a(m.b bVar) {
        super.a(bVar);
        this.l |= 8;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).a(bVar);
        }
    }

    @Override // androidx.o.m
    String a(String str) {
        String strA = super.a(str);
        for (int i = 0; i < this.j.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strA);
            sb.append("\n");
            sb.append(this.j.get(i).a(str + "  "));
            strA = sb.toString();
        }
        return strA;
    }

    @Override // androidx.o.m
    /* JADX INFO: renamed from: p */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.j = new ArrayList<>();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            qVar.b(this.j.get(i).clone());
        }
        return qVar;
    }
}
