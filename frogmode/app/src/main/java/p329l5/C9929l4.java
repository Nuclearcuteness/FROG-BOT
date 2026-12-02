package p329l5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.Iterator;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5411w;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9460y4;
import p320k5.C9132P2;
import p320k5.C9256c8;
import p320k5.C9406s4;
import p322k7.AbstractC9502Z;
import p322k7.C9511e;

/* renamed from: l5.l4 */
/* loaded from: classes3.dex */
public final class C9929l4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42423q;

    /* renamed from: r */
    public final /* synthetic */ Context f42424r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42425s;

    /* renamed from: t */
    public final /* synthetic */ C5359i2 f42426t;

    /* renamed from: u */
    public final /* synthetic */ C5411w f42427u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9929l4(Context context, C9132P2 c9132p2, C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42424r = context;
        this.f42425s = c9132p2;
        this.f42426t = c5359i2;
        this.f42427u = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9929l4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9929l4(this.f42424r, this.f42425s, this.f42426t, this.f42427u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        boolean m12384B0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42423q;
        C5411w c5411w = this.f42427u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9256c8 c9256c8 = C9256c8.f39014a;
            C5379n2 m15400j = C9256c8.m15400j(this.f42425s);
            String str = c5411w.f22018b;
            BigDecimal m15694a = AbstractC9460y4.m15694a(c5411w);
            C5359i2 c5359i2 = this.f42426t;
            C9511e m15180k = AbstractC9053G4.m15180k(this.f42424r, m15400j, c5359i2, str, m15694a, null, null, 96);
            C9920k4 c9920k4 = new C9920k4(c5359i2, null);
            this.f42423q = 1;
            obj = AbstractC9502Z.m15759m(m15180k, c9920k4, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C9406s4 c9406s4 = (C9406s4) obj;
        if (c9406s4 != null) {
            BigDecimal m15694a2 = AbstractC9460y4.m15694a(c5411w);
            Iterator it = c9406s4.f39730b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                C5411w c5411w2 = (C5411w) obj2;
                if (m15694a2 != null) {
                    BigDecimal m15694a3 = AbstractC9460y4.m15694a(c5411w2);
                    m12384B0 = false;
                    if (m15694a3 != null && m15694a3.compareTo(m15694a2) == 0) {
                        m12384B0 = true;
                    }
                } else {
                    m12384B0 = AbstractC7056w.m12384B0(c5411w2.f22017a, c5411w.f22017a, true);
                }
                if (m12384B0) {
                    break;
                }
            }
            C5411w c5411w3 = (C5411w) obj2;
            if (c5411w3 != null) {
                return new C0911j(c9406s4.f39729a, c5411w3);
            }
        }
        return null;
    }
}
