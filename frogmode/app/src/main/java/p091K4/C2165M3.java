package p091K4;

import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.M3 */
/* loaded from: classes3.dex */
public final class C2165M3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2382c4 f7880q;

    /* renamed from: r */
    public int f7881r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f7882s;

    /* renamed from: t */
    public final /* synthetic */ int f7883t;

    /* renamed from: u */
    public final /* synthetic */ int f7884u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2165M3(C2382c4 c2382c4, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7882s = c2382c4;
        this.f7883t = i8;
        this.f7884u = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2165M3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2165M3(this.f7882s, this.f7883t, this.f7884u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C2382c4 c2382c4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7881r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C2382c4 c2382c42 = this.f7882s;
                String str = "https://2dhive.com/episode?anime=" + this.f7883t + "&ep_num=" + this.f7884u;
                this.f7880q = c2382c42;
                this.f7881r = 1;
                Set set = C2382c4.f8607J;
                Object m4553F = c2382c42.m4553F(this, str, C1119A.f3913m);
                if (m4553F == enumC2975a) {
                    return enumC2975a;
                }
                c2382c4 = c2382c42;
                obj = m4553F;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2382c4 = this.f7880q;
                AbstractC4759u.m7881Y(obj);
            }
            Set set2 = C2382c4.f8607J;
            m7903z = c2382c4.m4550B((String) obj);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            return null;
        }
        return m7903z;
    }
}
