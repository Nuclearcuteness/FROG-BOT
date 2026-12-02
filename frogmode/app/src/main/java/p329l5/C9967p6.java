package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5268H;
import p193W4.C5379n2;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9256c8;
import p320k5.C9426u6;
import p449z7.C12470D;

/* renamed from: l5.p6 */
/* loaded from: classes3.dex */
public final class C9967p6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f42634q;

    /* renamed from: r */
    public final /* synthetic */ C9132P2 f42635r;

    /* renamed from: s */
    public final /* synthetic */ C9426u6 f42636s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9967p6(Context context, C9132P2 c9132p2, C9426u6 c9426u6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42634q = context;
        this.f42635r = c9132p2;
        this.f42636s = c9426u6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9967p6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9967p6(this.f42634q, this.f42635r, this.f42636s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12470D c12470d = C5268H.f21283a;
        C9256c8 c9256c8 = C9256c8.f39014a;
        C5379n2 m15400j = C9256c8.m15400j(this.f42635r);
        C9426u6 c9426u6 = this.f42636s;
        return C5268H.m8782e(this.f42634q, m15400j, c9426u6.f39799a, c9426u6.f39800b);
    }
}
