package p320k5;

import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.z */
/* loaded from: classes3.dex */
public final class C9464z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39958q;

    /* renamed from: r */
    public /* synthetic */ Object f39959r;

    /* renamed from: s */
    public final /* synthetic */ int f39960s;

    /* renamed from: t */
    public final /* synthetic */ C9227a f39961t;

    /* renamed from: u */
    public final /* synthetic */ String f39962u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9464z(int i8, InterfaceC2717d interfaceC2717d, String str, C9227a c9227a) {
        super(2, interfaceC2717d);
        this.f39960s = i8;
        this.f39961t = c9227a;
        this.f39962u = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9464z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9227a c9227a = this.f39961t;
        C9464z c9464z = new C9464z(this.f39960s, interfaceC2717d, this.f39962u, c9227a);
        c9464z.f39959r = obj;
        return c9464z;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39958q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (this.f39960s != 0) {
                    return null;
                }
                C9227a c9227a = this.f39961t;
                String str = this.f39962u;
                C9278f0 c9278f0 = C9278f0.f39110a;
                String str2 = "https://coomer.st/api/v1/" + c9227a.f38887a + "/user/" + str + "/profile";
                this.f39958q = 1;
                obj = C9278f0.m15427o(c9278f0, str2, this, 4);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = new JSONObject((String) obj);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (JSONObject) (m7903z instanceof C0913l ? null : m7903z);
    }
}
