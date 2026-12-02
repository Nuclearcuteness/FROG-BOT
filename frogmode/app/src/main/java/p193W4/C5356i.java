package p193W4;

import org.json.JSONObject;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p375q7.C10730h;

/* renamed from: W4.i */
/* loaded from: classes3.dex */
public final class C5356i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f21729q;

    /* renamed from: r */
    public C10730h f21730r;

    /* renamed from: s */
    public JSONObject f21731s;

    /* renamed from: t */
    public int f21732t;

    /* renamed from: u */
    public final /* synthetic */ JSONObject f21733u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5356i(JSONObject jSONObject, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21733u = jSONObject;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5356i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5356i(this.f21733u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        JSONObject jSONObject;
        String str;
        C10730h c10730h;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21732t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            JSONObject jSONObject2 = this.f21733u;
            String optString = jSONObject2.optString("id");
            AbstractC5444k.m9025e(optString);
            if (AbstractC7049p.m12354c1(optString)) {
                return null;
            }
            C10730h c10730h2 = C5364k.f21774d;
            this.f21729q = optString;
            this.f21730r = c10730h2;
            this.f21731s = jSONObject2;
            this.f21732t = 1;
            if (c10730h2.m17203a(this) == enumC2975a) {
                return enumC2975a;
            }
            jSONObject = jSONObject2;
            str = optString;
            c10730h = c10730h2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject = this.f21731s;
            c10730h = this.f21730r;
            str = this.f21729q;
            AbstractC4759u.m7881Y(obj);
        }
        try {
            C5364k c5364k = C5364k.f21771a;
            AbstractC5444k.m9025e(str);
            return C5364k.m8843b(str) ? C5364k.m8844c(jSONObject) : null;
        } finally {
            c10730h.m17205c();
        }
    }
}
