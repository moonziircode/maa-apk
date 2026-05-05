package io.a.a.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.a.a.a.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class d extends RecyclerView.a<RecyclerView.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient org.apache.a.a.c.c<String, a> f17080a = new org.apache.a.a.c.c<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient Map<String, Integer> f17081b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Map<a, b> f17082c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f17083d;

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public RecyclerView.x onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.x xVarF = null;
        for (Map.Entry<String, Integer> entry : this.f17081b.entrySet()) {
            if (i >= entry.getValue().intValue() && i < entry.getValue().intValue() + 6) {
                a aVar = this.f17080a.get(entry.getKey());
                int iIntValue = i - entry.getValue().intValue();
                if (iIntValue == 0) {
                    xVarF = b(viewGroup, aVar);
                } else if (iIntValue == 1) {
                    xVarF = c(viewGroup, aVar);
                } else if (iIntValue == 2) {
                    xVarF = a(viewGroup, aVar);
                } else if (iIntValue == 3) {
                    xVarF = d(viewGroup, aVar);
                } else if (iIntValue == 4) {
                    xVarF = e(viewGroup, aVar);
                } else if (iIntValue == 5) {
                    xVarF = f(viewGroup, aVar);
                } else {
                    throw new IllegalArgumentException("Invalid viewType");
                }
            }
        }
        return xVarF;
    }

    private RecyclerView.x a(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.g()) {
            viewA = aVar.a(viewGroup);
            Objects.requireNonNull(viewA, "Section.getItemView() returned null");
        } else {
            Integer numH = aVar.h();
            Objects.requireNonNull(numH, "Missing 'item' resource id");
            viewA = a(numH.intValue(), viewGroup);
        }
        return aVar.a(viewA);
    }

    private RecyclerView.x b(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.i()) {
            viewA = aVar.b(viewGroup);
            Objects.requireNonNull(viewA, "Section.getHeaderView() returned null");
        } else {
            Integer numJ = aVar.j();
            Objects.requireNonNull(numJ, "Missing 'header' resource id");
            viewA = a(numJ.intValue(), viewGroup);
        }
        return aVar.b(viewA);
    }

    private RecyclerView.x c(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.k()) {
            viewA = aVar.c(viewGroup);
            Objects.requireNonNull(viewA, "Section.getFooterView() returned null");
        } else {
            Integer numL = aVar.l();
            Objects.requireNonNull(numL, "Missing 'footer' resource id");
            viewA = a(numL.intValue(), viewGroup);
        }
        return aVar.c(viewA);
    }

    private RecyclerView.x d(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.m()) {
            viewA = aVar.d(viewGroup);
            Objects.requireNonNull(viewA, "Section.getLoadingView() returned null");
        } else {
            Integer numN = aVar.n();
            Objects.requireNonNull(numN, "Missing 'loading' resource id");
            viewA = a(numN.intValue(), viewGroup);
        }
        return aVar.d(viewA);
    }

    private RecyclerView.x e(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.o()) {
            viewA = aVar.e(viewGroup);
            Objects.requireNonNull(viewA, "Section.getFailedView() returned null");
        } else {
            Integer numP = aVar.p();
            Objects.requireNonNull(numP, "Missing 'failed' resource id");
            viewA = a(numP.intValue(), viewGroup);
        }
        return aVar.e(viewA);
    }

    private RecyclerView.x f(ViewGroup viewGroup, a aVar) {
        View viewA;
        if (aVar.q()) {
            viewA = aVar.f(viewGroup);
            Objects.requireNonNull(viewA, "Section.getEmptyView() returned null");
        } else {
            Integer numR = aVar.r();
            Objects.requireNonNull(numR, "Missing 'empty' resource id");
            viewA = a(numR.intValue(), viewGroup);
        }
        return aVar.f(viewA);
    }

    public String a(a aVar) {
        String strB = b();
        a(strB, aVar);
        return strB;
    }

    public void a(String str, a aVar) {
        a(this.f17080a.size(), str, aVar);
    }

    public void a(int i, String str, a aVar) {
        this.f17080a.a(i, str, aVar);
        a(str);
        if (this.f17082c.put(aVar, new b(this, aVar)) != null) {
            throw new IllegalArgumentException("This adapter already contains this Section");
        }
    }

    private String b() {
        return UUID.randomUUID().toString();
    }

    private void a(String str) {
        this.f17081b.put(str, Integer.valueOf(this.f17083d));
        this.f17083d += 6;
    }

    public void a() {
        this.f17080a.clear();
        this.f17081b.clear();
        this.f17082c.clear();
        this.f17083d = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.x xVar, int i) {
        a(xVar, i, (List<Object>) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.x xVar, int i, List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(xVar, i, list);
        } else {
            a(xVar, i, list);
        }
    }

    private void a(RecyclerView.x xVar, int i, List<Object> list) {
        int i2;
        Iterator<Map.Entry<String, a>> it = this.f17080a.entrySet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value.d()) {
                int iS = value.s();
                if (i >= i3 && i <= (i3 + iS) - 1) {
                    if (value.e() && i == i3) {
                        if (list == null) {
                            a(i).a(xVar);
                            return;
                        } else {
                            a(i).a(xVar, list);
                            return;
                        }
                    }
                    if (!value.f() || i != i2) {
                        a(a(i), xVar, i, list);
                        return;
                    } else if (list == null) {
                        a(i).b(xVar);
                        return;
                    } else {
                        a(i).b(xVar, list);
                        return;
                    }
                }
                i3 += iS;
            }
        }
        throw new IndexOutOfBoundsException("Invalid position");
    }

    /* JADX INFO: renamed from: io.a.a.a.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17084a;

        static {
            int[] iArr = new int[a.EnumC0255a.values().length];
            f17084a = iArr;
            try {
                iArr[a.EnumC0255a.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17084a[a.EnumC0255a.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17084a[a.EnumC0255a.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17084a[a.EnumC0255a.EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void a(a aVar, RecyclerView.x xVar, int i, List<Object> list) {
        int i2 = AnonymousClass1.f17084a[aVar.c().ordinal()];
        if (i2 == 1) {
            if (list == null) {
                aVar.c(xVar);
                return;
            } else {
                aVar.c(xVar, list);
                return;
            }
        }
        if (i2 == 2) {
            if (list == null) {
                aVar.a(xVar, b(i));
                return;
            } else {
                aVar.a(xVar, b(i), list);
                return;
            }
        }
        if (i2 == 3) {
            if (list == null) {
                aVar.d(xVar);
                return;
            } else {
                aVar.d(xVar, list);
                return;
            }
        }
        if (i2 != 4) {
            throw new IllegalStateException("Invalid state");
        }
        if (list == null) {
            aVar.e(xVar);
        } else {
            aVar.e(xVar, list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        Iterator<Map.Entry<String, a>> it = this.f17080a.entrySet().iterator();
        int iS = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value.d()) {
                iS += value.s();
            }
        }
        return iS;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int i) {
        int i2;
        int i3 = 0;
        for (Map.Entry<String, a> entry : this.f17080a.entrySet()) {
            a value = entry.getValue();
            if (value.d()) {
                int iS = value.s();
                if (i >= i3 && i <= (i2 = (i3 + iS) - 1)) {
                    int iIntValue = this.f17081b.get(entry.getKey()).intValue();
                    if (value.e() && i == i3) {
                        return iIntValue;
                    }
                    if (value.f() && i == i2) {
                        return iIntValue + 1;
                    }
                    int i4 = AnonymousClass1.f17084a[value.c().ordinal()];
                    if (i4 == 1) {
                        return iIntValue + 3;
                    }
                    if (i4 == 2) {
                        return iIntValue + 2;
                    }
                    if (i4 == 3) {
                        return iIntValue + 4;
                    }
                    if (i4 == 4) {
                        return iIntValue + 5;
                    }
                    throw new IllegalStateException("Invalid state");
                }
                i3 += iS;
            }
        }
        throw new IndexOutOfBoundsException("Invalid position");
    }

    public a a(int i) {
        Iterator<Map.Entry<String, a>> it = this.f17080a.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value.d()) {
                int iS = value.s();
                if (i >= i2 && i <= (i2 + iS) - 1) {
                    return value;
                }
                i2 += iS;
            }
        }
        throw new IndexOutOfBoundsException("Invalid position");
    }

    public int b(int i) {
        Iterator<Map.Entry<String, a>> it = this.f17080a.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value.d()) {
                int iS = value.s();
                if (i >= i2 && i <= (i2 + iS) - 1) {
                    int i3 = (i - i2) - (value.e() ? 1 : 0);
                    if (i3 == -1 || i3 == value.a()) {
                        throw new IllegalArgumentException("This method is not applicable for header or footer position");
                    }
                    return i3;
                }
                i2 += iS;
            }
        }
        throw new IndexOutOfBoundsException("Invalid position");
    }

    public View a(int i, ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
    }
}
