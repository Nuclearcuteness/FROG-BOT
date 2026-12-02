package p320k5;

import android.database.sqlite.SQLiteException;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.d7 */
/* loaded from: classes3.dex */
public final class C9265d7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f39049q;

    /* renamed from: r */
    public final /* synthetic */ C9285f7 f39050r;

    /* renamed from: s */
    public final /* synthetic */ C9245b7 f39051s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9265d7(InterfaceC2717d interfaceC2717d, String str, C9245b7 c9245b7, C9285f7 c9285f7) {
        super(2, interfaceC2717d);
        this.f39049q = str;
        this.f39050r = c9285f7;
        this.f39051s = c9245b7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9265d7 c9265d7 = (C9265d7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9265d7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9285f7 c9285f7 = this.f39050r;
        return new C9265d7(interfaceC2717d, this.f39049q, this.f39051s, c9285f7);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9245b7 c9245b7 = this.f39051s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = C9285f7.f39142o;
        String str = this.f39049q;
        boolean contains = set.contains(str);
        C0900B c0900b = C0900B.f3255a;
        if (!contains) {
            try {
                this.f39050r.getWritableDatabase().execSQL("INSERT OR REPLACE INTO playback_sources (mode, item_id, entry_id, source_id) VALUES (?, ?, ?, ?)", new Object[]{new Integer(c9245b7.f38979a.f37946m), c9245b7.f38980b, c9245b7.f38981c, str});
            } catch (SQLiteException unused) {
            }
        }
        return c0900b;
    }
}
