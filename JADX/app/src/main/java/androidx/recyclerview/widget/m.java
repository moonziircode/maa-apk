package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.g.v;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class m extends androidx.core.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RecyclerView f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3235b;

    public m(RecyclerView recyclerView) {
        this.f3234a = recyclerView;
        androidx.core.g.a aVarC = c();
        if (aVarC != null && (aVarC instanceof a)) {
            this.f3235b = (a) aVarC;
        } else {
            this.f3235b = new a(this);
        }
    }

    boolean b() {
        return this.f3234a.v();
    }

    @Override // androidx.core.g.a
    public boolean a(View view, int i, Bundle bundle) {
        if (super.a(view, i, bundle)) {
            return true;
        }
        if (b() || this.f3234a.getLayoutManager() == null) {
            return false;
        }
        return this.f3234a.getLayoutManager().a(i, bundle);
    }

    @Override // androidx.core.g.a
    public void a(View view, androidx.core.g.a.c cVar) {
        super.a(view, cVar);
        if (b() || this.f3234a.getLayoutManager() == null) {
            return;
        }
        this.f3234a.getLayoutManager().a(cVar);
    }

    @Override // androidx.core.g.a
    public void d(View view, AccessibilityEvent accessibilityEvent) {
        super.d(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || b()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().a(accessibilityEvent);
        }
    }

    public androidx.core.g.a c() {
        return this.f3235b;
    }

    public static class a extends androidx.core.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m f3236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<View, androidx.core.g.a> f3237b = new WeakHashMap();

        public a(m mVar) {
            this.f3236a = mVar;
        }

        void c(View view) {
            androidx.core.g.a aVarB = v.b(view);
            if (aVarB == null || aVarB == this) {
                return;
            }
            this.f3237b.put(view, aVarB);
        }

        androidx.core.g.a d(View view) {
            return this.f3237b.remove(view);
        }

        @Override // androidx.core.g.a
        public void a(View view, androidx.core.g.a.c cVar) {
            if (!this.f3236a.b() && this.f3236a.f3234a.getLayoutManager() != null) {
                this.f3236a.f3234a.getLayoutManager().a(view, cVar);
                androidx.core.g.a aVar = this.f3237b.get(view);
                if (aVar != null) {
                    aVar.a(view, cVar);
                    return;
                } else {
                    super.a(view, cVar);
                    return;
                }
            }
            super.a(view, cVar);
        }

        @Override // androidx.core.g.a
        public boolean a(View view, int i, Bundle bundle) {
            if (!this.f3236a.b() && this.f3236a.f3234a.getLayoutManager() != null) {
                androidx.core.g.a aVar = this.f3237b.get(view);
                if (aVar != null) {
                    if (aVar.a(view, i, bundle)) {
                        return true;
                    }
                } else if (super.a(view, i, bundle)) {
                    return true;
                }
                return this.f3236a.f3234a.getLayoutManager().a(view, i, bundle);
            }
            return super.a(view, i, bundle);
        }

        @Override // androidx.core.g.a
        public void a(View view, int i) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                aVar.a(view, i);
            } else {
                super.a(view, i);
            }
        }

        @Override // androidx.core.g.a
        public void a(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                aVar.a(view, accessibilityEvent);
            } else {
                super.a(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.g.a
        public boolean b(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                return aVar.b(view, accessibilityEvent);
            }
            return super.b(view, accessibilityEvent);
        }

        @Override // androidx.core.g.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.g.a
        public void d(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                aVar.d(view, accessibilityEvent);
            } else {
                super.d(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.g.a
        public boolean a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.g.a aVar = this.f3237b.get(viewGroup);
            if (aVar != null) {
                return aVar.a(viewGroup, view, accessibilityEvent);
            }
            return super.a(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.g.a
        public androidx.core.g.a.d a(View view) {
            androidx.core.g.a aVar = this.f3237b.get(view);
            if (aVar != null) {
                return aVar.a(view);
            }
            return super.a(view);
        }
    }
}
