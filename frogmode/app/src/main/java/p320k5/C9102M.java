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

/* renamed from: k5.M */
/* loaded from: classes3.dex */
public final class C9102M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38195q;

    /* renamed from: r */
    public /* synthetic */ Object f38196r;

    /* renamed from: s */
    public final /* synthetic */ int f38197s;

    /* renamed from: t */
    public final /* synthetic */ C9227a f38198t;

    /* renamed from: u */
    public final /* synthetic */ String f38199u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9102M(int i8, InterfaceC2717d interfaceC2717d, String str, C9227a c9227a) {
        super(2, interfaceC2717d);
        this.f38197s = i8;
        this.f38198t = c9227a;
        this.f38199u = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9102M) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9227a c9227a = this.f38198t;
        C9102M c9102m = new C9102M(this.f38197s, interfaceC2717d, this.f38199u, c9227a);
        c9102m.f38196r = obj;
        return c9102m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38195q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (this.f38197s != 0) {
                    return null;
                }
                C9227a c9227a = this.f38198t;
                String str = this.f38199u;
                C9278f0 c9278f0 = C9278f0.f39110a;
                String str2 = "https://cum.st/api/v1/" + c9227a.f38887a + "/user/" + str + "/profile";
                this.f38195q = 1;
                obj = C9278f0.m15427o(c9278f0, str2, this, 6);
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
