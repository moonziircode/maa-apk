package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.b;
import androidx.databinding.g;
import androidx.databinding.h;
import androidx.databinding.i;
import androidx.databinding.library.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f2201a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f2203d;
    private static final a e;
    private static final a f;
    private static final a g;
    private static final a h;
    private static final b.a<j, ViewDataBinding, Void> i;
    private static final ReferenceQueue<ViewDataBinding> j;
    private static final View.OnAttachStateChangeListener k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final androidx.databinding.d f2204b;
    private final Runnable l;
    private boolean m;
    private boolean n;
    private f[] o;
    private final View p;
    private androidx.databinding.b<j, ViewDataBinding, Void> q;
    private boolean r;
    private Choreographer s;
    private final Choreographer.FrameCallback t;
    private Handler u;
    private ViewDataBinding v;
    private p w;
    private OnStartListener x;
    private boolean y;

    private interface a {
        f a(ViewDataBinding viewDataBinding, int i);
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f2208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f2209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f2210c;
    }

    private interface d<T> {
        void a(p pVar);

        void a(T t);

        void b(T t);
    }

    protected abstract boolean a(int i2, Object obj, int i3);

    protected abstract void b();

    public abstract boolean c();

    static {
        int i2 = Build.VERSION.SDK_INT;
        f2201a = i2;
        f2202c = 8;
        f2203d = i2 >= 16;
        e = new a() { // from class: androidx.databinding.ViewDataBinding.1
            @Override // androidx.databinding.ViewDataBinding.a
            public f a(ViewDataBinding viewDataBinding, int i3) {
                return new h(viewDataBinding, i3).a();
            }
        };
        f = new a() { // from class: androidx.databinding.ViewDataBinding.2
            @Override // androidx.databinding.ViewDataBinding.a
            public f a(ViewDataBinding viewDataBinding, int i3) {
                return new e(viewDataBinding, i3).a();
            }
        };
        g = new a() { // from class: androidx.databinding.ViewDataBinding.3
            @Override // androidx.databinding.ViewDataBinding.a
            public f a(ViewDataBinding viewDataBinding, int i3) {
                return new g(viewDataBinding, i3).a();
            }
        };
        h = new a() { // from class: androidx.databinding.ViewDataBinding.4
            @Override // androidx.databinding.ViewDataBinding.a
            public f a(ViewDataBinding viewDataBinding, int i3) {
                return new c(viewDataBinding, i3).a();
            }
        };
        i = new b.a<j, ViewDataBinding, Void>() { // from class: androidx.databinding.ViewDataBinding.5
            @Override // androidx.databinding.b.a
            public void a(j jVar, ViewDataBinding viewDataBinding, int i3, Void r4) {
                if (i3 == 1) {
                    if (jVar.a(viewDataBinding)) {
                        return;
                    }
                    viewDataBinding.n = true;
                } else if (i3 == 2) {
                    jVar.b(viewDataBinding);
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    jVar.c(viewDataBinding);
                }
            }
        };
        j = new ReferenceQueue<>();
        if (Build.VERSION.SDK_INT < 19) {
            k = null;
        } else {
            k = new View.OnAttachStateChangeListener() { // from class: androidx.databinding.ViewDataBinding.6
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    ViewDataBinding.b(view).l.run();
                    view.removeOnAttachStateChangeListener(this);
                }
            };
        }
    }

    protected ViewDataBinding(androidx.databinding.d dVar, View view, int i2) {
        this.l = new Runnable() { // from class: androidx.databinding.ViewDataBinding.7
            @Override // java.lang.Runnable
            public void run() {
                synchronized (this) {
                    ViewDataBinding.this.m = false;
                }
                ViewDataBinding.j();
                if (Build.VERSION.SDK_INT >= 19 && !ViewDataBinding.this.p.isAttachedToWindow()) {
                    ViewDataBinding.this.p.removeOnAttachStateChangeListener(ViewDataBinding.k);
                    ViewDataBinding.this.p.addOnAttachStateChangeListener(ViewDataBinding.k);
                } else {
                    ViewDataBinding.this.a();
                }
            }
        };
        this.m = false;
        this.n = false;
        this.f2204b = dVar;
        this.o = new f[i2];
        this.p = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f2203d) {
            this.s = Choreographer.getInstance();
            this.t = new Choreographer.FrameCallback() { // from class: androidx.databinding.ViewDataBinding.8
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j2) {
                    ViewDataBinding.this.l.run();
                }
            };
        } else {
            this.t = null;
            this.u = new Handler(Looper.myLooper());
        }
    }

    protected ViewDataBinding(Object obj, View view, int i2) {
        this(a(obj), view, i2);
    }

    private static androidx.databinding.d a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof androidx.databinding.d)) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        return (androidx.databinding.d) obj;
    }

    protected void a(View view) {
        view.setTag(a.C0052a.f2234a, this);
    }

    public void a(p pVar) {
        p pVar2 = this.w;
        if (pVar2 == pVar) {
            return;
        }
        if (pVar2 != null) {
            pVar2.getLifecycle().b(this.x);
        }
        this.w = pVar;
        if (pVar != null) {
            if (this.x == null) {
                this.x = new OnStartListener();
            }
            pVar.getLifecycle().a(this.x);
        }
        for (f fVar : this.o) {
            if (fVar != null) {
                fVar.a(pVar);
            }
        }
    }

    public void a() {
        ViewDataBinding viewDataBinding = this.v;
        if (viewDataBinding == null) {
            i();
        } else {
            viewDataBinding.a();
        }
    }

    private void i() {
        if (this.r) {
            e();
            return;
        }
        if (c()) {
            this.r = true;
            this.n = false;
            androidx.databinding.b<j, ViewDataBinding, Void> bVar = this.q;
            if (bVar != null) {
                bVar.a(this, 1, null);
                if (this.n) {
                    this.q.a(this, 2, null);
                }
            }
            if (!this.n) {
                b();
                androidx.databinding.b<j, ViewDataBinding, Void> bVar2 = this.q;
                if (bVar2 != null) {
                    bVar2.a(this, 3, null);
                }
            }
            this.r = false;
        }
    }

    static ViewDataBinding b(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(a.C0052a.f2234a);
        }
        return null;
    }

    public View d() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2, Object obj, int i3) {
        if (!this.y && a(i2, obj, i3)) {
            e();
        }
    }

    protected boolean b(int i2) {
        f fVar = this.o[i2];
        if (fVar != null) {
            return fVar.a();
        }
        return false;
    }

    protected void e() {
        ViewDataBinding viewDataBinding = this.v;
        if (viewDataBinding != null) {
            viewDataBinding.e();
            return;
        }
        p pVar = this.w;
        if (pVar == null || pVar.getLifecycle().a().a(i.b.STARTED)) {
            synchronized (this) {
                if (this.m) {
                    return;
                }
                this.m = true;
                if (f2203d) {
                    this.s.postFrameCallback(this.t);
                } else {
                    this.u.post(this.l);
                }
            }
        }
    }

    private boolean b(int i2, Object obj, a aVar) {
        if (obj == null) {
            return b(i2);
        }
        f fVar = this.o[i2];
        if (fVar == null) {
            a(i2, obj, aVar);
            return true;
        }
        if (fVar.b() == obj) {
            return false;
        }
        b(i2);
        a(i2, obj, aVar);
        return true;
    }

    protected boolean a(int i2, LiveData<?> liveData) {
        this.y = true;
        try {
            return b(i2, liveData, h);
        } finally {
            this.y = false;
        }
    }

    protected void a(int i2, Object obj, a aVar) {
        if (obj == null) {
            return;
        }
        f fVarA = this.o[i2];
        if (fVarA == null) {
            fVarA = aVar.a(this, i2);
            this.o[i2] = fVarA;
            p pVar = this.w;
            if (pVar != null) {
                fVarA.a(pVar);
            }
        }
        fVarA.a(obj);
    }

    protected static Object[] a(androidx.databinding.d dVar, View view, int i2, b bVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        a(dVar, view, objArr, bVar, sparseIntArray, true);
        return objArr;
    }

    protected static int a(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    protected static double a(Double d2) {
        if (d2 == null) {
            return 0.0d;
        }
        return d2.doubleValue();
    }

    protected static boolean a(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(androidx.databinding.d r16, android.view.View r17, java.lang.Object[] r18, androidx.databinding.ViewDataBinding.b r19, android.util.SparseIntArray r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.a(androidx.databinding.d, android.view.View, java.lang.Object[], androidx.databinding.ViewDataBinding$b, android.util.SparseIntArray, boolean):void");
    }

    private static int a(String str, int i2, b bVar, int i3) {
        CharSequence charSequenceSubSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = bVar.f2208a[i3];
        int length = strArr.length;
        while (i2 < length) {
            if (TextUtils.equals(charSequenceSubSequence, strArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    private static int a(ViewGroup viewGroup, int i2) {
        String str = (String) viewGroup.getChildAt(i2).getTag();
        String strSubstring = str.substring(0, str.length() - 1);
        int length = strSubstring.length();
        int childCount = viewGroup.getChildCount();
        for (int i3 = i2 + 1; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(strSubstring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    return i2;
                }
                if (a(str2, length)) {
                    i2 = i3;
                }
            }
        }
        return i2;
    }

    private static boolean a(String str, int i2) {
        int length = str.length();
        if (length == i2) {
            return false;
        }
        while (i2 < length) {
            if (!Character.isDigit(str.charAt(i2))) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static int b(String str, int i2) {
        int iCharAt = 0;
        while (i2 < str.length()) {
            iCharAt = (iCharAt * 10) + (str.charAt(i2) - '0');
            i2++;
        }
        return iCharAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j() {
        while (true) {
            Reference<? extends ViewDataBinding> referencePoll = j.poll();
            if (referencePoll == null) {
                return;
            }
            if (referencePoll instanceof f) {
                ((f) referencePoll).a();
            }
        }
    }

    protected static <T extends ViewDataBinding> T a(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z, Object obj) {
        return (T) androidx.databinding.e.a(layoutInflater, i2, viewGroup, z, a(obj));
    }

    private static class f<T> extends WeakReference<ViewDataBinding> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f2214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d<T> f2215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f2216c;

        public f(ViewDataBinding viewDataBinding, int i, d<T> dVar) {
            super(viewDataBinding, ViewDataBinding.j);
            this.f2214a = i;
            this.f2215b = dVar;
        }

        public void a(p pVar) {
            this.f2215b.a(pVar);
        }

        public void a(T t) {
            a();
            this.f2216c = t;
            if (t != null) {
                this.f2215b.b(t);
            }
        }

        public boolean a() {
            boolean z;
            T t = this.f2216c;
            if (t != null) {
                this.f2215b.a(t);
                z = true;
            } else {
                z = false;
            }
            this.f2216c = null;
            return z;
        }

        public T b() {
            return this.f2216c;
        }

        protected ViewDataBinding c() {
            ViewDataBinding viewDataBinding = (ViewDataBinding) get();
            if (viewDataBinding == null) {
                a();
            }
            return viewDataBinding;
        }
    }

    private static class h extends g.a implements d<androidx.databinding.g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<androidx.databinding.g> f2218a;

        @Override // androidx.databinding.ViewDataBinding.d
        public void a(p pVar) {
        }

        public h(ViewDataBinding viewDataBinding, int i) {
            this.f2218a = new f<>(viewDataBinding, i, this);
        }

        public f<androidx.databinding.g> a() {
            return this.f2218a;
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void b(androidx.databinding.g gVar) {
            gVar.a(this);
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void a(androidx.databinding.g gVar) {
            gVar.b(this);
        }

        @Override // androidx.databinding.g.a
        public void a(androidx.databinding.g gVar, int i) {
            ViewDataBinding viewDataBindingC = this.f2218a.c();
            if (viewDataBindingC != null && this.f2218a.b() == gVar) {
                viewDataBindingC.b(this.f2218a.f2214a, gVar, i);
            }
        }
    }

    private static class e extends h.a implements d<androidx.databinding.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<androidx.databinding.h> f2213a;

        @Override // androidx.databinding.ViewDataBinding.d
        public void a(p pVar) {
        }

        public e(ViewDataBinding viewDataBinding, int i) {
            this.f2213a = new f<>(viewDataBinding, i, this);
        }

        public f<androidx.databinding.h> a() {
            return this.f2213a;
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void b(androidx.databinding.h hVar) {
            hVar.a(this);
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void a(androidx.databinding.h hVar) {
            hVar.b(this);
        }
    }

    private static class g extends i.a implements d<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<i> f2217a;

        @Override // androidx.databinding.ViewDataBinding.d
        public void a(p pVar) {
        }

        public g(ViewDataBinding viewDataBinding, int i) {
            this.f2217a = new f<>(viewDataBinding, i, this);
        }

        public f<i> a() {
            return this.f2217a;
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void b(i iVar) {
            iVar.a(this);
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void a(i iVar) {
            iVar.b(this);
        }
    }

    private static class c implements d<LiveData<?>>, x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<LiveData<?>> f2211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p f2212b;

        public c(ViewDataBinding viewDataBinding, int i) {
            this.f2211a = new f<>(viewDataBinding, i, this);
        }

        @Override // androidx.databinding.ViewDataBinding.d
        public void a(p pVar) {
            LiveData<?> liveDataB = this.f2211a.b();
            if (liveDataB != null) {
                if (this.f2212b != null) {
                    liveDataB.b((x<? super Object>) this);
                }
                if (pVar != null) {
                    liveDataB.a(pVar, this);
                }
            }
            this.f2212b = pVar;
        }

        public f<LiveData<?>> a() {
            return this.f2211a;
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void b(LiveData<?> liveData) {
            p pVar = this.f2212b;
            if (pVar != null) {
                liveData.a(pVar, this);
            }
        }

        @Override // androidx.databinding.ViewDataBinding.d
        /* JADX INFO: renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void a(LiveData<?> liveData) {
            liveData.b((x<? super Object>) this);
        }

        @Override // androidx.lifecycle.x
        public void onChanged(Object obj) {
            ViewDataBinding viewDataBindingC = this.f2211a.c();
            if (viewDataBindingC != null) {
                viewDataBindingC.b(this.f2211a.f2214a, this.f2211a.b(), 0);
            }
        }
    }

    static class OnStartListener implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<ViewDataBinding> f2207a;

        private OnStartListener(ViewDataBinding viewDataBinding) {
            this.f2207a = new WeakReference<>(viewDataBinding);
        }

        @y(a = i.a.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f2207a.get();
            if (viewDataBinding != null) {
                viewDataBinding.a();
            }
        }
    }
}
