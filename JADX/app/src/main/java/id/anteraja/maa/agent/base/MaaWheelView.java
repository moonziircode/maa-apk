package id.anteraja.maa.agent.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MaaWheelView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12032a = "MaaWheelView";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<String> f12033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12035d;
    int e;
    int f;
    Runnable g;
    int h;
    int i;
    int[] j;
    Paint k;
    int l;
    private Context m;
    private LinearLayout n;
    private int o;
    private a p;

    public static class a {
        public void a(int i, String str) {
        }
    }

    public MaaWheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12034c = 1;
        this.e = 1;
        this.h = 50;
        this.i = 0;
        this.o = -1;
        a(context);
    }

    public List<String> getItems() {
        return this.f12033b;
    }

    public void setItems(List<String> list) {
        if (this.f12033b == null) {
            this.f12033b = new ArrayList();
        }
        this.f12033b.clear();
        this.f12033b.addAll(list);
        for (int i = 0; i < this.f12034c; i++) {
            this.f12033b.add(0, BuildConfig.FLAVOR);
            this.f12033b.add(BuildConfig.FLAVOR);
        }
        b();
    }

    public int getOffset() {
        return this.f12034c;
    }

    public void setOffset(int i) {
        this.f12034c = i;
    }

    private void a(Context context) {
        this.m = context;
        setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.n);
        this.g = new Runnable() { // from class: id.anteraja.maa.agent.base.-$$Lambda$MaaWheelView$ADf79Lg2uGGKa3DLPIeEQ6mEVW8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        int scrollY = getScrollY();
        int i = this.f;
        if (i - scrollY == 0) {
            int i2 = this.i;
            final int i3 = i % i2;
            final int i4 = i / i2;
            if (i3 == 0) {
                this.e = i4 + this.f12034c;
                d();
                return;
            } else if (i3 > i2 / 2) {
                post(new Runnable() { // from class: id.anteraja.maa.agent.base.MaaWheelView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MaaWheelView maaWheelView = MaaWheelView.this;
                        maaWheelView.smoothScrollTo(0, (maaWheelView.f - i3) + MaaWheelView.this.i);
                        MaaWheelView maaWheelView2 = MaaWheelView.this;
                        maaWheelView2.e = i4 + maaWheelView2.f12034c + 1;
                        MaaWheelView.this.d();
                    }
                });
                return;
            } else {
                post(new Runnable() { // from class: id.anteraja.maa.agent.base.MaaWheelView.2
                    @Override // java.lang.Runnable
                    public void run() {
                        MaaWheelView maaWheelView = MaaWheelView.this;
                        maaWheelView.smoothScrollTo(0, maaWheelView.f - i3);
                        MaaWheelView maaWheelView2 = MaaWheelView.this;
                        maaWheelView2.e = i4 + maaWheelView2.f12034c;
                        MaaWheelView.this.d();
                    }
                });
                return;
            }
        }
        this.f = getScrollY();
        postDelayed(this.g, this.h);
    }

    public void a() {
        this.f = getScrollY();
        postDelayed(this.g, this.h);
    }

    private void b() {
        this.f12035d = (this.f12034c * 2) + 1;
        this.n.removeAllViews();
        Iterator<String> it = this.f12033b.iterator();
        while (it.hasNext()) {
            this.n.addView(a(it.next()));
        }
        a(0);
    }

    private TextView a(String str) {
        TextView textView = new TextView(this.m);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 14.0f);
        textView.setText(str);
        textView.setGravity(17);
        int iA = a(16.0f);
        int iA2 = a(8.0f);
        textView.setPadding(iA, iA2, iA, iA2);
        if (this.i == 0) {
            this.i = a(textView);
            this.n.setLayoutParams(new FrameLayout.LayoutParams(-1, this.i * this.f12035d));
            setLayoutParams(new LinearLayout.LayoutParams(((LinearLayout.LayoutParams) getLayoutParams()).width, this.i * this.f12035d));
        }
        return textView;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a(i2);
        if (i2 > i4) {
            this.o = 1;
        } else {
            this.o = 0;
        }
    }

    private void a(int i) {
        int i2 = this.i;
        int i3 = this.f12034c;
        int i4 = (i / i2) + i3;
        int i5 = i % i2;
        int i6 = i / i2;
        if (i5 == 0) {
            i4 = i6 + i3;
        } else if (i5 > i2 / 2) {
            i4 = i6 + i3 + 1;
        }
        int childCount = this.n.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            TextView textView = (TextView) this.n.getChildAt(i7);
            if (textView == null) {
                return;
            }
            if (i4 == i7) {
                textView.setTextColor(androidx.core.content.a.c(this.m, b.c.f11192c));
            } else {
                textView.setTextColor(Color.parseColor("#bbbbbb"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] c() {
        if (this.j == null) {
            this.j = new int[]{(i + 10) * i, (i + 10) * (i + 1)};
            int i = this.i;
            int i2 = this.f12034c;
        }
        return this.j;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (this.l == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) this.m).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            this.l = displayMetrics.widthPixels;
        }
        if (this.k == null) {
            Paint paint = new Paint();
            this.k = paint;
            paint.setColor(androidx.core.content.a.c(this.m, b.c.f11192c));
            this.k.setStrokeWidth(a(1.0f));
        }
        super.setBackground(new Drawable() { // from class: id.anteraja.maa.agent.base.MaaWheelView.3
            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                canvas.drawLine(MaaWheelView.this.l / 6, MaaWheelView.this.c()[0], (MaaWheelView.this.l * 5) / 6, MaaWheelView.this.c()[0], MaaWheelView.this.k);
                canvas.drawLine(MaaWheelView.this.l / 6, MaaWheelView.this.c()[1], (MaaWheelView.this.l * 5) / 6, MaaWheelView.this.c()[1], MaaWheelView.this.k);
            }
        });
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.l = i;
        setBackground(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        a aVar = this.p;
        if (aVar != null) {
            int i = this.e;
            aVar.a(i, this.f12033b.get(i));
        }
    }

    public void setSeletion(final int i) {
        this.e = this.f12034c + i;
        post(new Runnable() { // from class: id.anteraja.maa.agent.base.MaaWheelView.4
            @Override // java.lang.Runnable
            public void run() {
                MaaWheelView maaWheelView = MaaWheelView.this;
                maaWheelView.smoothScrollTo(0, i * maaWheelView.i);
            }
        });
    }

    public String getSeletedItem() {
        return this.f12033b.get(this.e);
    }

    public int getSeletedIndex() {
        return this.e - this.f12034c;
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        super.fling(i / 3);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public a getOnWheelViewListener() {
        return this.p;
    }

    public void setOnWheelViewListener(a aVar) {
        this.p = aVar;
    }

    private int a(float f) {
        return (int) ((f * this.m.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int a(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        return view.getMeasuredHeight();
    }
}
