package com.esafirm.imagepicker.features;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.z;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImagePickerActivity extends androidx.appcompat.app.d implements f, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.appcompat.app.a f4497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f4498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f4499c;

    @Override // com.esafirm.imagepicker.features.f
    public void a(List<Image> list) {
    }

    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(com.esafirm.imagepicker.helper.f.a(context));
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(0);
        Intent intent = getIntent();
        if (intent == null || intent.getExtras() == null) {
            com.esafirm.imagepicker.helper.e.a().b("This should not happen. Please open an issue!");
            finish();
            return;
        }
        this.f4499c = (c) getIntent().getExtras().getParcelable(c.class.getSimpleName());
        com.esafirm.imagepicker.features.b.a aVar = (com.esafirm.imagepicker.features.b.a) getIntent().getExtras().getParcelable(com.esafirm.imagepicker.features.b.a.class.getSimpleName());
        if (!(aVar != null)) {
            setTheme(this.f4499c.n());
            setContentView(a.d.f4452a);
            e();
        } else {
            setContentView(d());
        }
        if (bundle != null) {
            this.f4498b = (e) getSupportFragmentManager().c(a.c.f4448a);
            return;
        }
        this.f4498b = e.a(this.f4499c, aVar);
        z zVarA = getSupportFragmentManager().a();
        zVarA.b(a.c.f4448a, this.f4498b);
        zVarA.b();
    }

    private FrameLayout d() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(a.c.f4448a);
        return frameLayout;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(a.e.f4456a, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        c cVar;
        MenuItem menuItemFindItem = menu.findItem(a.c.h);
        if (menuItemFindItem != null && (cVar = this.f4499c) != null) {
            menuItemFindItem.setVisible(cVar.d());
        }
        MenuItem menuItemFindItem2 = menu.findItem(a.c.i);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setTitle(com.esafirm.imagepicker.helper.a.c(this, this.f4499c));
            menuItemFindItem2.setVisible(this.f4498b.f());
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == a.c.i) {
            this.f4498b.a();
            return true;
        }
        if (itemId == a.c.h) {
            this.f4498b.d();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        if (this.f4498b.e()) {
            return;
        }
        super.onBackPressed();
    }

    private void e() {
        setSupportActionBar((Toolbar) findViewById(a.c.l));
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        this.f4497a = supportActionBar;
        if (supportActionBar != null) {
            Drawable drawableA = com.esafirm.imagepicker.helper.h.a(this);
            int iA = this.f4499c.a();
            if (iA != -1 && drawableA != null) {
                drawableA.setColorFilter(iA, PorterDuff.Mode.SRC_ATOP);
            }
            this.f4497a.a(true);
            this.f4497a.a(drawableA);
            this.f4497a.b(true);
        }
    }

    @Override // com.esafirm.imagepicker.features.f
    public void a(String str) {
        this.f4497a.a(str);
        supportInvalidateOptionsMenu();
    }

    @Override // com.esafirm.imagepicker.features.f
    public void a() {
        finish();
    }

    @Override // com.esafirm.imagepicker.features.f
    public void a(Intent intent) {
        setResult(-1, intent);
        finish();
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(boolean z) {
        this.f4498b.a(z);
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(List<Image> list, List<Folder> list2) {
        this.f4498b.a(list, list2);
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(Throwable th) {
        this.f4498b.a(th);
    }

    @Override // com.esafirm.imagepicker.features.i
    public void b() {
        this.f4498b.b();
    }

    @Override // com.esafirm.imagepicker.features.i
    public void c() {
        this.f4498b.c();
    }

    @Override // com.esafirm.imagepicker.features.i
    public void b(List<Image> list) {
        this.f4498b.b(list);
    }
}
