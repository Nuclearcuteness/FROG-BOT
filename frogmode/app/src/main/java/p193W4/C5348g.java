package p193W4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;

/* renamed from: W4.g */
/* loaded from: classes3.dex */
public final class C5348g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5359i2 f21707q;

    /* renamed from: r */
    public int f21708r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f21709s;

    /* renamed from: t */
    public final /* synthetic */ String f21710t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f21711u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5348g(InterfaceC5040a interfaceC5040a, String str, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21709s = interfaceC5040a;
        this.f21710t = str;
        this.f21711u = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5348g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5348g(this.f21709s, this.f21710t, this.f21711u, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        C5359i2 c5359i22;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21708r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            try {
                c5359i2 = (C5359i2) this.f21709s.mo15a();
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e8) {
                AbstractC9300h2.m15450a("reader", this.f21710t, AbstractC9300h2.m15451b(e8));
                c5359i2 = null;
            }
            if (c5359i2 == null) {
                return null;
            }
            this.f21707q = c5359i2;
            this.f21708r = 1;
            if (this.f21711u.mo3i(c5359i2, this) == enumC2975a) {
                return enumC2975a;
            }
            c5359i22 = c5359i2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5359i22 = this.f21707q;
            AbstractC4759u.m7881Y(obj);
        }
        return c5359i22;
    }
}
