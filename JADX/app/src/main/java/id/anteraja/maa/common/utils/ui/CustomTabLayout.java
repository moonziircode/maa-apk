package id.anteraja.maa.common.utils.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.i;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\u00112\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0016\u0010\u0016\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018J\u001a\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/common/utils/ui/CustomTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mTitles", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "mUnselectedTypeFace", "Landroid/graphics/Typeface;", "addOnTabSelectedListener", BuildConfig.FLAVOR, "addViews", "createCustomFontTextViewForTab", "Landroidx/appcompat/widget/AppCompatTextView;", "init", "setTitlesAtTabs", "titles", BuildConfig.FLAVOR, "setupWithViewPager", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "autoRefresh", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
public final class CustomTabLayout extends TabLayout {
    private final List<String> x;
    private Typeface y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.c(context, "context");
        this.x = new ArrayList();
        a(context, attributeSet);
    }

    private final void a(Context context, AttributeSet attributeSet) {
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/common/utils/ui/CustomTabLayout$addOnTabSelectedListener$1", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "onTabReselected", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements TabLayout.c {
        @Override // com.google.android.material.tabs.TabLayout.b
        public void c(TabLayout.f fVar) {
        }

        a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void b(TabLayout.f fVar) {
            View viewA = fVar != null ? fVar.a() : null;
            if (viewA instanceof AppCompatTextView) {
                ((AppCompatTextView) viewA).setTypeface(CustomTabLayout.this.y);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void a(TabLayout.f fVar) {
            View viewA = fVar != null ? fVar.a() : null;
            if (viewA instanceof AppCompatTextView) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewA;
                appCompatTextView.setTypeface(appCompatTextView.getTypeface(), 1);
            }
        }
    }

    private final void e() {
        a((TabLayout.c) new a());
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void a(ViewPager viewPager, boolean z) {
        super.a(viewPager, z);
        f();
    }

    private final void f() {
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f fVarA = a(i);
            if (fVarA != null) {
                AppCompatTextView appCompatTextViewG = g();
                if (i == 0) {
                    if (this.y == null) {
                        this.y = appCompatTextViewG.getTypeface();
                    }
                    appCompatTextViewG.setTypeface(appCompatTextViewG.getTypeface(), 1);
                }
                fVarA.a(appCompatTextViewG);
            }
        }
    }

    private final AppCompatTextView g() {
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        appCompatTextView.setGravity(17);
        i.a(appCompatTextView, a.e.f16465a);
        return appCompatTextView;
    }

    public final void setTitlesAtTabs(List<String> titles) {
        if (titles == null || titles.size() < getTabCount()) {
            return;
        }
        if (this.x.size() > 0) {
            this.x.clear();
        }
        this.x.addAll(titles);
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.f fVarA = a(i);
            if (fVarA != null) {
                View viewA = fVarA.a();
                if (viewA instanceof AppCompatTextView) {
                    ((AppCompatTextView) viewA).setText(this.x.get(i));
                }
            }
        }
    }
}
