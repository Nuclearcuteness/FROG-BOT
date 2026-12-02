package p320k5;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.c7 */
/* loaded from: classes3.dex */
public final class C9255c7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9285f7 f39011q;

    /* renamed from: r */
    public final /* synthetic */ C9245b7 f39012r;

    /* renamed from: s */
    public final /* synthetic */ String f39013s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9255c7(InterfaceC2717d interfaceC2717d, String str, C9245b7 c9245b7, C9285f7 c9285f7) {
        super(2, interfaceC2717d);
        this.f39011q = c9285f7;
        this.f39012r = c9245b7;
        this.f39013s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9255c7 c9255c7 = (C9255c7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9255c7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9255c7(interfaceC2717d, this.f39013s, this.f39012r, this.f39011q);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9245b7 c9245b7 = this.f39012r;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            SQLiteDatabase writableDatabase = this.f39011q.getWritableDatabase();
            String[] strArr = {String.valueOf(c9245b7.f38979a.f37946m), c9245b7.f38980b, c9245b7.f38981c, this.f39013s};
            writableDatabase.beginTransaction();
            try {
                writableDatabase.delete("playback_sources", "mode = ? AND item_id = ? AND entry_id = ? AND source_id = ?", strArr);
                writableDatabase.execSQL("UPDATE master_routes SET retired = 1 WHERE mode = ? AND item_id = ? AND entry_id = ? AND source_id = ?", strArr);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLiteException unused) {
        }
        return C0900B.f3255a;
    }
}
