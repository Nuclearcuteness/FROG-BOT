package p091K4;

import java.util.List;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p414v7.C11588d;
import p414v7.C11589d0;

/* renamed from: K4.l1 */
/* loaded from: classes3.dex */
public final class C2505l1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9050q;

    /* renamed from: r */
    public /* synthetic */ Object f9051r;

    /* renamed from: s */
    public final /* synthetic */ C2519m1 f9052s;

    /* renamed from: t */
    public final /* synthetic */ int f9053t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2505l1(C2519m1 c2519m1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9052s = c2519m1;
        this.f9053t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2505l1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2505l1 c2505l1 = new C2505l1(this.f9052s, this.f9053t, interfaceC2717d);
        c2505l1.f9051r = obj;
        return c2505l1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9050q;
        int i9 = this.f9053t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C2519m1 c2519m1 = this.f9052s;
                C11588d m16108K = AbstractC10108l.m16108K(C11589d0.f49223a);
                C2491k1 c2491k1 = new C2491k1(c2519m1, i9, (InterfaceC2717d) null);
                this.f9050q = 1;
                m857f = c2519m1.f9093c.m857f("anizipfanart:v1:" + i9, m16108K, 604800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2491k1, this);
                if (m857f == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m857f = obj;
            }
            m7903z = (List) m857f;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("AniZip fanart failed id=", i9, C3057n0.f11008a, m1988a);
        }
        return m7903z instanceof C0913l ? C1157z.f3959m : m7903z;
    }
}
