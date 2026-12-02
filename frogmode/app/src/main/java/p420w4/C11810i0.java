package p420w4;

import com.anilili.MiruroApp;
import java.util.Iterator;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w4.i0 */
/* loaded from: classes3.dex */
public final class C11810i0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ MiruroApp f50040q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11810i0(MiruroApp miruroApp, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50040q = miruroApp;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11810i0 c11810i0 = (C11810i0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11810i0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11810i0(this.f50040q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Iterator it = AbstractC1148q.m2345h0("app", "mode_1_live", "mode_2_live", "mode_3_live", "mode_4_live", "mode_5_live", "mode_6", "frog_manga_v1").iterator();
        while (it.hasNext()) {
            this.f50040q.getSharedPreferences((String) it.next(), 0).getAll();
        }
        return C0900B.f3255a;
    }
}
