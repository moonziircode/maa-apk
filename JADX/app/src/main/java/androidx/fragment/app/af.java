package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class af extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ListAdapter f2349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ListView f2350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f2351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f2352d;
    View e;
    View f;
    CharSequence g;
    boolean h;
    private final Handler i = new Handler();
    private final Runnable j = new Runnable() { // from class: androidx.fragment.app.af.1
        @Override // java.lang.Runnable
        public void run() {
            af.this.f2350b.focusableViewAvailable(af.this.f2350b);
        }
    };
    private final AdapterView.OnItemClickListener k = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.af.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            af.this.a((ListView) adapterView, view, i, j);
        }
    };

    public void a(ListView listView, View view, int i, long j) {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a();
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        this.i.removeCallbacks(this.j);
        this.f2350b = null;
        this.h = false;
        this.f = null;
        this.e = null;
        this.f2351c = null;
        this.f2352d = null;
        super.onDestroyView();
    }

    public void a(ListAdapter listAdapter) {
        boolean z = this.f2349a != null;
        this.f2349a = listAdapter;
        ListView listView = this.f2350b;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.h || z) {
                return;
            }
            a(true, requireView().getWindowToken() != null);
        }
    }

    private void a(boolean z, boolean z2) {
        a();
        View view = this.e;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.f.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.f.clearAnimation();
            }
            this.e.setVisibility(8);
            this.f.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.f.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f.clearAnimation();
        }
        this.e.setVisibility(0);
        this.f.setVisibility(8);
    }

    private void a() {
        if (this.f2350b != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f2350b = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f2352d = textView;
            if (textView == null) {
                this.f2351c = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.e = view.findViewById(16711682);
            this.f = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById == null) {
                    throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                }
                throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
            }
            ListView listView = (ListView) viewFindViewById;
            this.f2350b = listView;
            View view2 = this.f2351c;
            if (view2 != null) {
                listView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.g;
                if (charSequence != null) {
                    this.f2352d.setText(charSequence);
                    this.f2350b.setEmptyView(this.f2352d);
                }
            }
        }
        this.h = true;
        this.f2350b.setOnItemClickListener(this.k);
        ListAdapter listAdapter = this.f2349a;
        if (listAdapter != null) {
            this.f2349a = null;
            a(listAdapter);
        } else if (this.e != null) {
            a(false, false);
        }
        this.i.post(this.j);
    }
}
