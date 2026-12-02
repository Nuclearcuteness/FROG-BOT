package p091K4;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p109M4.C3057n0;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p437y4.EnumC12147K1;

/* renamed from: K4.f4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2424f4 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f8783m;

    public /* synthetic */ C2424f4(int i8) {
        this.f8783m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f8783m) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                AbstractC5444k.m9028h(str, "network");
                AbstractC5444k.m9028h(str2, "host");
                AbstractC5444k.m9028h(str3, "reason");
                C3057n0.m5402f(C3057n0.f11008a, "dns", "dns.auto.engaged", AbstractC1125G.m2226e0(new C0911j("network", str), new C0911j("host", str2), new C0911j("reason", str3)), 8);
                C2466i4 c2466i4 = C2466i4.f8928b;
                SharedPreferences sharedPreferences = C2466i4.f8934h;
                if (sharedPreferences != null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    C2494k4 c2494k4 = (C2494k4) C2466i4.f8936j.getValue();
                    c2494k4.getClass();
                    HashMap hashMap = new HashMap(c2494k4.f9015h);
                    ArrayList arrayList = new ArrayList(hashMap.size());
                    for (Map.Entry entry : hashMap.entrySet()) {
                        arrayList.add(((String) entry.getKey()) + "@" + ((Number) entry.getValue()).longValue());
                    }
                    edit.putStringSet("engaged_networks", AbstractC1147p.m2337w1(arrayList)).apply();
                }
                return C0900B.f3255a;
            case 1:
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj;
                InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj2;
                C6446a c6446a = (C6446a) obj3;
                AbstractC5444k.m9028h(interfaceC0999L, "$this$layout");
                AbstractC5444k.m9028h(interfaceC0996I, "measurable");
                int mo611N = interfaceC0999L.mo611N(32);
                int m11061h = C6446a.m11061h(c6446a.f25979a) + mo611N;
                long j8 = c6446a.f25979a;
                AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(c6446a.f25979a, C6446a.m11061h(j8) + mo611N, m11061h, 0, 0, 12));
                return interfaceC0999L.mo1534l0(C6446a.m11061h(j8), mo2100d.f3639n, C1119A.f3913m, new C2172Ma(mo2100d, mo611N, 6));
            default:
                ((Long) obj3).longValue();
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                AbstractC5444k.m9028h((EnumC12147K1) obj2, "<unused var>");
                return C0900B.f3255a;
        }
    }
}
