package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p320k5.C9462y6;
import p423w7.C11862s;

/* renamed from: l5.t6 */
/* loaded from: classes3.dex */
public final class C10003t6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f42883q;

    /* renamed from: r */
    public final /* synthetic */ C9462y6 f42884r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10003t6(InterfaceC2717d interfaceC2717d, Context context, C9462y6 c9462y6) {
        super(2, interfaceC2717d);
        this.f42883q = context;
        this.f42884r = c9462y6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10003t6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10003t6(interfaceC2717d, this.f42883q, this.f42884r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11862s c11862s = AbstractC9037E6.f37813a;
        C9462y6 c9462y6 = this.f42884r;
        String m15700c = c9462y6.m15700c();
        Context context = this.f42883q;
        C9462y6 m15136e = AbstractC9037E6.m15136e(context, m15700c);
        if (m15136e == null) {
            m15136e = c9462y6.f39956j ? AbstractC9037E6.m15136e(context, C9462y6.m15698a(c9462y6, null, null, 0L, 0, 511).m15700c()) : null;
        }
        if (m15136e != null) {
            if (m15136e.m15699b()) {
                m15136e = null;
            }
            if (m15136e != null) {
                return m15136e.m15701d();
            }
        }
        return null;
    }
}
