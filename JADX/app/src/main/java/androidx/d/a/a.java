package androidx.d.a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.d.a.b;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f2191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f2192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f2193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f2194d;
    protected int e;
    protected C0050a f;
    protected DataSetObserver g;
    protected androidx.d.a.b h;
    protected FilterQueryProvider i;

    public abstract View a(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract void a(View view, Context context, Cursor cursor);

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public a(Context context, Cursor cursor, boolean z) {
        a(context, cursor, z ? 1 : 2);
    }

    void a(Context context, Cursor cursor, int i) {
        if ((i & 1) == 1) {
            i |= 2;
            this.f2192b = true;
        } else {
            this.f2192b = false;
        }
        boolean z = cursor != null;
        this.f2193c = cursor;
        this.f2191a = z;
        this.f2194d = context;
        this.e = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.f = new C0050a();
            this.g = new b();
        } else {
            this.f = null;
            this.g = null;
        }
        if (z) {
            C0050a c0050a = this.f;
            if (c0050a != null) {
                cursor.registerContentObserver(c0050a);
            }
            DataSetObserver dataSetObserver = this.g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // androidx.d.a.b.a
    public Cursor a() {
        return this.f2193c;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f2191a || (cursor = this.f2193c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.f2191a || (cursor = this.f2193c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f2193c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.f2191a && (cursor = this.f2193c) != null && cursor.moveToPosition(i)) {
            return this.f2193c.getLong(this.e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f2191a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f2193c.moveToPosition(i)) {
            throw new IllegalStateException("couldn't move cursor to position " + i);
        }
        if (view == null) {
            view = a(this.f2194d, this.f2193c, viewGroup);
        }
        a(view, this.f2194d, this.f2193c);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f2191a) {
            return null;
        }
        this.f2193c.moveToPosition(i);
        if (view == null) {
            view = b(this.f2194d, this.f2193c, viewGroup);
        }
        a(view, this.f2194d, this.f2193c);
        return view;
    }

    public View b(Context context, Cursor cursor, ViewGroup viewGroup) {
        return a(context, cursor, viewGroup);
    }

    public void a(Cursor cursor) {
        Cursor cursorC = c(cursor);
        if (cursorC != null) {
            cursorC.close();
        }
    }

    public Cursor c(Cursor cursor) {
        Cursor cursor2 = this.f2193c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0050a c0050a = this.f;
            if (c0050a != null) {
                cursor2.unregisterContentObserver(c0050a);
            }
            DataSetObserver dataSetObserver = this.g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2193c = cursor;
        if (cursor != null) {
            C0050a c0050a2 = this.f;
            if (c0050a2 != null) {
                cursor.registerContentObserver(c0050a2);
            }
            DataSetObserver dataSetObserver2 = this.g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.e = cursor.getColumnIndexOrThrow("_id");
            this.f2191a = true;
            notifyDataSetChanged();
        } else {
            this.e = -1;
            this.f2191a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    public CharSequence b(Cursor cursor) {
        return cursor == null ? BuildConfig.FLAVOR : cursor.toString();
    }

    public Cursor a(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.i;
        if (filterQueryProvider != null) {
            return filterQueryProvider.runQuery(charSequence);
        }
        return this.f2193c;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.h == null) {
            this.h = new androidx.d.a.b(this);
        }
        return this.h;
    }

    protected void b() {
        Cursor cursor;
        if (!this.f2192b || (cursor = this.f2193c) == null || cursor.isClosed()) {
            return;
        }
        this.f2191a = this.f2193c.requery();
    }

    /* JADX INFO: renamed from: androidx.d.a.a$a, reason: collision with other inner class name */
    private class C0050a extends ContentObserver {
        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        C0050a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            a.this.b();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a.this.f2191a = true;
            a.this.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a.this.f2191a = false;
            a.this.notifyDataSetInvalidated();
        }
    }
}
