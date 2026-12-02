package p004A3;

import p041E6.C0900B;
import p091K4.C2591r3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p407v.C11350Q;
import p407v.C11362b0;
import p407v.C11400u0;
import p445z3.C12391m;

/* renamed from: A3.H */
/* loaded from: classes.dex */
public final class C0116H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f445q;

    /* renamed from: r */
    public final /* synthetic */ float f446r;

    /* renamed from: s */
    public final /* synthetic */ C11362b0 f447s;

    /* renamed from: t */
    public final /* synthetic */ C12391m f448t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0116H(float f8, C11362b0 c11362b0, C12391m c12391m, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f446r = f8;
        this.f447s = c11362b0;
        this.f448t = c12391m;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0116H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0116H(this.f446r, this.f447s, this.f448t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        if (r10 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0036, code lost:
    
        if (r4.m18561p(r5, r4.f48202b.getValue(), r9) == r0) goto L29;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m18553a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f445q;
        C0900B c0900b = C0900B.f3255a;
        C11362b0 c11362b0 = this.f447s;
        float f8 = this.f446r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (f8 > 0.0f) {
                this.f445q = 1;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        if (f8 == 0.0f) {
            this.f445q = 2;
            C11400u0 c11400u0 = c11362b0.f48205e;
            if (c11400u0 != null) {
                Object value = c11362b0.f48203c.getValue();
                C12391m c12391m = this.f448t;
                if (!AbstractC5444k.m9023c(value, c12391m) || !AbstractC5444k.m9023c(c11362b0.f48202b.getValue(), c12391m)) {
                    m18553a = C11350Q.m18553a(c11362b0.f48211k, new C2591r3(c11362b0, c12391m, c11400u0, null, 11), this);
                }
            }
            m18553a = c0900b;
            if (m18553a == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
