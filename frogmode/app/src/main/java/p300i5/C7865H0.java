package p300i5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Locale;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p167T4.C4564h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p273f5.C7197E0;
import p293h7.InterfaceC7631D;

/* renamed from: i5.H0 */
/* loaded from: classes3.dex */
public final class C7865H0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8060c f32373q;

    /* renamed from: r */
    public int f32374r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5044e f32375s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f32376t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f32377u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f32378v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7865H0(InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32375s = interfaceC5044e;
        this.f32376t = interfaceC5122Z;
        this.f32377u = c5136g0;
        this.f32378v = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7865H0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7865H0(this.f32375s, this.f32376t, this.f32377u, this.f32378v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C8060c c8060c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32374r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f32376t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            C8060c c8060c2 = (C8060c) interfaceC5122Z.getValue();
            if (c8060c2 == null) {
                return c0900b;
            }
            C7197E0 c7197e0 = new C7197E0(this.f32377u, 23);
            C4564h c4564h = new C4564h(this.f32378v, 3);
            this.f32373q = c8060c2;
            this.f32374r = 1;
            if (AbstractC6569A.m11645X(c7197e0, c4564h, 3, this) == enumC2975a) {
                return enumC2975a;
            }
            c8060c = c8060c2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8060c = this.f32373q;
            AbstractC4759u.m7881Y(obj);
        }
        Set set2 = AbstractC7979T1.f33363a;
        interfaceC5122Z.setValue(null);
        Long l8 = new Long(c8060c.f33961c);
        String lowerCase = c8060c.f33959a.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        this.f32375s.mo3i(l8, "auto-".concat(lowerCase));
        return c0900b;
    }
}
