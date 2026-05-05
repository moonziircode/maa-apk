package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.g.v;
import com.google.android.material.a;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Calendar f8432a;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8432a = s.c();
        if (i.a(getContext())) {
            setNextFocusLeftId(a.f.f8213a);
            setNextFocusRightId(a.f.f8214b);
        }
        v.a(this, new androidx.core.g.a() { // from class: com.google.android.material.datepicker.MaterialCalendarGridView.1
            @Override // androidx.core.g.a
            public void a(View view, androidx.core.g.a.c cVar) {
                super.a(view, cVar);
                cVar.a((Object) null);
            }
        });
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().a()) {
            super.setSelection(getAdapter().a());
        } else {
            super.setSelection(i);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().a()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m getAdapter() {
        return (m) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof m)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), m.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int iC;
        int iA;
        int iC2;
        int iA2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        m adapter = getAdapter();
        d<?> dVar = adapter.f8497c;
        c cVar = adapter.f8498d;
        Long item = adapter.getItem(adapter.a());
        Long item2 = adapter.getItem(adapter.b());
        for (androidx.core.f.d<Long, Long> dVar2 : dVar.d()) {
            if (dVar2.f2032a != null) {
                if (dVar2.f2033b == null) {
                    continue;
                } else {
                    long jLongValue = dVar2.f2032a.longValue();
                    long jLongValue2 = dVar2.f2033b.longValue();
                    if (a(item, item2, Long.valueOf(jLongValue), Long.valueOf(jLongValue2))) {
                        return;
                    }
                    if (jLongValue < item.longValue()) {
                        iC = adapter.a();
                        iA = adapter.e(iC) ? 0 : materialCalendarGridView.getChildAt(iC - 1).getRight();
                    } else {
                        materialCalendarGridView.f8432a.setTimeInMillis(jLongValue);
                        iC = adapter.c(materialCalendarGridView.f8432a.get(5));
                        iA = a(materialCalendarGridView.getChildAt(iC));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iC2 = Math.min(adapter.b(), getChildCount() - 1);
                        if (adapter.f(iC2)) {
                            iA2 = getWidth();
                        } else {
                            iA2 = materialCalendarGridView.getChildAt(iC2).getRight();
                        }
                    } else {
                        materialCalendarGridView.f8432a.setTimeInMillis(jLongValue2);
                        iC2 = adapter.c(materialCalendarGridView.f8432a.get(5));
                        iA2 = a(materialCalendarGridView.getChildAt(iC2));
                    }
                    int itemId = (int) adapter.getItemId(iC);
                    int itemId2 = (int) adapter.getItemId(iC2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (getNumColumns() + numColumns) - 1;
                        View childAt = materialCalendarGridView.getChildAt(numColumns);
                        canvas.drawRect(numColumns > iC ? 0 : iA, childAt.getTop() + cVar.f8446a.a(), iC2 > numColumns2 ? getWidth() : iA2, childAt.getBottom() - cVar.f8446a.b(), cVar.h);
                        itemId++;
                        materialCalendarGridView = this;
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    private void a(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter().b());
        } else if (i == 130) {
            setSelection(getAdapter().a());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    private static boolean a(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    private static int a(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }
}
