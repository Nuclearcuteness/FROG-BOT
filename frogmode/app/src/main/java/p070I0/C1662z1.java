package p070I0;

import android.view.View;
import androidx.lifecycle.InterfaceC6230w;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5162t0;
import p188W.C5166v0;
import p188W.C5168w0;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p322k7.InterfaceC9524k0;

/* renamed from: I0.z1 */
/* loaded from: classes.dex */
public final class C1662z1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5831q;

    /* renamed from: r */
    public /* synthetic */ Object f5832r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f5833s;

    /* renamed from: t */
    public final /* synthetic */ C5168w0 f5834t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC6230w f5835u;

    /* renamed from: v */
    public final /* synthetic */ C1526A1 f5836v;

    /* renamed from: w */
    public final /* synthetic */ View f5837w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662z1(C5457x c5457x, C5168w0 c5168w0, InterfaceC6230w interfaceC6230w, C1526A1 c1526a1, View view, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5833s = c5457x;
        this.f5834t = c5168w0;
        this.f5835u = interfaceC6230w;
        this.f5836v = c1526a1;
        this.f5837w = view;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1662z1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1662z1 c1662z1 = new C1662z1(this.f5833s, this.f5834t, this.f5835u, this.f5836v, this.f5837w, interfaceC2717d);
        c1662z1.f5832r = obj;
        return c1662z1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7692l0 interfaceC7692l0;
        C7636F0 c7636f0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5831q;
        InterfaceC6230w interfaceC6230w = this.f5835u;
        C0900B c0900b = C0900B.f3255a;
        C1526A1 c1526a1 = this.f5836v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f5832r;
            try {
                C1559M0 c1559m0 = (C1559M0) this.f5833s.f22113m;
                if (c1559m0 != null) {
                    InterfaceC9524k0 m3274a = AbstractC1535D1.m3274a(this.f5837w.getContext().getApplicationContext());
                    c1559m0.f5502m.m8387g(((Number) m3274a.getValue()).floatValue());
                    c7636f0 = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C1659y1(m3274a, c1559m0, null), 3);
                } else {
                    c7636f0 = null;
                }
                try {
                    C5168w0 c5168w0 = this.f5834t;
                    this.f5832r = c7636f0;
                    this.f5831q = 1;
                    C5166v0 c5166v0 = new C5166v0(c5168w0, null);
                    InterfaceC2723j interfaceC2723j = this.f11112n;
                    AbstractC5444k.m9025e(interfaceC2723j);
                    Object m13216H = AbstractC7635F.m13216H(c5168w0.f20836a, new C5162t0(c5168w0, c5166v0, AbstractC5157r.m8557L(interfaceC2723j), null), this);
                    if (m13216H != enumC2975a) {
                        m13216H = c0900b;
                    }
                    if (m13216H != enumC2975a) {
                        m13216H = c0900b;
                    }
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                    interfaceC7692l0 = c7636f0;
                } catch (Throwable th) {
                    interfaceC7692l0 = c7636f0;
                    th = th;
                    if (interfaceC7692l0 != null) {
                    }
                    interfaceC6230w.mo3697h().mo5286e(c1526a1);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                interfaceC7692l0 = null;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7692l0 = (InterfaceC7692l0) this.f5832r;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                if (interfaceC7692l0 != null) {
                    interfaceC7692l0.mo13203c(null);
                }
                interfaceC6230w.mo3697h().mo5286e(c1526a1);
                throw th;
            }
        }
        if (interfaceC7692l0 != null) {
            interfaceC7692l0.mo13203c(null);
        }
        interfaceC6230w.mo3697h().mo5286e(c1526a1);
        return c0900b;
    }
}
