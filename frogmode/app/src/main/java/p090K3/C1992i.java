package p090K3;

import android.database.sqlite.SQLiteStatement;
import p081J3.InterfaceC1905d;

/* renamed from: K3.i */
/* loaded from: classes.dex */
public final class C1992i extends C1991h implements InterfaceC1905d {

    /* renamed from: n */
    public final SQLiteStatement f7195n;

    public C1992i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f7195n = sQLiteStatement;
    }

    /* renamed from: b */
    public final int m4152b() {
        return this.f7195n.executeUpdateDelete();
    }
}
