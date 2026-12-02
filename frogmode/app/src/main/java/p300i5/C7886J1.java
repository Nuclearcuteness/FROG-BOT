package p300i5;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.J1 */
/* loaded from: classes3.dex */
public final class C7886J1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32518q;

    /* renamed from: r */
    public /* synthetic */ Object f32519r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32520s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f32521t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f32522u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f32523v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32524w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f32525x;

    /* renamed from: y */
    public final /* synthetic */ C10257p f32526y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7886J1(boolean z8, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C10257p c10257p, C10257p c10257p2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32520s = z8;
        this.f32521t = c5136g0;
        this.f32522u = interfaceC5122Z;
        this.f32523v = interfaceC5122Z2;
        this.f32524w = interfaceC5122Z3;
        this.f32525x = c10257p;
        this.f32526y = c10257p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7886J1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7886J1 c7886j1 = new C7886J1(this.f32520s, this.f32521t, this.f32522u, this.f32523v, this.f32524w, this.f32525x, this.f32526y, interfaceC2717d);
        c7886j1.f32519r = obj;
        return c7886j1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(1:(1:4)(2:26|27))(3:28|(2:32|(1:34))|15)|5|(5:9|10|11|12|13)|20|21|22|15) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0072, code lost:
    
        if ((r6 instanceof p041E6.C0913l) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        p174U3.AbstractC4759u.m7903z(r6);
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32518q;
        Object obj2 = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32519r;
            if (AbstractC7979T1.m13635o(this.f32521t) && this.f32520s) {
                InterfaceC5122Z interfaceC5122Z = this.f32522u;
                ((Boolean) interfaceC5122Z.getValue()).getClass();
                interfaceC5122Z.setValue(Boolean.FALSE);
                this.f32519r = interfaceC7631D;
                this.f32518q = 1;
                if (AbstractC7635F.m13231l(32L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return obj2;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        if (((Boolean) this.f32523v.getValue()).booleanValue() && !AbstractC7979T1.m13639s(this.f32524w)) {
            try {
                this.f32525x.m16366b();
                m7903z = obj2;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
        }
        this.f32526y.m16366b();
        return obj2;
    }
}
