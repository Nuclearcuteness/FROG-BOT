package p446z4;

import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;

/* renamed from: z4.D */
/* loaded from: classes3.dex */
public final class C12408D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f52374q;

    /* renamed from: r */
    public /* synthetic */ Object f52375r;

    /* renamed from: s */
    public final /* synthetic */ String f52376s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12408D(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52376s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12408D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12408D c12408d = new C12408D(this.f52376s, interfaceC2717d);
        c12408d.f52375r = obj;
        return c12408d;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC9495S interfaceC9495S;
        Throwable th;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52374q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9528m0 c9528m0 = C12414J.f52399l;
            String str = this.f52376s;
            try {
                this.f52375r = c9528m0;
                this.f52374q = 1;
                Object m19652a = C12414J.m19652a(str, this);
                if (m19652a == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC9495S = c9528m0;
                obj = m19652a;
            } catch (Throwable th2) {
                interfaceC9495S = c9528m0;
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                }
                C9528m0 c9528m02 = (C9528m0) interfaceC9495S;
                c9528m02.getClass();
                c9528m02.m15773k(null, r0);
                return C0900B.f3255a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC9495S = (InterfaceC9495S) this.f52375r;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                Throwable m1988a2 = C0914m.m1988a(m7903z);
                if (m1988a2 == null) {
                }
                C9528m0 c9528m022 = (C9528m0) interfaceC9495S;
                c9528m022.getClass();
                c9528m022.m15773k(null, r0);
                return C0900B.f3255a;
            }
        }
        m7903z = (String) obj;
        Throwable m1988a22 = C0914m.m1988a(m7903z);
        Object c12426w = m1988a22 == null ? new C12426W((String) m7903z) : new C12427X(AbstractC3656a.m6793R(m1988a22, EnumC3170a.f11361B0, new Object[]{"Simkl"}, C1119A.f3913m));
        C9528m0 c9528m0222 = (C9528m0) interfaceC9495S;
        c9528m0222.getClass();
        c9528m0222.m15773k(null, c12426w);
        return C0900B.f3255a;
    }
}
