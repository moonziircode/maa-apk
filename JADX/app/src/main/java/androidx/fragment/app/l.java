package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.a;

/* JADX INFO: loaded from: classes.dex */
class l implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2448a;

    l(n nVar) {
        this.f2448a = nVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        w wVarI;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f2448a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.c.f2282d);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(a.c.e);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.c.f, -1);
        String string = typedArrayObtainStyledAttributes.getString(a.c.g);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !j.a(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        e eVarC = resourceId != -1 ? this.f2448a.c(resourceId) : null;
        if (eVarC == null && string != null) {
            eVarC = this.f2448a.a(string);
        }
        if (eVarC == null && id2 != -1) {
            eVarC = this.f2448a.c(id2);
        }
        if (n.a(2)) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + eVarC);
        }
        if (eVarC == null) {
            eVarC = this.f2448a.C().c(context.getClassLoader(), attributeValue);
            eVarC.mFromLayout = true;
            eVarC.mFragmentId = resourceId != 0 ? resourceId : id2;
            eVarC.mContainerId = id2;
            eVarC.mTag = string;
            eVarC.mInLayout = true;
            eVarC.mFragmentManager = this.f2448a;
            eVarC.mHost = this.f2448a.l();
            eVarC.onInflate(this.f2448a.l().g(), attributeSet, eVarC.mSavedFragmentState);
            wVarI = this.f2448a.i(eVarC);
            this.f2448a.j(eVarC);
        } else {
            if (eVarC.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            eVarC.mInLayout = true;
            eVarC.mFragmentManager = this.f2448a;
            eVarC.mHost = this.f2448a.l();
            eVarC.onInflate(this.f2448a.l().g(), attributeSet, eVarC.mSavedFragmentState);
            wVarI = this.f2448a.i(eVarC);
        }
        wVarI.c();
        wVarI.d();
        if (eVarC.mView == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            eVarC.mView.setId(resourceId);
        }
        if (eVarC.mView.getTag() == null) {
            eVarC.mView.setTag(string);
        }
        return eVarC.mView;
    }
}
