package p300i5;

import android.content.Context;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p091K4.C2240R9;
import p091K4.C2254S9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p125O4.C3363c;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p446z4.C12460x;

/* renamed from: i5.z2 */
/* loaded from: classes3.dex */
public final class C8293z2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35818q;

    /* renamed from: r */
    public /* synthetic */ Object f35819r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f35820s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35821t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f35822u;

    /* renamed from: v */
    public final /* synthetic */ Context f35823v;

    /* renamed from: w */
    public final /* synthetic */ C2254S9 f35824w;

    /* renamed from: x */
    public final /* synthetic */ C2240R9 f35825x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8293z2(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, C2254S9 c2254s9, C2240R9 c2240r9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35820s = interfaceC5042c;
        this.f35821t = interfaceC5122Z;
        this.f35822u = interfaceC5122Z2;
        this.f35823v = context;
        this.f35824w = c2254s9;
        this.f35825x = c2240r9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8293z2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8293z2 c8293z2 = new C8293z2(this.f35820s, this.f35821t, this.f35822u, this.f35823v, this.f35824w, this.f35825x, interfaceC2717d);
        c8293z2.f35819r = obj;
        return c8293z2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35818q;
        InterfaceC5122Z interfaceC5122Z = this.f35822u;
        InterfaceC5122Z interfaceC5122Z2 = this.f35821t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC5122Z2.setValue("Downloading subtitle…");
                interfaceC5122Z.setValue(null);
                Context context = this.f35823v;
                C2254S9 c2254s9 = this.f35824w;
                C2240R9 c2240r9 = this.f35825x;
                C12460x c12460x = C12460x.f52493a;
                C7854G c7854g = new C7854G(context, c2254s9, c2240r9, 1);
                this.f35818q = 1;
                obj = c12460x.m19698e(c7854g, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (C3363c) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            this.f35820s.mo350c(m7903z);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            interfaceC5122Z.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11408a0, new Object[0], C1119A.f3913m).m5556e(null));
        }
        interfaceC5122Z2.setValue(null);
        return C0900B.f3255a;
    }
}
