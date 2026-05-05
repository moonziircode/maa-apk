package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.a;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final FrameLayout f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final FrameLayout f479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.core.g.b f480d;
    final DataSetObserver e;
    PopupWindow.OnDismissListener f;
    boolean g;
    int h;
    private final b i;
    private final View j;
    private final ImageView k;
    private final int l;
    private final ViewTreeObserver.OnGlobalLayoutListener m;
    private ad n;
    private boolean o;
    private int p;

    public void setActivityChooserModel(d dVar) {
        this.f477a.a(dVar);
        if (c()) {
            b();
            a();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.k.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.k.setContentDescription(getContext().getString(i));
    }

    public void setProvider(androidx.core.g.b bVar) {
        this.f480d = bVar;
    }

    public boolean a() {
        if (c() || !this.o) {
            return false;
        }
        this.g = false;
        a(this.h);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void a(int i) {
        if (this.f477a.d() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.m);
        ?? r0 = this.f479c.getVisibility() == 0 ? 1 : 0;
        int iC = this.f477a.c();
        if (i != Integer.MAX_VALUE && iC > i + r0) {
            this.f477a.a(true);
            this.f477a.a(i - 1);
        } else {
            this.f477a.a(false);
            this.f477a.a(i);
        }
        ad listPopupWindow = getListPopupWindow();
        if (listPopupWindow.e()) {
            return;
        }
        if (this.g || r0 == 0) {
            this.f477a.a(true, r0);
        } else {
            this.f477a.a(false, false);
        }
        listPopupWindow.h(Math.min(this.f477a.a(), this.l));
        listPopupWindow.a_();
        androidx.core.g.b bVar = this.f480d;
        if (bVar != null) {
            bVar.a(true);
        }
        listPopupWindow.g().setContentDescription(getContext().getString(a.h.f168c));
        listPopupWindow.g().setSelector(new ColorDrawable(0));
    }

    public boolean b() {
        if (!c()) {
            return true;
        }
        getListPopupWindow().d();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.m);
        return true;
    }

    public boolean c() {
        return getListPopupWindow().e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d dVarD = this.f477a.d();
        if (dVarD != null) {
            dVarD.registerObserver(this.e);
        }
        this.o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d dVarD = this.f477a.d();
        if (dVarD != null) {
            dVarD.unregisterObserver(this.e);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.m);
        }
        if (c()) {
            b();
        }
        this.o = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.j;
        if (this.f479c.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.j.layout(0, 0, i3 - i, i4 - i2);
        if (c()) {
            return;
        }
        b();
    }

    public d getDataModel() {
        return this.f477a.d();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.h = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.p = i;
    }

    ad getListPopupWindow() {
        if (this.n == null) {
            ad adVar = new ad(getContext());
            this.n = adVar;
            adVar.a(this.f477a);
            this.n.b(this);
            this.n.a(true);
            this.n.a((AdapterView.OnItemClickListener) this.i);
            this.n.a((PopupWindow.OnDismissListener) this.i);
        }
        return this.n;
    }

    private class b implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityChooserView f486a;

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((a) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    this.f486a.a(Reader.READ_DONE);
                    return;
                }
                throw new IllegalArgumentException();
            }
            this.f486a.b();
            if (this.f486a.g) {
                if (i > 0) {
                    this.f486a.f477a.d().c(i);
                    return;
                }
                return;
            }
            if (!this.f486a.f477a.e()) {
                i++;
            }
            Intent intentB = this.f486a.f477a.d().b(i);
            if (intentB != null) {
                intentB.addFlags(524288);
                this.f486a.getContext().startActivity(intentB);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == this.f486a.f479c) {
                this.f486a.b();
                Intent intentB = this.f486a.f477a.d().b(this.f486a.f477a.d().a(this.f486a.f477a.b()));
                if (intentB != null) {
                    intentB.addFlags(524288);
                    this.f486a.getContext().startActivity(intentB);
                    return;
                }
                return;
            }
            if (view == this.f486a.f478b) {
                this.f486a.g = false;
                ActivityChooserView activityChooserView = this.f486a;
                activityChooserView.a(activityChooserView.h);
                return;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == this.f486a.f479c) {
                if (this.f486a.f477a.getCount() > 0) {
                    this.f486a.g = true;
                    ActivityChooserView activityChooserView = this.f486a;
                    activityChooserView.a(activityChooserView.h);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            if (this.f486a.f480d != null) {
                this.f486a.f480d.a(false);
            }
        }

        private void a() {
            if (this.f486a.f != null) {
                this.f486a.f.onDismiss();
            }
        }
    }

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActivityChooserView f482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f485d;
        private boolean e;
        private boolean f;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public void a(d dVar) {
            d dVarD = this.f482a.f477a.d();
            if (dVarD != null && this.f482a.isShown()) {
                dVarD.unregisterObserver(this.f482a.e);
            }
            this.f483b = dVar;
            if (dVar != null && this.f482a.isShown()) {
                dVar.registerObserver(this.f482a.e);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.f && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iA = this.f483b.a();
            if (!this.f485d && this.f483b.b() != null) {
                iA--;
            }
            int iMin = Math.min(iA, this.f484c);
            return this.f ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.f485d && this.f483b.b() != null) {
                i++;
            }
            return this.f483b.a(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    if (view != null && view.getId() == 1) {
                        return view;
                    }
                    View viewInflate = LayoutInflater.from(this.f482a.getContext()).inflate(a.g.e, viewGroup, false);
                    viewInflate.setId(1);
                    ((TextView) viewInflate.findViewById(a.f.O)).setText(this.f482a.getContext().getString(a.h.f167b));
                    return viewInflate;
                }
                throw new IllegalArgumentException();
            }
            if (view == null || view.getId() != a.f.t) {
                view = LayoutInflater.from(this.f482a.getContext()).inflate(a.g.e, viewGroup, false);
            }
            PackageManager packageManager = this.f482a.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(a.f.s);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(a.f.O)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f485d && i == 0 && this.e) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        public int a() {
            int i = this.f484c;
            this.f484c = Reader.READ_DONE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            View view = null;
            int iMax = 0;
            for (int i2 = 0; i2 < count; i2++) {
                view = getView(i2, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.f484c = i;
            return iMax;
        }

        public void a(int i) {
            if (this.f484c != i) {
                this.f484c = i;
                notifyDataSetChanged();
            }
        }

        public ResolveInfo b() {
            return this.f483b.b();
        }

        public void a(boolean z) {
            if (this.f != z) {
                this.f = z;
                notifyDataSetChanged();
            }
        }

        public int c() {
            return this.f483b.a();
        }

        public d d() {
            return this.f483b;
        }

        public void a(boolean z, boolean z2) {
            if (this.f485d == z && this.e == z2) {
                return;
            }
            this.f485d = z;
            this.e = z2;
            notifyDataSetChanged();
        }

        public boolean e() {
            return this.f485d;
        }
    }

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[] f481a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            as asVarA = as.a(context, attributeSet, f481a);
            setBackgroundDrawable(asVarA.a(0));
            asVarA.b();
        }
    }
}
