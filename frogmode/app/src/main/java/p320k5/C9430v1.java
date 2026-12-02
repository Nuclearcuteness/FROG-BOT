package p320k5;

import java.io.IOException;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p041E6.C0900B;
import p068H7.C1497g;
import p091K4.C2255Sa;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12481b;
import p449z7.C12505z;

/* renamed from: k5.v1 */
/* loaded from: classes3.dex */
public final class C9430v1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39821q;

    /* renamed from: r */
    public final /* synthetic */ String f39822r;

    /* renamed from: s */
    public final /* synthetic */ String f39823s;

    /* renamed from: t */
    public final /* synthetic */ JSONObject f39824t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9430v1(String str, String str2, JSONObject jSONObject, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39822r = str;
        this.f39823s = str2;
        this.f39824t = jSONObject;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9430v1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9430v1(this.f39822r, this.f39823s, this.f39824t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f39821q;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12472F c12472f = new C12472F();
        c12472f.m19719i(this.f39822r);
        c12472f.m19715e("Accept", "application/json,text/html;q=0.9,*/*;q=0.5");
        c12472f.m19715e("User-Agent", this.f39823s);
        JSONObject jSONObject = this.f39824t;
        if (jSONObject != null) {
            String jSONObject2 = jSONObject.toString();
            AbstractC5444k.m9027g(jSONObject2, "toString(...)");
            Pattern pattern = C12468B.f52508d;
            c12472f.m19717g("POST", C12481b.m19748d(jSONObject2, AbstractC12474H.m19727g("application/json")));
        }
        C1497g m19712b = c12472f.m19712b();
        boolean m9023c = AbstractC5444k.m9023c(((C12505z) m19712b.f5254b).f52735d, "api.audius.co");
        if (m9023c && C9466z1.f39975i > System.nanoTime()) {
            throw new IOException("Music search is temporarily busy.");
        }
        C12470D c12470d = (C12470D) C9466z1.f39968b.getValue();
        C2255Sa c2255Sa = new C2255Sa(i8, m9023c);
        this.f39821q = 1;
        Object m15176g = AbstractC9053G4.m15176g(c12470d, m19712b, c2255Sa, this);
        return m15176g == enumC2975a ? enumC2975a : m15176g;
    }
}
