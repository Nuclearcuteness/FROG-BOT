package p396t3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p008B.AbstractC0203L;
import p172U1.C4662M;
import p373q5.C10712i;
import p405u5.EnumC11316c;
import p429x5.C11897g;
import p438y5.C12270g;
import p438y5.InterfaceC12268e;
import p447z5.InterfaceC12464b;

/* renamed from: t3.P */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11035P implements InterfaceC11037Q, InterfaceC12464b, InterfaceC12268e {

    /* renamed from: m */
    public final /* synthetic */ long f46911m;

    /* renamed from: n */
    public final /* synthetic */ Object f46912n;

    /* renamed from: o */
    public final /* synthetic */ Object f46913o;

    public /* synthetic */ C11035P(long j8, Object obj, Object obj2) {
        this.f46912n = obj;
        this.f46913o = obj2;
        this.f46911m = j8;
    }

    @Override // p438y5.InterfaceC12268e
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i8 = ((EnumC11316c) this.f46913o).f48048m;
        String num = Integer.toString(i8);
        String str = (String) this.f46912n;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, num});
        try {
            boolean z8 = rawQuery.getCount() > 0;
            rawQuery.close();
            long j8 = this.f46911m;
            if (z8) {
                sQLiteDatabase.execSQL(AbstractC0203L.m512m(j8, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i8)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i8));
            contentValues.put("events_dropped_count", Long.valueOf(j8));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // p447z5.InterfaceC12464b
    /* renamed from: b */
    public Object mo89b() {
        C11897g c11897g = (C11897g) this.f46912n;
        long m5259D = c11897g.f50294g.m5259D() + this.f46911m;
        C12270g c12270g = (C12270g) c11897g.f50290c;
        C10712i c10712i = (C10712i) this.f46913o;
        c12270g.getClass();
        c12270g.m19489e(new C11031N(m5259D, c10712i));
        return null;
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        C11046V c11046v = (C11046V) this.f46912n;
        c11046v.getClass();
        interfaceC11095n.mo18279x0(c11046v.f46947c, i8, ((C4662M) this.f46913o).m7715c(true), this.f46911m);
    }
}
