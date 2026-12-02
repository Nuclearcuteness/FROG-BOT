package p320k5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.C4494J;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p193W4.C5259E;
import p193W4.C5268H;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p423w7.C11862s;
import p449z7.C12470D;

/* renamed from: k5.z6 */
/* loaded from: classes3.dex */
public final class C9471z6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39990q;

    /* renamed from: r */
    public final /* synthetic */ C9171T6 f39991r;

    /* renamed from: s */
    public final /* synthetic */ Context f39992s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9471z6(C9171T6 c9171t6, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39991r = c9171t6;
        this.f39992s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9471z6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9471z6(this.f39991r, this.f39992s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object value;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39990q;
        C0900B c0900b = C0900B.f3255a;
        C9171T6 c9171t6 = this.f39991r;
        Context context = this.f39992s;
        C4494J c4494j = c9171t6.f38578b;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!c4494j.f17397b.m7548a()) {
                AbstractC5444k.m9028h(context, "context");
                ((C7537k) C4757s.m7851g(context).m7854d(c4494j.f17396a).f17374a).get();
            }
            C9462y6 c9462y6 = c9171t6.f38577a;
            C9426u6 c9426u6 = c9462y6.f39955i;
            if (c9426u6 != null) {
                C12470D c12470d = C5268H.f21283a;
                C9256c8 c9256c8 = C9256c8.f39014a;
                C5379n2 m15400j = C9256c8.m15400j(c9462y6.f39948b);
                this.f39990q = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5259E(this.f39992s, m15400j, c9426u6.f39799a, c9426u6.f39800b, null), this);
                if (m13216H != enumC2975a) {
                    m13216H = c0900b;
                }
                if (m13216H == enumC2975a) {
                    return enumC2975a;
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C11862s c11862s = AbstractC9037E6.f37813a;
        AbstractC9037E6.m15141j(context, c4494j.f17396a).delete();
        C9528m0 c9528m0 = AbstractC9037E6.f37815c;
        do {
            value = c9528m0.getValue();
        } while (!c9528m0.m15771h(value, new Integer(((Number) value).intValue() + 1)));
        return c0900b;
    }
}
