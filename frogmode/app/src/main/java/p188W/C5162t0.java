package p188W;

import java.util.List;
import p004A3.C0143q;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3424o0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p214Z.InterfaceC5784e;
import p234b0.C6282c;
import p243c0.C6443a;
import p243c0.C6444b;
import p252d0.C6818b;
import p277g0.AbstractC7366s;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p322k7.C9528m0;

/* renamed from: W.t0 */
/* loaded from: classes.dex */
public final class C5162t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C3424o0 f20787q;

    /* renamed from: r */
    public int f20788r;

    /* renamed from: s */
    public /* synthetic */ Object f20789s;

    /* renamed from: t */
    public final /* synthetic */ C5168w0 f20790t;

    /* renamed from: u */
    public final /* synthetic */ C5166v0 f20791u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5114V f20792v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5162t0(C5168w0 c5168w0, C5166v0 c5166v0, InterfaceC5114V interfaceC5114V, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20790t = c5168w0;
        this.f20791u = c5166v0;
        this.f20792v = interfaceC5114V;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5162t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5162t0 c5162t0 = new C5162t0(this.f20790t, this.f20791u, this.f20792v, interfaceC2717d);
        c5162t0.f20789s = obj;
        return c5162t0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9528m0 c9528m0;
        InterfaceC5784e interfaceC5784e;
        C6444b c6444b;
        InterfaceC7692l0 interfaceC7692l0;
        Throwable th;
        C3424o0 c3424o0;
        List m8641A;
        C5168w0 c5168w0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20788r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7692l0 m13238s = AbstractC7635F.m13238s(((InterfaceC7631D) this.f20789s).mo3532l());
            C5168w0.m8639u(this.f20790t, m13238s);
            C3424o0 m12745f = AbstractC7366s.m12745f(new C0143q(8, this.f20790t));
            C5112U c5112u = this.f20790t.f20856u;
            try {
                do {
                    c9528m0 = C5168w0.f20834v;
                    interfaceC5784e = (InterfaceC5784e) c9528m0.getValue();
                    c6444b = (C6444b) interfaceC5784e;
                    C6282c c6282c = c6444b.f25974o;
                    if (!c6282c.containsKey(c5112u)) {
                        boolean isEmpty = c6444b.isEmpty();
                        C6818b c6818b = C6818b.f27295a;
                        if (isEmpty) {
                            c6444b = new C6444b(c5112u, c5112u, c6282c.m10840c(c5112u, new C6443a(c6818b, c6818b)));
                        } else {
                            Object obj2 = c6444b.f25973n;
                            Object obj3 = c6282c.get(obj2);
                            AbstractC5444k.m9025e(obj3);
                            c6444b = new C6444b(c6444b.f25972m, c5112u, c6282c.m10840c(obj2, new C6443a(((C6443a) obj3).f25969a, c5112u)).m10840c(c5112u, new C6443a(obj2, c6818b)));
                        }
                    }
                    if (interfaceC5784e != c6444b) {
                    }
                    break;
                } while (!c9528m0.m15771h(interfaceC5784e, c6444b));
                break;
                C5168w0 c5168w02 = this.f20790t;
                synchronized (c5168w02.f20837b) {
                    m8641A = c5168w02.m8641A();
                }
                int size = m8641A.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((C5165v) m8641A.get(i9)).m8623q();
                }
                C5160s0 c5160s0 = new C5160s0(this.f20791u, this.f20792v, null);
                this.f20789s = m13238s;
                this.f20787q = m12745f;
                this.f20788r = 1;
                if (AbstractC7635F.m13230k(c5160s0, this) == enumC2975a) {
                    return enumC2975a;
                }
                interfaceC7692l0 = m13238s;
                c3424o0 = m12745f;
            } catch (Throwable th2) {
                interfaceC7692l0 = m13238s;
                th = th2;
                c3424o0 = m12745f;
                c3424o0.m6107b();
                c5168w0 = this.f20790t;
                synchronized (c5168w0.f20837b) {
                    try {
                        if (c5168w0.f20838c == interfaceC7692l0) {
                            c5168w0.f20838c = null;
                        }
                        c5168w0.m8649x();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                C9528m0 c9528m02 = C5168w0.f20834v;
                C5112U.m8380b(this.f20790t.f20856u);
                throw th;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3424o0 = this.f20787q;
            interfaceC7692l0 = (InterfaceC7692l0) this.f20789s;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th4) {
                th = th4;
                c3424o0.m6107b();
                c5168w0 = this.f20790t;
                synchronized (c5168w0.f20837b) {
                }
            }
        }
        c3424o0.m6107b();
        C5168w0 c5168w03 = this.f20790t;
        synchronized (c5168w03.f20837b) {
            try {
                if (c5168w03.f20838c == interfaceC7692l0) {
                    c5168w03.f20838c = null;
                }
                c5168w03.m8649x();
            } catch (Throwable th5) {
                throw th5;
            }
        }
        C9528m0 c9528m03 = C5168w0.f20834v;
        C5112U.m8380b(this.f20790t.f20856u);
        return C0900B.f3255a;
    }
}
