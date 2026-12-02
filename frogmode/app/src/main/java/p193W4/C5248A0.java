package p193W4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;

/* renamed from: W4.A0 */
/* loaded from: classes3.dex */
public final class C5248A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5359i2 f21141q;

    /* renamed from: r */
    public int f21142r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f21143s;

    /* renamed from: t */
    public final /* synthetic */ String f21144t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f21145u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5248A0(InterfaceC5042c interfaceC5042c, String str, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21143s = (AbstractC3103i) interfaceC5042c;
        this.f21144t = str;
        this.f21145u = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5248A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5248A0(this.f21143s, this.f21144t, this.f21145u, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r6v6, types: [M6.i, V6.c] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21142r;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            AbstractC9300h2.m15450a("reader", this.f21144t, AbstractC9300h2.m15451b(e8));
            c5359i2 = null;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ?? r62 = this.f21143s;
            this.f21142r = 1;
            obj = r62.mo350c(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5359i2 c5359i22 = this.f21141q;
                AbstractC4759u.m7881Y(obj);
                return c5359i22;
            }
            AbstractC4759u.m7881Y(obj);
        }
        c5359i2 = (C5359i2) obj;
        if (c5359i2 == null) {
            return null;
        }
        this.f21141q = c5359i2;
        this.f21142r = 2;
        if (this.f21145u.mo3i(c5359i2, this) != enumC2975a) {
            return c5359i2;
        }
        return enumC2975a;
    }
}
