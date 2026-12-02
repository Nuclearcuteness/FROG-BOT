package p091K4;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.L3 */
/* loaded from: classes3.dex */
public final class C2151L3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7799q;

    /* renamed from: r */
    public final /* synthetic */ C2382c4 f7800r;

    /* renamed from: s */
    public final /* synthetic */ int f7801s;

    /* renamed from: t */
    public final /* synthetic */ int f7802t;

    /* renamed from: u */
    public final /* synthetic */ String f7803u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2151L3(C2382c4 c2382c4, int i8, int i9, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7800r = c2382c4;
        this.f7801s = i8;
        this.f7802t = i9;
        this.f7803u = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2151L3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2151L3(this.f7800r, this.f7801s, this.f7802t, this.f7803u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7799q;
        C2382c4 c2382c4 = this.f7800r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                String str = "https://megaplay.buzz/stream/mal/" + this.f7801s + "/" + this.f7802t + "/" + this.f7803u;
                Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("Referer", "https://2dhive.com/"));
                this.f7799q = 1;
                Set set = C2382c4.f8607J;
                obj = c2382c4.m4553F(this, str, m2225d0);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (String) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = "";
        }
        Set set2 = C2382c4.f8607J;
        c2382c4.getClass();
        return Boolean.valueOf(C2382c4.m4529J((String) m7903z));
    }
}
