package p091K4;

import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p414v7.C11588d;

/* renamed from: K4.N7 */
/* loaded from: classes3.dex */
public final class C2183N7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7954q;

    /* renamed from: r */
    public final /* synthetic */ C2211P7 f7955r;

    /* renamed from: s */
    public final /* synthetic */ String f7956s;

    /* renamed from: t */
    public final /* synthetic */ boolean f7957t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2183N7(C2211P7 c2211p7, String str, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7955r = c2211p7;
        this.f7956s = str;
        this.f7957t = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2183N7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2183N7(this.f7955r, this.f7956s, this.f7957t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7954q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C2211P7 c2211p7 = this.f7955r;
        C0358t c0358t = c2211p7.f8039c;
        String str = this.f7956s;
        String concat = "konohasched:v1:".concat(str);
        C11588d m16108K = AbstractC10108l.m16108K(C2623t7.Companion.serializer());
        C2169M7 c2169m7 = new C2169M7(str, c2211p7, null, 0);
        this.f7954q = 1;
        m857f = c0358t.m857f(concat, m16108K, 21600000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : this.f7957t, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2169m7, this);
        return m857f == enumC2975a ? enumC2975a : m857f;
    }
}
