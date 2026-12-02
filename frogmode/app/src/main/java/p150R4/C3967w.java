package p150R4;

import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p446z4.EnumC12436d;

/* renamed from: R4.w */
/* loaded from: classes3.dex */
public final class C3967w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14588q;

    /* renamed from: r */
    public final /* synthetic */ int f14589r;

    /* renamed from: s */
    public final /* synthetic */ String f14590s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5040a f14591t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f14592u;

    /* renamed from: v */
    public final /* synthetic */ EnumC12436d f14593v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f14594w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f14595x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3967w(int i8, String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, EnumC12436d enumC12436d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14589r = i8;
        this.f14590s = str;
        this.f14591t = interfaceC5040a;
        this.f14592u = interfaceC5040a2;
        this.f14593v = enumC12436d;
        this.f14594w = interfaceC5122Z;
        this.f14595x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3967w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3967w(this.f14589r, this.f14590s, this.f14591t, this.f14592u, this.f14593v, this.f14594w, this.f14595x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7014b0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14588q;
        String str = this.f14590s;
        int i9 = this.f14589r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f14588q = 1;
            m7014b0 = AbstractC3780G1.m7014b0(i9, this, str);
            if (m7014b0 == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m7014b0 = ((C0914m) obj).f3271m;
        }
        if (!(m7014b0 instanceof C0913l)) {
            ((Boolean) m7014b0).getClass();
            this.f14591t.mo15a();
            this.f14592u.mo15a();
        }
        Throwable m1988a = C0914m.m1988a(m7014b0);
        if (m1988a != null) {
            EnumC3170a enumC3170a = EnumC3170a.f11359A0;
            EnumC12436d enumC12436d = this.f14593v;
            this.f14594w.setValue(AbstractC3656a.m6793R(m1988a, enumC3170a, new Object[]{enumC12436d.f52431m}, AbstractC1125G.m2226e0(new C0911j("from", str), new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i9)))).m5556e(null));
            this.f14595x.setValue(Boolean.FALSE);
        }
        return C0900B.f3255a;
    }
}
