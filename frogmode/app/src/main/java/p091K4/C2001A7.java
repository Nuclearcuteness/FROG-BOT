package p091K4;

import kotlinx.serialization.KSerializer;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;

/* renamed from: K4.A7 */
/* loaded from: classes.dex */
public final class C2001A7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7225q;

    /* renamed from: r */
    public /* synthetic */ Object f7226r;

    /* renamed from: s */
    public final /* synthetic */ C2211P7 f7227s;

    /* renamed from: t */
    public final /* synthetic */ int f7228t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2001A7(int i8, C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7227s = c2211p7;
        this.f7228t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2001A7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2001A7 c2001a7 = new C2001A7(this.f7228t, this.f7227s, interfaceC2717d);
        c2001a7.f7226r = obj;
        return c2001a7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7225q;
        InterfaceC2717d interfaceC2717d = null;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C2211P7 c2211p7 = this.f7227s;
                int i9 = this.f7228t;
                KSerializer m16126e0 = AbstractC10108l.m16126e0(C2252S7.Companion.serializer());
                C2707z7 c2707z7 = new C2707z7(i9, c2211p7, interfaceC2717d, 0);
                this.f7225q = 1;
                m857f = c2211p7.f8039c.m857f("konohadetail:v3:" + i9, m16126e0, 21600000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2707z7, this);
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
            m7903z = (C2252S7) m857f;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            return null;
        }
        return m7903z;
    }
}
