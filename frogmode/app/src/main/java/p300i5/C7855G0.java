package p300i5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: i5.G0 */
/* loaded from: classes3.dex */
public final class C7855G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f32301A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f32302B;

    /* renamed from: C */
    public final /* synthetic */ C5132e0 f32303C;

    /* renamed from: q */
    public final /* synthetic */ long f32304q;

    /* renamed from: r */
    public final /* synthetic */ Long f32305r;

    /* renamed from: s */
    public final /* synthetic */ long f32306s;

    /* renamed from: t */
    public final /* synthetic */ Long f32307t;

    /* renamed from: u */
    public final /* synthetic */ Long f32308u;

    /* renamed from: v */
    public final /* synthetic */ Long f32309v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32310w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f32311x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f32312y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f32313z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7855G0(long j8, Long l8, long j9, Long l9, Long l10, Long l11, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5132e0 c5132e02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32304q = j8;
        this.f32305r = l8;
        this.f32306s = j9;
        this.f32307t = l9;
        this.f32308u = l10;
        this.f32309v = l11;
        this.f32310w = interfaceC5122Z;
        this.f32311x = c5132e0;
        this.f32312y = interfaceC5122Z2;
        this.f32313z = interfaceC5122Z3;
        this.f32301A = interfaceC5122Z4;
        this.f32302B = interfaceC5122Z5;
        this.f32303C = c5132e02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7855G0 c7855g0 = (C7855G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7855g0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7855G0(this.f32304q, this.f32305r, this.f32306s, this.f32307t, this.f32308u, this.f32309v, this.f32310w, this.f32311x, this.f32312y, this.f32313z, this.f32301A, this.f32302B, this.f32303C, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Long l8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        InterfaceC5122Z interfaceC5122Z = this.f32310w;
        C8060c c8060c = (C8060c) interfaceC5122Z.getValue();
        C5132e0 c5132e0 = this.f32311x;
        if (c8060c != null && !AbstractC7979T1.m13645y(c5132e0.m8391f(), new Long(c8060c.f33960b), new Long(c8060c.f33961c))) {
            C3057n0.f11008a.m5415e("EmbedWebView auto-skip " + c8060c.f33959a + " called off positionMs=" + c5132e0.m8391f());
            interfaceC5122Z.setValue(null);
        }
        boolean booleanValue = ((Boolean) this.f32312y.getValue()).booleanValue();
        C0900B c0900b = C0900B.f3255a;
        if (!booleanValue) {
            interfaceC5122Z.setValue(null);
            return c0900b;
        }
        if (c5132e0.m8391f() > 0) {
            InterfaceC5122Z interfaceC5122Z2 = this.f32313z;
            if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                long m8391f = c5132e0.m8391f();
                Long l9 = new Long(this.f32304q);
                Long l10 = this.f32305r;
                if (AbstractC7979T1.m13645y(m8391f, l9, l10)) {
                    interfaceC5122Z2.setValue(Boolean.TRUE);
                    if (l10 != null) {
                        interfaceC5122Z.setValue(new C8060c(this.f32304q, l10.longValue(), "Recap"));
                        return c0900b;
                    }
                }
            }
            InterfaceC5122Z interfaceC5122Z3 = this.f32301A;
            if (!((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                long m8391f2 = c5132e0.m8391f();
                Long l11 = new Long(this.f32306s);
                Long l12 = this.f32307t;
                if (AbstractC7979T1.m13645y(m8391f2, l11, l12)) {
                    interfaceC5122Z3.setValue(Boolean.TRUE);
                    if (l12 != null) {
                        interfaceC5122Z.setValue(new C8060c(this.f32306s, l12.longValue(), "Intro"));
                        return c0900b;
                    }
                }
            }
            InterfaceC5122Z interfaceC5122Z4 = this.f32302B;
            if (!((Boolean) interfaceC5122Z4.getValue()).booleanValue() && (l8 = this.f32308u) != null) {
                C5132e0 c5132e02 = this.f32303C;
                long m8391f3 = c5132e02.m8391f();
                Long l13 = this.f32309v;
                if (AbstractC6689e.m11951T(m8391f3, l13, l8) && AbstractC7979T1.m13645y(c5132e0.m8391f(), l13, l8)) {
                    interfaceC5122Z4.setValue(Boolean.TRUE);
                    if (l13 != null) {
                        interfaceC5122Z.setValue(new C8060c(l13.longValue(), AbstractC6689e.m11950S(l8.longValue(), c5132e02.m8391f()), "Outro"));
                    }
                }
            }
        }
        return c0900b;
    }
}
