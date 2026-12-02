package p320k5;

import java.util.UUID;
import org.json.JSONObject;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.C7267i0;
import p293h7.InterfaceC7631D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.X6 */
/* loaded from: classes3.dex */
public final class C9207X6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C12505z f38804q;

    /* renamed from: r */
    public int f38805r;

    /* renamed from: s */
    public final /* synthetic */ String f38806s;

    /* renamed from: t */
    public final /* synthetic */ String f38807t;

    /* renamed from: u */
    public final /* synthetic */ EnumC9176U2 f38808u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9207X6(String str, String str2, EnumC9176U2 enumC9176U2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38806s = str;
        this.f38807t = str2;
        this.f38808u = enumC9176U2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9207X6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9207X6(this.f38806s, this.f38807t, this.f38808u, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12505z c12505z;
        C12505z c12505z2;
        int i8;
        Object m15386a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f38805r;
        String str = "";
        String str2 = this.f38807t;
        EnumC9176U2 enumC9176U2 = this.f38808u;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9235a7 c9235a7 = C9235a7.f38924a;
            String str3 = this.f38806s;
            AbstractC5444k.m9028h(str3, "input");
            String obj2 = AbstractC7049p.m12333E1(str3).toString();
            AbstractC5444k.m9028h(obj2, "<this>");
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, obj2);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z != null) {
                if (!c12505z.f52741j || c12505z.f52733b.length() != 0 || c12505z.f52734c.length() != 0 || c12505z.m19792g() != null || c12505z.f52739h != null) {
                    c12505z = null;
                }
                if (c12505z != null) {
                    C12504y m19791f = c12505z.m19791f();
                    if (!AbstractC7056w.m12383A0(m19791f.m19777d().m19787b(), "/", false)) {
                        m19791f.m19774a("");
                    }
                    c12505z2 = m19791f.m19777d();
                    if (c12505z2 != null) {
                        throw new IllegalArgumentException("Enter the HTTPS address of your server.");
                    }
                    if (!AbstractC7049p.m12354c1(str2)) {
                        while (i8 < str2.length()) {
                            char charAt = str2.charAt(i8);
                            i8 = ('!' <= charAt && charAt < 127) ? i8 + 1 : 0;
                        }
                        String str4 = enumC9176U2 == EnumC9176U2.f38597o ? "library/sections" : "Users/Me";
                        C9235a7 c9235a72 = C9235a7.f38924a;
                        C12505z m19796k = c12505z2.m19796k(str4);
                        if (m19796k == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        this.f38804q = c12505z2;
                        this.f38805r = 1;
                        m15386a = C9235a7.m15386a(m19796k, enumC9176U2, str2, this);
                        if (m15386a == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    throw new IllegalArgumentException("Enter a valid account token.");
                }
            }
            c12505z2 = null;
            if (c12505z2 != null) {
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C12505z c12505z3 = this.f38804q;
            AbstractC4759u.m7881Y(obj);
            c12505z2 = c12505z3;
            m15386a = obj;
        }
        JSONObject jSONObject = (JSONObject) m15386a;
        if (enumC9176U2 == EnumC9176U2.f38597o) {
            jSONObject.getJSONObject("MediaContainer");
        } else {
            str = jSONObject.getString("Id");
        }
        String str5 = str;
        byte[] bytes = (enumC9176U2.name() + ":" + c12505z2).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        String uuid = UUID.nameUUIDFromBytes(bytes).toString();
        AbstractC5444k.m9027g(uuid, "toString(...)");
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(enumC9176U2.f38600m, c12505z2.f52735d), " · ", null, null, 0, null, null, 62);
        AbstractC5444k.m9025e(str5);
        C9167T2 c9167t2 = new C9167T2(uuid, this.f38808u, c12505z2.f52740i, m2306R0, str5);
        C9235a7.m15387b(new C7267i0(c9167t2, str2, uuid, 16));
        return c9167t2;
    }
}
