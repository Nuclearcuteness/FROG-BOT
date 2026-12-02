package p300i5;

import java.util.List;
import java.util.Locale;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.G4 */
/* loaded from: classes3.dex */
public final class C7859G4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C10257p f32335A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f32336B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f32337C;

    /* renamed from: q */
    public int f32338q;

    /* renamed from: r */
    public /* synthetic */ Object f32339r;

    /* renamed from: s */
    public final /* synthetic */ C0911j f32340s;

    /* renamed from: t */
    public final /* synthetic */ EnumC7890J5 f32341t;

    /* renamed from: u */
    public final /* synthetic */ C3679c f32342u;

    /* renamed from: v */
    public final /* synthetic */ boolean f32343v;

    /* renamed from: w */
    public final /* synthetic */ boolean f32344w;

    /* renamed from: x */
    public final /* synthetic */ boolean f32345x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f32346y;

    /* renamed from: z */
    public final /* synthetic */ C5132e0 f32347z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7859G4(C0911j c0911j, EnumC7890J5 enumC7890J5, C3679c c3679c, boolean z8, boolean z9, boolean z10, InterfaceC5042c interfaceC5042c, C5132e0 c5132e0, C10257p c10257p, C10257p c10257p2, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32340s = c0911j;
        this.f32341t = enumC7890J5;
        this.f32342u = c3679c;
        this.f32343v = z8;
        this.f32344w = z9;
        this.f32345x = z10;
        this.f32346y = interfaceC5042c;
        this.f32347z = c5132e0;
        this.f32335A = c10257p;
        this.f32336B = c10257p2;
        this.f32337C = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7859G4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7859G4 c7859g4 = new C7859G4(this.f32340s, this.f32341t, this.f32342u, this.f32343v, this.f32344w, this.f32345x, this.f32346y, this.f32347z, this.f32335A, this.f32336B, this.f32337C, interfaceC2717d);
        c7859g4.f32339r = obj;
        return c7859g4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(64, r12) == r0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c5, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(32, r12) == r0) goto L51;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32338q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32339r;
            C3057n0 c3057n0 = C3057n0.f11008a;
            C0911j c0911j = this.f32340s;
            if (c0911j == null || (str = (String) c0911j.f3268m) == null) {
                str = "none";
            }
            List list = AbstractC8276x5.f35673a;
            long m8391f = this.f32347z.m8391f();
            String lowerCase = this.f32341t.name().toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            c3057n0.m5415e("PlayerSurface skip action=" + str + " positionMs=" + m8391f + " status=" + lowerCase);
            if (this.f32342u.m6847i() && this.f32343v) {
                boolean z8 = this.f32345x;
                boolean z9 = this.f32344w;
                if (z9 && !z8) {
                    this.f32339r = interfaceC7631D;
                    this.f32338q = 1;
                } else if (!z8) {
                    this.f32339r = interfaceC7631D;
                    this.f32338q = 2;
                } else if (!z9 && AbstractC8276x5.m13846r(this.f32337C)) {
                    this.f32338q = 3;
                    if (this.f32346y.mo350c(this) == enumC2975a) {
                    }
                }
                return enumC2975a;
            }
            return c0900b;
        }
        if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
            try {
                this.f32335A.m16366b();
                m7903z = c0900b;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("PlayerSurface skip action unfocusable", m1988a);
            }
            return c0900b;
        }
        if (i8 != 2) {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        try {
            this.f32336B.m16366b();
            return c0900b;
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
    }
}
