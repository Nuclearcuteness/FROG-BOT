package p320k5;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.e7 */
/* loaded from: classes3.dex */
public final class C9275e7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9285f7 f39100q;

    /* renamed from: r */
    public final /* synthetic */ C9245b7 f39101r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9275e7(C9285f7 c9285f7, C9245b7 c9245b7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39100q = c9285f7;
        this.f39101r = c9245b7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9275e7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9275e7(this.f39100q, this.f39101r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9245b7 c9245b7 = this.f39101r;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            Cursor rawQuery = this.f39100q.getReadableDatabase().rawQuery("SELECT COALESCE(\n                    (SELECT source_id FROM playback_sources WHERE mode = ?1 AND item_id = ?2 AND entry_id = ?3),\n                    (SELECT source_id FROM master_routes WHERE mode = ?1 AND item_id = ?2 AND entry_id = ?3 AND retired = 0)\n                )", new String[]{String.valueOf(c9245b7.f38979a.f37946m), c9245b7.f38980b, c9245b7.f38981c});
            try {
                String string = rawQuery.moveToFirst() ? rawQuery.getString(0) : null;
                rawQuery.close();
                return string;
            } finally {
            }
        } catch (SQLiteException unused) {
            return null;
        }
    }
}
