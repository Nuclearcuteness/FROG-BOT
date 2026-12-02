package p329l5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5295Q;
import p193W4.C5359i2;
import p193W4.C5411w;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;
import p320k5.AbstractC9300h2;
import p320k5.AbstractC9460y4;

/* renamed from: l5.v4 */
/* loaded from: classes3.dex */
public final class C10019v4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5411w f42958q;

    /* renamed from: r */
    public int f42959r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC8960r f42960s;

    /* renamed from: t */
    public final /* synthetic */ C5359i2 f42961t;

    /* renamed from: u */
    public final /* synthetic */ BigDecimal f42962u;

    /* renamed from: v */
    public final /* synthetic */ C5411w f42963v;

    /* renamed from: w */
    public final /* synthetic */ Context f42964w;

    /* renamed from: x */
    public final /* synthetic */ int f42965x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10019v4(InterfaceC8960r interfaceC8960r, C5359i2 c5359i2, BigDecimal bigDecimal, C5411w c5411w, Context context, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42960s = interfaceC8960r;
        this.f42961t = c5359i2;
        this.f42962u = bigDecimal;
        this.f42963v = c5411w;
        this.f42964w = context;
        this.f42965x = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10019v4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10019v4(this.f42960s, this.f42961t, this.f42962u, this.f42963v, this.f42964w, this.f42965x, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c7 A[Catch: Exception -> 0x001b, CancellationException -> 0x001e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x001e, Exception -> 0x001b, blocks: (B:7:0x0017, B:13:0x002b, B:14:0x00bc, B:16:0x00c0, B:20:0x00c7, B:24:0x0032, B:26:0x004c, B:28:0x0050, B:29:0x0052, B:30:0x005c, B:32:0x0062, B:34:0x006b, B:36:0x0071, B:43:0x0097, B:46:0x009e, B:52:0x007b, B:57:0x003b), top: B:2:0x000f }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m13218J;
        Object obj2;
        C5411w c5411w;
        Object m13218J2;
        boolean m12384B0;
        C5295Q c5295q;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42959r;
        C0900B c0900b = C0900B.f3255a;
        C5359i2 c5359i2 = this.f42961t;
        boolean z8 = false;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            AbstractC9300h2.m15450a("reader", c5359i2.f21757c, AbstractC9300h2.m15451b(e8));
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10001t4 c10001t4 = new C10001t4(c5359i2, null);
            this.f42959r = 1;
            m13218J = AbstractC7635F.m13218J(5000L, c10001t4, this);
            if (m13218J == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                c5411w = this.f42958q;
                AbstractC4759u.m7881Y(obj);
                m13218J2 = obj;
                c5295q = (C5295Q) m13218J2;
                if (c5295q != null && c5295q.f21428a) {
                    z8 = true;
                }
                if (z8) {
                    InterfaceC8960r interfaceC8960r = this.f42960s;
                    C0911j c0911j = new C0911j(c5359i2, c5411w);
                    this.f42958q = null;
                    this.f42959r = 3;
                    if (((C8959q) interfaceC8960r).f37523p.mo14928a(this, c0911j) == enumC2975a) {
                        return enumC2975a;
                    }
                }
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            m13218J = obj;
        }
        Iterable iterable = (List) m13218J;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        BigDecimal bigDecimal = this.f42962u;
        C5411w c5411w2 = this.f42963v;
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            C5411w c5411w3 = (C5411w) obj2;
            if (bigDecimal != null) {
                BigDecimal m15694a = AbstractC9460y4.m15694a(c5411w3);
                m12384B0 = m15694a != null && m15694a.compareTo(bigDecimal) == 0;
            } else {
                m12384B0 = AbstractC7056w.m12384B0(AbstractC7049p.m12333E1(c5411w3.f22017a).toString(), AbstractC7049p.m12333E1(c5411w2.f22017a).toString(), true);
            }
            if (m12384B0) {
                break;
            }
        }
        C5411w c5411w4 = (C5411w) obj2;
        if (c5411w4 == null) {
            return c0900b;
        }
        C10010u4 c10010u4 = new C10010u4(this.f42964w, this.f42961t, c5411w4, this.f42965x, null);
        c5411w = c5411w4;
        this.f42958q = c5411w;
        this.f42959r = 2;
        m13218J2 = AbstractC7635F.m13218J(4000L, c10010u4, this);
        if (m13218J2 == enumC2975a) {
            return enumC2975a;
        }
        c5295q = (C5295Q) m13218J2;
        if (c5295q != null) {
            z8 = true;
        }
        if (z8) {
        }
        return c0900b;
    }
}
