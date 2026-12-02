package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: i5.k5 */
/* loaded from: classes3.dex */
public final class C8146k5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34714q;

    /* renamed from: r */
    public /* synthetic */ Object f34715r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34716s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f34717t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f34718u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f34719v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f34720w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f34721x;

    /* renamed from: y */
    public final /* synthetic */ C10257p f34722y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8146k5(boolean z8, InterfaceC5042c interfaceC5042c, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34716s = z8;
        this.f34717t = interfaceC5042c;
        this.f34718u = c5136g0;
        this.f34719v = interfaceC5122Z;
        this.f34720w = interfaceC5122Z2;
        this.f34721x = interfaceC5122Z3;
        this.f34722y = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8146k5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8146k5 c8146k5 = new C8146k5(this.f34716s, this.f34717t, this.f34718u, this.f34719v, this.f34720w, this.f34721x, this.f34722y, interfaceC2717d);
        c8146k5.f34715r = obj;
        return c8146k5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        if ((r7 instanceof p041E6.C0913l) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(32, r6) == r0) goto L33;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34714q;
        Object obj2 = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f34715r;
            if (AbstractC8276x5.m13827e(this.f34718u) && this.f34716s) {
                InterfaceC5122Z interfaceC5122Z = this.f34719v;
                ((Boolean) interfaceC5122Z.getValue()).getClass();
                interfaceC5122Z.setValue(Boolean.FALSE);
                this.f34715r = interfaceC7631D;
                this.f34714q = 1;
            }
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj2;
        }
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        if (((Boolean) this.f34720w.getValue()).booleanValue() && !AbstractC8276x5.m13846r(this.f34721x)) {
            try {
                this.f34722y.m16366b();
                m7903z = obj2;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
        }
        this.f34715r = null;
        this.f34714q = 2;
        return this.f34717t.mo350c(this) == enumC2975a ? enumC2975a : obj2;
    }
}
