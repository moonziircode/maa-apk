package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.MaaItemValue;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements MaaItemValueDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.j f16719c;

    public d(androidx.k.f fVar) {
        this.f16717a = fVar;
        this.f16718b = new androidx.k.c<MaaItemValue>(fVar) { // from class: id.anteraja.maa.db.service.room.d.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR REPLACE INTO `itemValue`(`itemPrice`) VALUES (?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, MaaItemValue maaItemValue) {
                fVar2.bindLong(1, maaItemValue.getItemPrice());
            }
        };
        this.f16719c = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.d.2
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM itemValue";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.MaaItemValueDao
    public void a(List<MaaItemValue> list) {
        this.f16717a.f();
        try {
            this.f16718b.a((Iterable) list);
            this.f16717a.i();
        } finally {
            this.f16717a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaItemValueDao
    public void b() {
        androidx.m.a.f fVarC = this.f16719c.c();
        this.f16717a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16717a.i();
        } finally {
            this.f16717a.g();
            this.f16719c.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaItemValueDao
    public List<MaaItemValue> a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM itemValue", 0);
        Cursor cursorA = this.f16717a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("itemPrice");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new MaaItemValue(cursorA.getInt(columnIndexOrThrow)));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
