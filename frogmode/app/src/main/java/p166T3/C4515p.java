package p166T3;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p287h1.C7534h;
import p287h1.C7537k;
import p293h7.InterfaceC7631D;

/* renamed from: T3.p */
/* loaded from: classes.dex */
public final class C4515p extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17466q;

    /* renamed from: r */
    public /* synthetic */ Object f17467r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f17468s;

    /* renamed from: t */
    public final /* synthetic */ C7534h f17469t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4515p(InterfaceC5044e interfaceC5044e, C7534h c7534h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17468s = (AbstractC3103i) interfaceC5044e;
        this.f17469t = c7534h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4515p) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4515p c4515p = new C4515p(this.f17468s, this.f17469t, interfaceC2717d);
        c4515p.f17467r = obj;
        return c4515p;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f17466q;
        C7534h c7534h = this.f17469t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f17467r;
                ?? r12 = this.f17468s;
                this.f17466q = 1;
                obj = r12.mo3i(interfaceC7631D, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c7534h.m13049a(obj);
        } catch (CancellationException unused) {
            c7534h.f31023d = true;
            C7537k c7537k = c7534h.f31021b;
            if (c7537k != null && c7537k.f31026n.cancel(true)) {
                c7534h.f31020a = null;
                c7534h.f31021b = null;
                c7534h.f31022c = null;
            }
        } catch (Throwable th) {
            c7534h.m13050b(th);
        }
        return C0900B.f3255a;
    }
}
