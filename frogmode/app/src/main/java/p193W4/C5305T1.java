package p193W4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: W4.T1 */
/* loaded from: classes3.dex */
public final class C5305T1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21465q;

    /* renamed from: r */
    public final /* synthetic */ C5399s2 f21466r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5305T1(C5399s2 c5399s2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21466r = c5399s2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5305T1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5305T1(this.f21466r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5411w c5411w;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21465q;
        C5399s2 c5399s2 = this.f21466r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C5302S1 c5302s1 = new C5302S1(c5399s2, null);
                this.f21465q = 1;
                obj = AbstractC7635F.m13218J(7000L, c5302s1, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c5411w = (C5411w) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            c5411w = null;
        }
        if (c5411w == null) {
            return null;
        }
        if (AbstractC5444k.m9023c(c5411w.f22018b, c5399s2.f21975c.f22018b)) {
            c5411w = null;
        }
        if (c5411w != null) {
            return new C0911j(c5399s2, c5411w);
        }
        return null;
    }
}
