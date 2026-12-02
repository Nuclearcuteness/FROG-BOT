package p320k5;

import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.U5 */
/* loaded from: classes3.dex */
public final class C9179U5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38615q;

    /* renamed from: r */
    public final /* synthetic */ C12505z f38616r;

    /* renamed from: s */
    public final /* synthetic */ String f38617s;

    /* renamed from: t */
    public final /* synthetic */ String f38618t;

    /* renamed from: u */
    public final /* synthetic */ C12470D f38619u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9179U5(C12505z c12505z, String str, String str2, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38616r = c12505z;
        this.f38617s = str;
        this.f38618t = str2;
        this.f38619u = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9179U5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9179U5(this.f38616r, this.f38617s, this.f38618t, this.f38619u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38615q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                String str = this.f38618t;
                C12470D c12470d = this.f38619u;
                C12504y m19791f = this.f38616r.m19791f();
                m19791f.m19776c("source", this.f38617s);
                C12505z m19777d = m19791f.m19777d();
                this.f38615q = 1;
                obj = C9188V5.m15329s(str, c12470d, m19777d, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            return (JSONObject) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return null;
        }
    }
}
