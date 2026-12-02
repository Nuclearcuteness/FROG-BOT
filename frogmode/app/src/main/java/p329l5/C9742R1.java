package p329l5;

import android.graphics.Typeface;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5115V0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.EnumC9062H4;
import p359p0.C10532h;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.R1 */
/* loaded from: classes3.dex */
public final class C9742R1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f41181A;

    /* renamed from: q */
    public InterfaceC5122Z f41182q;

    /* renamed from: r */
    public int f41183r;

    /* renamed from: s */
    public final /* synthetic */ C0911j f41184s;

    /* renamed from: t */
    public final /* synthetic */ int f41185t;

    /* renamed from: u */
    public final /* synthetic */ C9132P2 f41186u;

    /* renamed from: v */
    public final /* synthetic */ EnumC9062H4 f41187v;

    /* renamed from: w */
    public final /* synthetic */ C9180U6 f41188w;

    /* renamed from: x */
    public final /* synthetic */ boolean f41189x;

    /* renamed from: y */
    public final /* synthetic */ long f41190y;

    /* renamed from: z */
    public final /* synthetic */ C11363c f41191z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9742R1(C0911j c0911j, int i8, C9132P2 c9132p2, EnumC9062H4 enumC9062H4, C9180U6 c9180u6, boolean z8, long j8, C11363c c11363c, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41184s = c0911j;
        this.f41185t = i8;
        this.f41186u = c9132p2;
        this.f41187v = enumC9062H4;
        this.f41188w = c9180u6;
        this.f41189x = z8;
        this.f41190y = j8;
        this.f41191z = c11363c;
        this.f41181A = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9742R1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9742R1(this.f41184s, this.f41185t, this.f41186u, this.f41187v, this.f41188w, this.f41189x, this.f41190y, this.f41191z, this.f41181A, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e0, code lost:
    
        if (r0 == r6) goto L33;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        Object m13216H;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41183r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0911j c0911j = this.f41184s;
            if (((Number) c0911j.f3268m).intValue() > 0) {
                C5115V0 c5115v0 = AbstractC9778V1.f41423a;
                interfaceC5122Z = this.f41181A;
                if (((C10532h) interfaceC5122Z.getValue()) == null) {
                    C9132P2 c9132p2 = this.f41186u;
                    int i9 = this.f41185t;
                    int m15186q = i9 == 0 ? c9132p2.f38360k : AbstractC9053G4.m15186q(c9132p2.f38360k, i9);
                    int i10 = c9132p2.f38351b;
                    EnumC9062H4 enumC9062H4 = this.f41187v;
                    float f8 = enumC9062H4.f37948o;
                    C9180U6 c9180u6 = this.f41188w;
                    long j8 = c9180u6.f38621b;
                    String str = "M" + enumC9062H4.f37946m;
                    Integer num = new Integer(c9132p2.f38355f);
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    C9997t0 c9997t0 = new C9997t0(m15186q, i10, f8, enumC9062H4.f37950q, j8, c9180u6.f38622c, this.f41189x, AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str, c9132p2.f38354e, num != null ? num.toString() : null}), " // ", null, null, 0, null, null, 62));
                    Typeface typeface = AbstractC9988s0.f42757a;
                    int intValue = ((Number) c0911j.f3268m).intValue();
                    int intValue2 = ((Number) c0911j.f3269n).intValue();
                    this.f41182q = interfaceC5122Z;
                    this.f41183r = 1;
                    m13216H = AbstractC7635F.m13216H(AbstractC9988s0.f42759c, new C9979r0(this.f41190y, c9997t0, intValue, intValue2, null), this);
                }
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        InterfaceC5122Z interfaceC5122Z2 = this.f41182q;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z = interfaceC5122Z2;
        m13216H = obj;
        C5115V0 c5115v02 = AbstractC9778V1.f41423a;
        interfaceC5122Z.setValue((C10532h) m13216H);
        Float f9 = new Float(1.0f);
        C11326B0 m18587r = AbstractC11365d.m18587r(220, 0, null, 6);
        this.f41182q = null;
        this.f41183r = 2;
        return C11363c.m18566c(this.f41191z, f9, m18587r, null, this, 12) == enumC2975a ? enumC2975a : c0900b;
    }
}
