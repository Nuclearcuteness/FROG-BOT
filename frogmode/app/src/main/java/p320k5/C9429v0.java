package p320k5;

import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3273F2;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p293h7.InterfaceC7631D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.v0 */
/* loaded from: classes3.dex */
public final class C9429v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39819q;

    /* renamed from: r */
    public final /* synthetic */ C9438w0 f39820r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9429v0(C9438w0 c9438w0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39820r = c9438w0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9429v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9429v0(this.f39820r, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0183 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object mo350c;
        C12505z c12505z;
        JSONArray jSONArray;
        C9384q0 c9384q0;
        Integer valueOf;
        boolean z8 = false;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39819q;
        C9438w0 c9438w0 = this.f39820r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5042c interfaceC5042c = c9438w0.f39850e;
            this.f39819q = 1;
            mo350c = interfaceC5042c.mo350c(this);
            if (mo350c == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            mo350c = obj;
        }
        JSONObject jSONObject = new JSONObject((String) mo350c);
        String str = c9438w0.f39846a;
        C7047n c7047n = AbstractC9067I0.f37969a;
        String m12336H1 = AbstractC7049p.m12336H1(str, '/');
        AbstractC5444k.m9028h(m12336H1, "<this>");
        C9384q0 c9384q02 = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, m12336H1);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (!c12505z.f52741j || c12505z.f52733b.length() != 0 || c12505z.f52734c.length() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("builds");
        if (jSONArray2.length() > 100) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray2.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = jSONArray2.optJSONObject(it.mo2221a());
            if (optJSONObject != null && AbstractC5444k.m9023c(optJSONObject.optString("platform"), c9438w0.f39847b)) {
                String optString = optJSONObject.optString("version");
                AbstractC5444k.m9025e(optString);
                if (AbstractC9067I0.f37969a.m12325e(optString)) {
                    String optString2 = optJSONObject.optString("path");
                    AbstractC5444k.m9027g(optString2, "optString(...)");
                    C12505z m19796k = c12505z.m19796k(optString2);
                    if (m19796k != null) {
                        if (m19796k.f52741j && AbstractC5444k.m9023c(m19796k.f52735d, c12505z.f52735d) && m19796k.f52736e == c12505z.f52736e && m19796k.f52733b.length() <= 0 && m19796k.f52734c.length() <= 0 && m19796k.m19792g() == null && m19796k.f52739h == null) {
                            Pattern compile = Pattern.compile("/releases/[A-Za-z0-9._-]+\\.apk");
                            AbstractC5444k.m9027g(compile, "compile(...)");
                            if (compile.matcher(m19796k.m19787b()).matches()) {
                                String optString3 = optJSONObject.optString("sha256");
                                Pattern compile2 = Pattern.compile("[A-Fa-f0-9]{64}");
                                AbstractC5444k.m9027g(compile2, "compile(...)");
                                AbstractC5444k.m9025e(optString3);
                                if (compile2.matcher(optString3).matches()) {
                                    if (optJSONObject.has("versionCode")) {
                                        jSONArray = jSONArray2;
                                        long optLong = optJSONObject.optLong("versionCode", -1L);
                                        Long valueOf2 = Long.valueOf(optLong);
                                        if (1 > optLong || optLong > 2147483647L) {
                                            valueOf2 = null;
                                        }
                                        valueOf = valueOf2 != null ? Integer.valueOf((int) valueOf2.longValue()) : null;
                                        c9384q0 = null;
                                        if (c9384q0 == null) {
                                            arrayList.add(c9384q0);
                                        }
                                        jSONArray2 = jSONArray;
                                        c9384q02 = null;
                                    } else {
                                        jSONArray = jSONArray2;
                                    }
                                    String upperCase = optString3.toUpperCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                    c9384q0 = new C9384q0(optString, valueOf, m19796k.f52740i, upperCase);
                                    if (c9384q0 == null) {
                                    }
                                    jSONArray2 = jSONArray;
                                    c9384q02 = null;
                                }
                            }
                        }
                        jSONArray = jSONArray2;
                        c9384q0 = null;
                        if (c9384q0 == null) {
                        }
                        jSONArray2 = jSONArray;
                        c9384q02 = null;
                    }
                }
            }
            jSONArray = jSONArray2;
            c9384q0 = c9384q02;
            if (c9384q0 == null) {
            }
            jSONArray2 = jSONArray;
            c9384q02 = null;
        }
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("No valid release for this platform");
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C9384q0 c9384q03 = (C9384q0) obj2;
            int m15200a = AbstractC9067I0.m15200a(c9384q03.f39606a, c9438w0.f39848c);
            Integer num = c9384q03.f39607b;
            if (num != null) {
                if (num.intValue() > c9438w0.f39849d && m15200a >= 0) {
                    arrayList2.add(obj2);
                }
            } else if (m15200a > 0) {
                arrayList2.add(obj2);
            }
        }
        C9384q0 c9384q04 = (C9384q0) AbstractC1147p.m2312X0(arrayList2, new C3273F2(1, new C6976W(11)));
        JSONObject optJSONObject2 = jSONObject.optJSONObject("features");
        if (optJSONObject2 != null && optJSONObject2.optBoolean("hostedPlayback")) {
            z8 = true;
        }
        c9438w0.f39852g.mo350c(Boolean.valueOf(z8));
        return c9384q04;
    }
}
