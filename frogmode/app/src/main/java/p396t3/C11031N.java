package p396t3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import p014B5.AbstractC0362a;
import p172U1.C4662M;
import p301i6.AbstractC8318Q;
import p347n5.EnumC10297c;
import p373q5.C10712i;
import p438y5.InterfaceC12268e;

/* renamed from: t3.N */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11031N implements InterfaceC11037Q, InterfaceC11079h1, InterfaceC12268e {

    /* renamed from: m */
    public final /* synthetic */ long f46897m;

    /* renamed from: n */
    public final /* synthetic */ Object f46898n;

    public /* synthetic */ C11031N(long j8, Object obj) {
        this.f46898n = obj;
        this.f46897m = j8;
    }

    @Override // p438y5.InterfaceC12268e
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f46897m));
        C10712i c10712i = (C10712i) this.f46898n;
        String str = c10712i.f45627a;
        EnumC10297c enumC10297c = c10712i.f45629c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC0362a.m865a(enumC10297c))}) < 1) {
            contentValues.put("backend_name", c10712i.f45627a);
            contentValues.put("priority", Integer.valueOf(AbstractC0362a.m865a(enumC10297c)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        return c11008b0.m18010s(c11114t0, AbstractC8318Q.m13924t((C4662M) this.f46898n), 0, this.f46897m);
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        interfaceC11095n.mo18229C1(((C11046V) this.f46898n).f46947c, i8, this.f46897m);
    }

    public /* synthetic */ C11031N(long j8, C10712i c10712i) {
        this.f46897m = j8;
        this.f46898n = c10712i;
    }
}
