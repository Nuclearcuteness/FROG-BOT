package p300i5;

import java.util.List;
import java.util.Locale;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.u4 */
/* loaded from: classes3.dex */
public final class C8245u4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35406q;

    /* renamed from: r */
    public final /* synthetic */ boolean f35407r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f35408s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f35409t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5113U0 f35410u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f35411v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f35412w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8245u4(boolean z8, InterfaceC5040a interfaceC5040a, C5130d0 c5130d0, InterfaceC5113U0 interfaceC5113U0, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35407r = z8;
        this.f35408s = interfaceC5040a;
        this.f35409t = c5130d0;
        this.f35410u = interfaceC5113U0;
        this.f35411v = c5136g0;
        this.f35412w = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8245u4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f35411v;
        return new C8245u4(this.f35407r, this.f35408s, this.f35409t, this.f35410u, c5136g0, this.f35412w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        r10.f35406q = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(1000, r10) != r0) goto L25;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007b -> B:6:0x007e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35406q;
        C5136g0 c5136g0 = this.f35411v;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f35409t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f35407r) {
                List list = AbstractC8276x5.f35673a;
                c5130d0.m8390g(8);
                return c0900b;
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            List list2 = AbstractC8276x5.f35673a;
            String lowerCase = ((EnumC8233t2) this.f35410u.getValue()).name().toLowerCase(Locale.ROOT);
            c3057n0.m5415e(AbstractC0165m.m378A(lowerCase, "toLowerCase(...)", "PlayerSurface next-episode card trigger=", lowerCase, " from=8s"));
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            List list3 = AbstractC8276x5.f35673a;
            if (((Boolean) c5136g0.getValue()).booleanValue()) {
                c5130d0.m8390g(c5130d0.m8389f() - 1);
            }
        }
        while (true) {
            List list4 = AbstractC8276x5.f35673a;
            if (c5130d0.m8389f() > 0) {
                if (((Boolean) c5136g0.getValue()).booleanValue()) {
                    break;
                }
                this.f35406q = 1;
                if (AbstractC7635F.m13231l(200L, this) == enumC2975a) {
                    break;
                }
            } else {
                this.f35412w.setValue(Boolean.TRUE);
                this.f35408s.mo15a();
                return c0900b;
            }
        }
    }
}
