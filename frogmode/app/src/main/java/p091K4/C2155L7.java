package p091K4;

import kotlinx.serialization.KSerializer;
import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.L7 */
/* loaded from: classes3.dex */
public final class C2155L7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7825q;

    /* renamed from: r */
    public /* synthetic */ Object f7826r;

    /* renamed from: s */
    public final /* synthetic */ int f7827s;

    /* renamed from: t */
    public final /* synthetic */ C2211P7 f7828t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2155L7(int i8, C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7827s = i8;
        this.f7828t = c2211p7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2155L7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2155L7 c2155l7 = new C2155L7(this.f7827s, this.f7828t, interfaceC2717d);
        c2155l7.f7826r = obj;
        return c2155l7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7825q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f7826r;
            StringBuilder sb = new StringBuilder("konohamal:v1:");
            int i9 = this.f7827s;
            sb.append(i9);
            String sb2 = sb.toString();
            C2211P7 c2211p7 = this.f7828t;
            C0358t c0358t = c2211p7.f8039c;
            KSerializer serializer = C2082G4.Companion.serializer();
            C2619t3 c2619t3 = new C2619t3(i9, interfaceC7631D, c2211p7, (InterfaceC2717d) null);
            this.f7825q = 1;
            m857f = c0358t.m857f(sb2, serializer, 2592000000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2619t3, this);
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
        return ((C2082G4) m857f).f7570a;
    }
}
