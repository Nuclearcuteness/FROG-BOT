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

/* renamed from: K4.I7 */
/* loaded from: classes3.dex */
public final class C2113I7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7661q;

    /* renamed from: r */
    public final /* synthetic */ C2211P7 f7662r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2113I7(C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7662r = c2211p7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2113I7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2113I7(this.f7662r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7661q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2211P7 c2211p7 = this.f7662r;
        C0358t c0358t = c2211p7.f8039c;
        KSerializer serializer = C2496k6.Companion.serializer();
        C2394d2 c2394d2 = new C2394d2(25);
        C2071F7 c2071f7 = new C2071F7(c2211p7, null, 1);
        this.f7661q = 1;
        m857f = c0358t.m857f("herobackdrops:v1", serializer, 43200000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c2394d2, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2071f7, this);
        return m857f == enumC2975a ? enumC2975a : m857f;
    }
}
