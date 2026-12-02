package p004A3;

import p041E6.C0900B;
import p091K4.C2005Ab;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11350Q;
import p407v.C11362b0;
import p407v.C11400u0;
import p445z3.C12391m;

/* renamed from: A3.J */
/* loaded from: classes.dex */
public final class C0118J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f453q;

    /* renamed from: r */
    public /* synthetic */ Object f454r;

    /* renamed from: s */
    public final /* synthetic */ C11362b0 f455s;

    /* renamed from: t */
    public final /* synthetic */ C12391m f456t;

    /* renamed from: u */
    public final /* synthetic */ C11400u0 f457u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0118J(C11362b0 c11362b0, C12391m c12391m, C11400u0 c11400u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f455s = c11362b0;
        this.f456t = c12391m;
        this.f457u = c11400u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0118J) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0118J c0118j = new C0118J(this.f455s, this.f456t, this.f457u, interfaceC2717d);
        c0118j.f454r = obj;
        return c0118j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r0 == r6) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089 A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f453q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f454r;
        C11362b0 c11362b0 = this.f455s;
        Object value = c11362b0.f48203c.getValue();
        C12391m c12391m = this.f456t;
        InterfaceC2717d interfaceC2717d = null;
        if (!AbstractC5444k.m9023c(value, c12391m)) {
            this.f453q = 1;
            C11400u0 c11400u0 = c11362b0.f48205e;
            if (c11400u0 != null) {
                obj2 = C11350Q.m18553a(c11362b0.f48211k, new C2005Ab(c11400u0, c11362b0, c12391m, interfaceC2717d, 1), this);
            }
            obj2 = c0900b;
            return obj2 == enumC2975a ? enumC2975a : c0900b;
        }
        long longValue = ((Number) this.f457u.f48385l.getValue()).longValue() / 1000000;
        C5128c0 c5128c0 = c11362b0.f48208h;
        float m8386f = c5128c0.m8386f();
        C11326B0 m18587r = AbstractC11365d.m18587r((int) (c5128c0.m8386f() * longValue), 0, null, 6);
        C0117I c0117i = new C0117I(interfaceC7631D, c11362b0, c12391m, 0);
        this.f453q = 2;
        if (AbstractC11365d.m18574e(m8386f, 0.0f, m18587r, c0117i, this, 4) == enumC2975a) {
        }
    }
}
