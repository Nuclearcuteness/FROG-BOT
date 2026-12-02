package p415w;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: w.n */
/* loaded from: classes.dex */
public final class C11682n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49465q;

    /* renamed from: r */
    public /* synthetic */ Object f49466r;

    /* renamed from: s */
    public final /* synthetic */ C11684o f49467s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11682n(C11684o c11684o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49467s = c11684o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11682n) mo4m((InterfaceC2717d) obj2, (C0283N) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11682n c11682n = new C11682n(this.f49467s, interfaceC2717d);
        c11682n.f49466r = obj;
        return c11682n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49465q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0283N c0283n = (C0283N) this.f49466r;
            C11680m c11680m = new C11680m(this.f49467s, null);
            this.f49465q = 1;
            if (AbstractC6581D.m11788m(c0283n, c11680m, this) == enumC2975a) {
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
