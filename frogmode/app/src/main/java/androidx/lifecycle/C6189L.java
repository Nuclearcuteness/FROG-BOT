package androidx.lifecycle;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: androidx.lifecycle.L */
/* loaded from: classes3.dex */
public final class C6189L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f24816q;

    /* renamed from: r */
    public /* synthetic */ Object f24817r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC2997b f24818s;

    /* renamed from: t */
    public final /* synthetic */ EnumC6223p f24819t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f24820u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6189L(AbstractC2997b abstractC2997b, EnumC6223p enumC6223p, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f24818s = abstractC2997b;
        this.f24819t = enumC6223p;
        this.f24820u = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6189L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6189L c6189l = new C6189L(this.f24818s, this.f24819t, this.f24820u, interfaceC2717d);
        c6189l.f24817r = obj;
        return c6189l;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f24816q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f24817r;
            C10363e c10363e = AbstractC7655P.f31475a;
            C8383e c8383e = AbstractC10217o.f43607a.f36049r;
            C6188K c6188k = new C6188K(this.f24818s, this.f24819t, interfaceC7631D, this.f24820u, null);
            this.f24816q = 1;
            if (AbstractC7635F.m13216H(c8383e, c6188k, this) == enumC2975a) {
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
