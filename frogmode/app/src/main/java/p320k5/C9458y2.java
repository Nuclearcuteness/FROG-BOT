package p320k5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p266e7.C7047n;
import p293h7.InterfaceC7631D;

/* renamed from: k5.y2 */
/* loaded from: classes3.dex */
public final class C9458y2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39935q;

    /* renamed from: r */
    public final /* synthetic */ String f39936r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9458y2(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39936r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9458y2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9458y2(this.f39936r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39935q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C7047n c7047n = C9042F2.f37832b;
            String str = this.f39936r;
            if (!c7047n.m12325e(str)) {
                return C1157z.f3959m;
            }
            C9042F2 c9042f2 = C9042F2.f37831a;
            String m15156u = C9042F2.m15156u(AbstractC5147m.m8443n("users/", str, "/recommended-tracks"), new C0911j("limit", "12"));
            this.f39935q = 1;
            obj = C9042F2.m15146c(m15156u, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return (List) obj;
    }
}
