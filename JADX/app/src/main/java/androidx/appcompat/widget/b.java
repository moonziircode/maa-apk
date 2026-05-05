package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ActionBarContainer f667a;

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

    public b(ActionBarContainer actionBarContainer) {
        this.f667a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f667a.f458d) {
            if (this.f667a.f457c != null) {
                this.f667a.f457c.draw(canvas);
            }
        } else {
            if (this.f667a.f455a != null) {
                this.f667a.f455a.draw(canvas);
            }
            if (this.f667a.f456b == null || !this.f667a.e) {
                return;
            }
            this.f667a.f456b.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f667a.f458d) {
            if (this.f667a.f457c != null) {
                this.f667a.f457c.getOutline(outline);
            }
        } else if (this.f667a.f455a != null) {
            this.f667a.f455a.getOutline(outline);
        }
    }
}
