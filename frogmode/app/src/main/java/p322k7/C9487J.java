package p322k7;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p340m7.C10225w;

/* renamed from: k7.J */
/* loaded from: classes.dex */
public final class C9487J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40036q;

    /* renamed from: r */
    public /* synthetic */ Object f40037r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC9517h f40038s;

    /* renamed from: t */
    public final /* synthetic */ C9528m0 f40039t;

    /* renamed from: u */
    public final /* synthetic */ Serializable f40040u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9487J(InterfaceC9517h interfaceC9517h, C9528m0 c9528m0, Serializable serializable, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40038s = interfaceC9517h;
        this.f40039t = c9528m0;
        this.f40040u = serializable;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9487J) mo4m((InterfaceC2717d) obj2, (EnumC9506b0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9487J c9487j = new C9487J(this.f40038s, this.f40039t, this.f40040u, interfaceC2717d);
        c9487j.f40037r = obj;
        return c9487j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40036q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            int ordinal = ((EnumC9506b0) this.f40037r).ordinal();
            C9528m0 c9528m0 = this.f40039t;
            if (ordinal == 0) {
                this.f40036q = 1;
                if (this.f40038s.mo5838b(c9528m0, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else if (ordinal == 2) {
                C10225w c10225w = AbstractC9502Z.f40084a;
                Serializable serializable = this.f40040u;
                if (serializable == c10225w) {
                    c9528m0.getClass();
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                c9528m0.m15773k(null, serializable);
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
