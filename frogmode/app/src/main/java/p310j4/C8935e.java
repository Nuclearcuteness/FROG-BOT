package p310j4;

import java.io.IOException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p136P7.AbstractC3580b;
import p136P7.C3585g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: j4.e */
/* loaded from: classes3.dex */
public final class C8935e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C8936f f37443q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8935e(C8936f c8936f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37443q = c8936f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8935e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8935e(this.f37443q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C8936f c8936f = this.f37443q;
        synchronized (c8936f) {
            if (!c8936f.f37458x || c8936f.f37459y) {
                return C0900B.f3255a;
            }
            try {
                c8936f.m14895A();
            } catch (IOException unused) {
                c8936f.f37460z = true;
            }
            try {
                if (c8936f.f37455u >= 2000) {
                    c8936f.m14896E();
                }
            } catch (IOException unused2) {
                c8936f.f37445A = true;
                c8936f.f37456v = AbstractC3580b.m6624b(new C3585g());
            }
            return C0900B.f3255a;
        }
    }
}
