package p150R4;

import java.util.concurrent.CancellationException;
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
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12189b;
import p437y4.C12221l1;
import p446z4.EnumC12436d;

/* renamed from: R4.I */
/* loaded from: classes3.dex */
public final class C3786I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13704q;

    /* renamed from: r */
    public /* synthetic */ Object f13705r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f13706s;

    /* renamed from: t */
    public final /* synthetic */ int f13707t;

    /* renamed from: u */
    public final /* synthetic */ EnumC12436d f13708u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f13709v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f13710w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f13711x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3786I(InterfaceC5122Z interfaceC5122Z, int i8, EnumC12436d enumC12436d, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13706s = interfaceC5122Z;
        this.f13707t = i8;
        this.f13708u = enumC12436d;
        this.f13709v = interfaceC5122Z2;
        this.f13710w = c5130d0;
        this.f13711x = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3786I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3786I c3786i = new C3786I(this.f13706s, this.f13707t, this.f13708u, this.f13709v, this.f13710w, this.f13711x, interfaceC2717d);
        c3786i.f13705r = obj;
        return c3786i;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13704q;
        int i9 = this.f13707t;
        InterfaceC5122Z interfaceC5122Z = this.f13706s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z.setValue(Boolean.TRUE);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f13704q = 1;
                obj = c12221l1.m19429g(i9, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (C12189b) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        boolean z8 = m7903z instanceof C0913l;
        EnumC12436d enumC12436d = this.f13708u;
        InterfaceC5122Z interfaceC5122Z2 = this.f13711x;
        String str = enumC12436d.f52431m;
        if (!z8) {
            C12189b c12189b = (C12189b) m7903z;
            this.f13709v.setValue(c12189b);
            this.f13710w.m8390g(c12189b != null ? c12189b.f51443a : 0);
            if (c12189b == null) {
                interfaceC5122Z2.setValue("This title isn't on your " + str + " list any more.");
            }
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            interfaceC5122Z2.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11365D0, new Object[]{str}, AbstractC1125G.m2226e0(new C0911j("service", enumC12436d.name()), new C0911j("anilistId", new Integer(i9)), new C0911j("stage", "read"))).m5556e(null));
        }
        interfaceC5122Z.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
