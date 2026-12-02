package p300i5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.H4 */
/* loaded from: classes3.dex */
public final class C7869H4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f32409A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f32410B;

    /* renamed from: q */
    public int f32411q;

    /* renamed from: r */
    public /* synthetic */ Object f32412r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f32413s;

    /* renamed from: t */
    public final /* synthetic */ boolean f32414t;

    /* renamed from: u */
    public final /* synthetic */ boolean f32415u;

    /* renamed from: v */
    public final /* synthetic */ boolean f32416v;

    /* renamed from: w */
    public final /* synthetic */ boolean f32417w;

    /* renamed from: x */
    public final /* synthetic */ boolean f32418x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f32419y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f32420z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7869H4(C3679c c3679c, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32413s = c3679c;
        this.f32414t = z8;
        this.f32415u = z9;
        this.f32416v = z10;
        this.f32417w = z11;
        this.f32418x = z12;
        this.f32419y = interfaceC5042c;
        this.f32420z = interfaceC5122Z;
        this.f32409A = c5136g0;
        this.f32410B = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7869H4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7869H4 c7869h4 = new C7869H4(this.f32413s, this.f32414t, this.f32415u, this.f32416v, this.f32417w, this.f32418x, this.f32419y, this.f32420z, this.f32409A, this.f32410B, interfaceC2717d);
        c7869h4.f32412r = obj;
        return c7869h4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(64, r13) == r0) goto L42;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32411q;
        C3679c c3679c = this.f32413s;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f32420z;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32412r;
            if (c3679c.m6847i() && this.f32414t) {
                if (this.f32415u) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    return c0900b;
                }
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    this.f32412r = interfaceC7631D;
                    this.f32411q = 1;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.FALSE);
        boolean m6847i = c3679c.m6847i();
        List list = AbstractC8276x5.f35673a;
        boolean booleanValue = ((Boolean) this.f32409A.getValue()).booleanValue();
        int ordinal = AbstractC8197p6.m13786i(m6847i, this.f32414t, this.f32416v, this.f32417w, this.f32418x, booleanValue).ordinal();
        if (ordinal == 0) {
            C3057n0.f11008a.m5415e("PlayerSurface TV controls refocused after overlay dismissed");
            this.f32412r = null;
            this.f32411q = 2;
            if (this.f32419y.mo350c(this) == enumC2975a) {
                return enumC2975a;
            }
        } else if (ordinal == 1) {
            try {
                this.f32410B.m16366b();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        } else if (ordinal != 2 && ordinal != 3) {
            throw new C0907f();
        }
        return c0900b;
    }
}
