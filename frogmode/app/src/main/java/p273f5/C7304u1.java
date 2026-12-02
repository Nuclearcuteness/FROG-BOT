package p273f5;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p446z4.C12413I;
import p446z4.C12414J;
import p446z4.C12415K;
import p446z4.C12416L;

/* renamed from: f5.u1 */
/* loaded from: classes3.dex */
public final class C7304u1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29996q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f29997r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f29998s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f29999t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7304u1(InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29997r = interfaceC5040a;
        this.f29998s = interfaceC5122Z;
        this.f29999t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7304u1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7304u1(this.f29997r, this.f29998s, this.f29999t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        if (r3.m19661c(r10, r9) == r2) goto L24;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29996q;
        C1119A c1119a = C1119A.f3913m;
        InterfaceC5122Z interfaceC5122Z = this.f29998s;
        InterfaceC5122Z interfaceC5122Z2 = this.f29999t;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (C12415K e8) {
            interfaceC5122Z2.setValue(AbstractC3656a.m6793R(e8, EnumC3170a.f11441y0, new Object[0], c1119a));
        } catch (Exception e9) {
            interfaceC5122Z2.setValue(AbstractC3656a.m6793R(e9, EnumC3170a.f11361B0, new Object[]{"Simkl"}, c1119a));
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5122Z.setValue(null);
            interfaceC5122Z2.setValue(null);
            C12414J c12414j = C12414J.f52388a;
            this.f29996q = 1;
            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12413I(2, null), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                this.f29997r.mo15a();
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C12416L c12416l = (C12416L) obj;
        interfaceC5122Z.setValue(c12416l);
        C12414J c12414j2 = C12414J.f52388a;
        this.f29996q = 2;
    }
}
