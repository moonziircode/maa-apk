package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class lr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Button f11869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Chip f11870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Chip f11871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ChipGroup f11872d;
    public final HorizontalScrollView e;
    public final ViewPager2 f;
    private final ConstraintLayout g;

    private lr(ConstraintLayout constraintLayout, Button button, Chip chip, Chip chip2, ChipGroup chipGroup, HorizontalScrollView horizontalScrollView, ViewPager2 viewPager2) {
        this.g = constraintLayout;
        this.f11869a = button;
        this.f11870b = chip;
        this.f11871c = chip2;
        this.f11872d = chipGroup;
        this.e = horizontalScrollView;
        this.f = viewPager2;
    }

    public ConstraintLayout a() {
        return this.g;
    }

    public static lr a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cZ, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lr a(View view) {
        int i = b.f.bm;
        Button button = (Button) view.findViewById(i);
        if (button != null) {
            i = b.f.bY;
            Chip chip = (Chip) view.findViewById(i);
            if (chip != null) {
                i = b.f.bZ;
                Chip chip2 = (Chip) view.findViewById(i);
                if (chip2 != null) {
                    i = b.f.co;
                    ChipGroup chipGroup = (ChipGroup) view.findViewById(i);
                    if (chipGroup != null) {
                        i = b.f.in;
                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) view.findViewById(i);
                        if (horizontalScrollView != null) {
                            i = b.f.uB;
                            ViewPager2 viewPager2 = (ViewPager2) view.findViewById(i);
                            if (viewPager2 != null) {
                                return new lr((ConstraintLayout) view, button, chip, chip2, chipGroup, horizontalScrollView, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
