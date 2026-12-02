package p437y4;

import p013B4.C0340b;
import p013B4.C0358t;
import p041E6.C0900B;
import p091K4.C2169M7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p414v7.C11561E;
import p414v7.C11588d;

/* renamed from: y4.o0 */
/* loaded from: classes3.dex */
public final class C12229o0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51658q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51659r;

    /* renamed from: s */
    public final /* synthetic */ Integer f51660s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12229o0(C12221l1 c12221l1, Integer num, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51659r = c12221l1;
        this.f51660s = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12229o0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12229o0(this.f51659r, this.f51660s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m857f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51658q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12221l1 c12221l1 = this.f51659r;
        C0358t c0358t = c12221l1.f51596i;
        StringBuilder sb = new StringBuilder("filler:");
        Integer num = this.f51660s;
        sb.append(num);
        String sb2 = sb.toString();
        C11588d c11588d = new C11588d(C11561E.f49173a, 1);
        C2169M7 c2169m7 = new C2169M7(c12221l1, num, null, 2);
        this.f51658q = 1;
        m857f = c0358t.m857f(sb2, c11588d, 604800000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : null, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, c2169m7, this);
        return m857f == enumC2975a ? enumC2975a : m857f;
    }
}
