package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.UserPreference;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements UserPreferenceDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16768d;

    public r(androidx.k.f fVar) {
        this.f16765a = fVar;
        this.f16766b = new androidx.k.c<UserPreference>(fVar) { // from class: id.anteraja.maa.db.service.room.r.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR REPLACE INTO `userPreference`(`preferenceKey`,`preferenceValue`) VALUES (?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, UserPreference userPreference) {
                if (userPreference.getPreferenceKey() == null) {
                    fVar2.bindNull(1);
                } else {
                    fVar2.bindString(1, userPreference.getPreferenceKey());
                }
                if (userPreference.getPreferenceValue() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, userPreference.getPreferenceValue());
                }
            }
        };
        this.f16767c = new androidx.k.b<UserPreference>(fVar) { // from class: id.anteraja.maa.db.service.room.r.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `userPreference` SET `preferenceKey` = ?,`preferenceValue` = ? WHERE `preferenceKey` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, UserPreference userPreference) {
                if (userPreference.getPreferenceKey() == null) {
                    fVar2.bindNull(1);
                } else {
                    fVar2.bindString(1, userPreference.getPreferenceKey());
                }
                if (userPreference.getPreferenceValue() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, userPreference.getPreferenceValue());
                }
                if (userPreference.getPreferenceKey() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, userPreference.getPreferenceKey());
                }
            }
        };
        this.f16768d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.r.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM userPreference WHERE preferenceKey = ?";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.UserPreferenceDao
    public void a(UserPreference userPreference) {
        this.f16765a.f();
        try {
            this.f16766b.a(userPreference);
            this.f16765a.i();
        } finally {
            this.f16765a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.UserPreferenceDao
    public void b(String str) {
        androidx.m.a.f fVarC = this.f16768d.c();
        this.f16765a.f();
        try {
            if (str == null) {
                fVarC.bindNull(1);
            } else {
                fVarC.bindString(1, str);
            }
            fVarC.executeUpdateDelete();
            this.f16765a.i();
        } finally {
            this.f16765a.g();
            this.f16768d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.UserPreferenceDao
    public UserPreference a(String str) {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM userPreference where preferenceKey = ?", 1);
        if (str == null) {
            iVarA.bindNull(1);
        } else {
            iVarA.bindString(1, str);
        }
        Cursor cursorA = this.f16765a.a(iVarA);
        try {
            return cursorA.moveToFirst() ? new UserPreference(cursorA.getString(cursorA.getColumnIndexOrThrow("preferenceKey")), cursorA.getString(cursorA.getColumnIndexOrThrow("preferenceValue"))) : null;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
