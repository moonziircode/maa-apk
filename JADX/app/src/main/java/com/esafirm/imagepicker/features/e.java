package com.esafirm.imagepicker.features;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.features.camera.DefaultCameraModule;
import com.esafirm.imagepicker.listeners.OnFolderClickListener;
import com.esafirm.imagepicker.listeners.OnImageClickListener;
import com.esafirm.imagepicker.listeners.OnImageSelectedListener;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import com.esafirm.imagepicker.view.SnackBarView;
import java.util.ArrayList;
import java.util.List;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.esafirm.imagepicker.helper.e f4528a = com.esafirm.imagepicker.helper.e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f4529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SnackBarView f4530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ProgressBar f4531d;
    private TextView e;
    private com.esafirm.imagepicker.features.f.a f;
    private g g;
    private com.esafirm.imagepicker.helper.b h;
    private c i;
    private f j;
    private Handler k;
    private ContentObserver l;
    private boolean m;

    public static e a(c cVar, com.esafirm.imagepicker.features.b.a aVar) {
        e eVar = new e();
        Bundle bundle = new Bundle();
        if (cVar != null) {
            bundle.putParcelable(c.class.getSimpleName(), cVar);
        }
        if (aVar != null) {
            bundle.putParcelable(com.esafirm.imagepicker.features.b.a.class.getSimpleName(), aVar);
        }
        eVar.setArguments(bundle);
        return eVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        j();
        if (this.j == null) {
            throw new RuntimeException("ImagePickerFragment needs an ImagePickerInteractionListener. This will be set automatically if the activity implements ImagePickerInteractionListener, and can be set manually with fragment.setInteractionListener(listener).");
        }
        if (bundle != null) {
            this.g.a((DefaultCameraModule) bundle.getSerializable("Key.CameraModule"));
        }
        if (this.m) {
            if (bundle != null) {
                return null;
            }
            d();
            return null;
        }
        c cVarH = h();
        if (cVarH == null) {
            com.esafirm.imagepicker.helper.d.a();
        }
        View viewInflate = layoutInflater.cloneInContext(new androidx.appcompat.view.d(getActivity(), cVarH.n())).inflate(a.d.f4453b, viewGroup, false);
        a(viewInflate);
        if (bundle == null) {
            a(cVarH, cVarH.k());
        } else {
            a(cVarH, bundle.getParcelableArrayList("Key.SelectedImages"));
            this.f.a(bundle.getParcelable("Key.Recycler"));
        }
        this.j.a(this.f.d());
        return viewInflate;
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.m = getArguments().containsKey(com.esafirm.imagepicker.features.b.a.class.getSimpleName());
        r();
    }

    private com.esafirm.imagepicker.features.c.a g() {
        if (this.m) {
            return i();
        }
        return h();
    }

    private c h() {
        if (this.i == null) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                com.esafirm.imagepicker.helper.d.a();
            }
            boolean zContainsKey = arguments.containsKey(c.class.getSimpleName());
            if (!arguments.containsKey(c.class.getSimpleName()) && !zContainsKey) {
                com.esafirm.imagepicker.helper.d.a();
            }
            this.i = (c) arguments.getParcelable(c.class.getSimpleName());
        }
        return this.i;
    }

    private com.esafirm.imagepicker.features.b.a i() {
        return (com.esafirm.imagepicker.features.b.a) getArguments().getParcelable(com.esafirm.imagepicker.features.b.a.class.getSimpleName());
    }

    private void a(View view) {
        this.f4531d = (ProgressBar) view.findViewById(a.c.j);
        this.e = (TextView) view.findViewById(a.c.m);
        this.f4529b = (RecyclerView) view.findViewById(a.c.k);
        this.f4530c = (SnackBarView) view.findViewById(a.c.f4450c);
    }

    private void a(final c cVar, ArrayList<Image> arrayList) {
        com.esafirm.imagepicker.features.f.a aVar = new com.esafirm.imagepicker.features.f.a(this.f4529b, cVar, getResources().getConfiguration().orientation);
        this.f = aVar;
        aVar.a(arrayList, new OnImageClickListener() { // from class: com.esafirm.imagepicker.features.-$$Lambda$e$8zNshYQZCZhQHDQlhcztEhyCFYM
            @Override // com.esafirm.imagepicker.listeners.OnImageClickListener
            public final boolean onImageClick(boolean z) {
                return this.f$0.b(z);
            }
        }, new OnFolderClickListener() { // from class: com.esafirm.imagepicker.features.-$$Lambda$e$5NgrlH2oGn8x3AuDMOhyghdL9po
            @Override // com.esafirm.imagepicker.listeners.OnFolderClickListener
            public final void onFolderClick(Folder folder) {
                this.f$0.a(folder);
            }
        });
        this.f.a(new OnImageSelectedListener() { // from class: com.esafirm.imagepicker.features.-$$Lambda$e$9DxUIWHF-uVKO_KSDrHOaxeWfF8
            @Override // com.esafirm.imagepicker.listeners.OnImageSelectedListener
            public final void onSelectionUpdate(List list) {
                this.f$0.a(cVar, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b(boolean z) {
        return this.f.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Folder folder) {
        a(folder.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, List list) {
        k();
        this.j.a(this.f.d());
        if (!com.esafirm.imagepicker.helper.a.a((com.esafirm.imagepicker.features.c.a) cVar, false) || list.isEmpty()) {
            return;
        }
        a();
    }

    private void j() {
        this.h = new com.esafirm.imagepicker.helper.b(getActivity());
        g gVar = new g(new com.esafirm.imagepicker.features.d.a(getActivity()));
        this.g = gVar;
        gVar.a(this);
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (this.m) {
            return;
        }
        l();
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("Key.CameraModule", this.g.a());
        if (this.m) {
            return;
        }
        bundle.putParcelable("Key.Recycler", this.f.a());
        bundle.putParcelableArrayList("Key.SelectedImages", (ArrayList) this.f.d());
    }

    void a(List<Image> list) {
        this.f.a(list);
        k();
    }

    void c(List<Folder> list) {
        this.f.b(list);
        k();
    }

    private void k() {
        this.j.a(this.f.c());
    }

    public void a() {
        this.g.a(this.f.d());
    }

    @Override // androidx.fragment.app.e, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.esafirm.imagepicker.features.f.a aVar = this.f;
        if (aVar != null) {
            aVar.a(configuration.orientation);
        }
    }

    private void l() {
        if (androidx.core.app.a.b(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m();
        } else {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.g.b();
        c cVarH = h();
        if (cVarH != null) {
            this.g.a(cVarH);
        }
    }

    private void n() {
        this.f4528a.c("Write External permission is not granted. Requesting permission");
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        if (androidx.core.app.a.a((Activity) getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
            requestPermissions(strArr, 23);
        } else if (!this.h.b("writeExternalRequested")) {
            this.h.a("writeExternalRequested");
            requestPermissions(strArr, 23);
        } else {
            this.f4530c.b(a.f.g, new View.OnClickListener() { // from class: com.esafirm.imagepicker.features.-$$Lambda$e$ny_xYVsnn5yl0snt__-Ge4eC23w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.c(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        p();
    }

    private void o() {
        this.f4528a.c("Write External permission is not granted. Requesting permission");
        ArrayList arrayList = new ArrayList(2);
        if (androidx.core.app.a.b(getActivity(), "android.permission.CAMERA") != 0) {
            arrayList.add("android.permission.CAMERA");
        }
        if (androidx.core.app.a.b(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (d(arrayList)) {
            requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 24);
            return;
        }
        if (!this.h.b("cameraRequested")) {
            this.h.a("cameraRequested");
            requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 24);
        } else if (this.m) {
            Toast.makeText(getActivity().getApplicationContext(), getString(a.f.f), 0).show();
            this.j.a();
        } else {
            this.f4530c.b(a.f.f, new View.OnClickListener() { // from class: com.esafirm.imagepicker.features.-$$Lambda$e$PP5ESKlbeqGOCdxm48Z-9SAs3Uw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.b(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        p();
    }

    private boolean d(List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (androidx.core.app.a.a((Activity) getActivity(), list.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 23) {
            if (iArr.length != 0 && iArr[0] == 0) {
                this.f4528a.a("Write External permission granted");
                m();
                return;
            }
            com.esafirm.imagepicker.helper.e eVar = this.f4528a;
            StringBuilder sb = new StringBuilder();
            sb.append("Permission not granted: results len = ");
            sb.append(iArr.length);
            sb.append(" Result code = ");
            sb.append(iArr.length > 0 ? Integer.valueOf(iArr[0]) : "(empty)");
            eVar.b(sb.toString());
            this.j.a();
            return;
        }
        if (i == 24) {
            if (iArr.length != 0 && iArr[0] == 0) {
                this.f4528a.a("Camera permission granted");
                q();
                return;
            }
            com.esafirm.imagepicker.helper.e eVar2 = this.f4528a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Permission not granted: results len = ");
            sb2.append(iArr.length);
            sb2.append(" Result code = ");
            sb2.append(iArr.length > 0 ? Integer.valueOf(iArr[0]) : "(empty)");
            eVar2.b(sb2.toString());
            this.j.a();
            return;
        }
        this.f4528a.a("Got unexpected permission result: " + i);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    private void p() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", requireActivity().getPackageName(), null));
        intent.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        startActivity(intent);
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2000) {
            if (i2 == -1) {
                this.g.a(getActivity(), intent, g());
            } else if (i2 == 0 && this.m) {
                this.g.c();
                this.j.a();
            }
        }
    }

    public void d() {
        if (Build.VERSION.SDK_INT >= 23) {
            boolean z = androidx.core.app.a.b(getActivity(), "android.permission.CAMERA") == 0;
            boolean z2 = androidx.core.app.a.b(getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
            if (z && z2) {
                q();
                return;
            } else {
                this.f4528a.c("Camera permission is not granted. Requesting permission");
                o();
                return;
            }
        }
        q();
    }

    private void q() {
        if (com.esafirm.imagepicker.features.camera.a.a(getActivity())) {
            this.g.a(this, g(), 2000);
        }
    }

    private void r() {
        if (this.m) {
            return;
        }
        if (this.k == null) {
            this.k = new Handler();
        }
        this.l = new ContentObserver(this.k) { // from class: com.esafirm.imagepicker.features.e.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                e.this.m();
            }
        };
        getActivity().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, this.l);
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        super.onDestroy();
        g gVar = this.g;
        if (gVar != null) {
            gVar.b();
            this.g.e();
        }
        if (this.l != null) {
            getActivity().getContentResolver().unregisterContentObserver(this.l);
            this.l = null;
        }
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.k = null;
        }
    }

    public boolean e() {
        if (this.m || !this.f.b()) {
            return false;
        }
        k();
        return true;
    }

    public boolean f() {
        return this.f.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof f) {
            this.j = (f) context;
        }
    }

    @Override // com.esafirm.imagepicker.features.i
    public void b(List<Image> list) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedImages", new ArrayList<>(list));
        this.j.a(intent);
    }

    @Override // com.esafirm.imagepicker.features.i
    public void c() {
        l();
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(List<Image> list, List<Folder> list2) {
        c cVarH = h();
        if (cVarH != null && cVarH.m()) {
            c(list2);
        } else {
            a(list);
        }
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(Throwable th) {
        Toast.makeText(getActivity(), th instanceof NullPointerException ? "Images do not exist" : "Unknown Error", 0).show();
    }

    @Override // com.esafirm.imagepicker.features.i
    public void a(boolean z) {
        this.f4531d.setVisibility(z ? 0 : 8);
        this.f4529b.setVisibility(z ? 8 : 0);
        this.e.setVisibility(8);
    }

    @Override // com.esafirm.imagepicker.features.i
    public void b() {
        this.f4531d.setVisibility(8);
        this.f4529b.setVisibility(8);
        this.e.setVisibility(0);
    }
}
