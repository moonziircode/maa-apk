package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.a;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.g.v;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8588a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8591d;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.C0008a.C);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8590c = true;
        this.f8591d = true;
        v.a(this, new androidx.core.g.a() { // from class: com.google.android.material.internal.CheckableImageButton.1
            @Override // androidx.core.g.a
            public void d(View view, AccessibilityEvent accessibilityEvent) {
                super.d(view, accessibilityEvent);
                accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
            }

            @Override // androidx.core.g.a
            public void a(View view, androidx.core.g.a.c cVar) {
                super.a(view, cVar);
                cVar.a(CheckableImageButton.this.a());
                cVar.b(CheckableImageButton.this.isChecked());
            }
        });
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.f8590c || this.f8589b == z) {
            return;
        }
        this.f8589b = z;
        refreshDrawableState();
        sendAccessibilityEvent(RecyclerView.f.FLAG_MOVED);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f8589b;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f8589b);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.f8591d) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f8589b) {
            int[] iArr = f8588a;
            return mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
        }
        return super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f8593a = this.f8589b;
        return aVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setChecked(aVar.f8593a);
    }

    public void setCheckable(boolean z) {
        if (this.f8590c != z) {
            this.f8590c = z;
            sendAccessibilityEvent(0);
        }
    }

    public boolean a() {
        return this.f8590c;
    }

    public void setPressable(boolean z) {
        this.f8591d = z;
    }

    static class a extends androidx.e.a.a {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.ClassLoaderCreator<a>() { // from class: com.google.android.material.internal.CheckableImageButton.a.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i) {
                return new a[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f8593a;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel);
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8593a ? 1 : 0);
        }

        private void a(Parcel parcel) {
            this.f8593a = parcel.readInt() == 1;
        }
    }
}
