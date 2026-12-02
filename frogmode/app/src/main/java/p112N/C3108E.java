package p112N;

import p041E6.C0900B;
import p078J.C1862i0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5113U0;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: N.E */
/* loaded from: classes3.dex */
public final class C3108E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11130q;

    /* renamed from: r */
    public /* synthetic */ Object f11131r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5113U0 f11132s;

    /* renamed from: t */
    public final /* synthetic */ C11363c f11133t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3108E(InterfaceC5113U0 interfaceC5113U0, C11363c c11363c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11132s = interfaceC5113U0;
        this.f11133t = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3108E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3108E c3108e = new C3108E(this.f11132s, this.f11133t, interfaceC2717d);
        c3108e.f11131r = obj;
        return c3108e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11130q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f11131r;
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C3106C(this.f11132s, 0));
            C1862i0 c1862i0 = new C1862i0(this.f11133t, 1, interfaceC7631D);
            this.f11130q = 1;
            if (m8581e0.mo5838b(c1862i0, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
