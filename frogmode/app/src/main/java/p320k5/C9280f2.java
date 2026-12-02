package p320k5;

import p041E6.C0900B;
import p059G6.C1332j;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.f2 */
/* loaded from: classes3.dex */
public final class C9280f2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39122q;

    /* renamed from: r */
    public final /* synthetic */ C9370o4 f39123r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9280f2(C9370o4 c9370o4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39123r = c9370o4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9280f2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9280f2(this.f39123r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39122q;
        C9370o4 c9370o4 = this.f39123r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12472F c12472f = new C12472F();
            c12472f.m19719i(c9370o4.f39537c);
            C1497g m19712b = c12472f.m19712b();
            C12470D c12470d = AbstractC10102f.f43270b;
            if (c12470d == null) {
                AbstractC5444k.m9032l("httpClient");
                throw null;
            }
            C9023D1 c9023d1 = new C9023D1(5);
            this.f39122q = 1;
            obj = AbstractC9053G4.m15176g(c12470d, m19712b, c9023d1, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        C9290g2 c9290g2 = C9290g2.f39159a;
        C1332j m15448b = C9290g2.m15448b(str);
        C9379p4 c9379p4 = C9379p4.f39575a;
        C9379p4.m15598a(str, c9370o4);
        return m15448b;
    }
}
