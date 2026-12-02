package p300i5;

import android.os.SystemClock;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.g5 */
/* loaded from: classes3.dex */
public final class C8106g5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11122w f34341q;

    /* renamed from: r */
    public long f34342r;

    /* renamed from: s */
    public int f34343s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34344t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f34345u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f34346v;

    /* renamed from: w */
    public final /* synthetic */ C5132e0 f34347w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f34348x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8106g5(C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g03, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34344t = c5136g0;
        this.f34345u = c5136g02;
        this.f34346v = c5132e0;
        this.f34347w = c5132e02;
        this.f34348x = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8106g5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8106g5(this.f34344t, this.f34345u, this.f34346v, this.f34347w, this.f34348x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Long l8;
        C11122w c11122w;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34343s;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f34345u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            C11122w c11122w2 = (C11122w) this.f34344t.getValue();
            if (c11122w2 != null && (l8 = (Long) c5136g0.getValue()) != null) {
                long longValue = l8.longValue();
                this.f34341q = c11122w2;
                this.f34342r = longValue;
                this.f34343s = 1;
                if (AbstractC7635F.m13231l(180L, this) == enumC2975a) {
                    return enumC2975a;
                }
                c11122w = c11122w2;
                j8 = longValue;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f34342r;
        c11122w = this.f34341q;
        AbstractC4759u.m7881Y(obj);
        List list2 = AbstractC8276x5.f35673a;
        Long l9 = (Long) c5136g0.getValue();
        if (l9 != null && l9.longValue() == j8) {
            this.f34346v.m8392g(j8);
            this.f34347w.m8392g(SystemClock.elapsedRealtime());
            this.f34348x.setValue(Boolean.FALSE);
            c5136g0.setValue(null);
            c11122w.mo5720l(j8);
            C3057n0.f11008a.m5415e("PlayerSurface TV seek committed targetMs=" + j8);
        }
        return c0900b;
    }
}
