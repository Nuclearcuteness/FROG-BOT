package p320k5;

import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0916o;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.g8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9296g8 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f39195m;

    /* renamed from: n */
    public final /* synthetic */ C9099L5 f39196n;

    public /* synthetic */ C9296g8(C9099L5 c9099l5, int i8) {
        this.f39195m = i8;
        this.f39196n = c9099l5;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb A[SYNTHETIC] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C12505z c12505z;
        SubtitleItem subtitleItem;
        C9099L5 c9099l5 = this.f39196n;
        int i8 = 0;
        switch (this.f39195m) {
            case 0:
                C12476J c12476j = (C12476J) obj;
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                InterfaceC3590l mo2384l = abstractC12477K != null ? abstractC12477K.mo2384l() : null;
                boolean m19739e = c12476j.m19739e();
                C1157z c1157z = C1157z.f3959m;
                if (!m19739e || mo2384l == null || mo2384l.mo6574j(524289L)) {
                    return c1157z;
                }
                JSONObject jSONObject = new JSONObject(mo2384l.mo6583v());
                String str = c9099l5.f38184b;
                C0916o c0916o = AbstractC9326j8.f39295a;
                AbstractC5444k.m9028h(str, "addonName");
                JSONArray optJSONArray = jSONObject.optJSONArray("subtitles");
                if (optJSONArray == null) {
                    return c1157z;
                }
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.mo2221a());
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("lang");
                        AbstractC5444k.m9027g(optString, "optString(...)");
                        String lowerCase = AbstractC7049p.m12333E1(optString).toString().toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        String m12389G0 = AbstractC7056w.m12389G0(lowerCase, '_', '-');
                        if (AbstractC1130L.m2244W("en", "eng", "english").contains(AbstractC7049p.m12376y1('-', m12389G0, m12389G0))) {
                            String optString2 = optJSONObject.optString("url");
                            AbstractC5444k.m9027g(optString2, "optString(...)");
                            try {
                                C12504y c12504y = new C12504y();
                                c12504y.m19782i(null, optString2);
                                c12505z = c12504y.m19777d();
                            } catch (IllegalArgumentException unused) {
                                c12505z = null;
                            }
                            if (c12505z != null) {
                                if (!AbstractC9053G4.m15183n(c12505z) || c12505z.f52733b.length() != 0 || c12505z.f52734c.length() != 0) {
                                    c12505z = null;
                                }
                                if (c12505z != null) {
                                    String optString3 = optJSONObject.optString("label");
                                    AbstractC5444k.m9027g(optString3, "optString(...)");
                                    String m12332D1 = AbstractC7049p.m12332D1(80, AbstractC7049p.m12333E1(optString3).toString());
                                    if (m12332D1.length() <= 0) {
                                        m12332D1 = null;
                                    }
                                    subtitleItem = new SubtitleItem(c12505z.f52740i, AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new String[]{"English", m12332D1, str})), " · ", null, null, 0, null, null, 62), "en", (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
                                    if (subtitleItem == null) {
                                        arrayList.add(subtitleItem);
                                    }
                                }
                            }
                        }
                    }
                    subtitleItem = null;
                    if (subtitleItem == null) {
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    if (hashSet.add(((SubtitleItem) obj2).getUrl())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C9117N5 c9117n5 = C9117N5.f38291a;
                String str2 = c9099l5.f38183a;
                AbstractC5444k.m9028h(str2, "id");
                C9099L5 m15258b = C9117N5.m15258b(str2);
                if (m15258b != null) {
                    C9099L5 c9099l52 = (m15258b.m15227a() || m15258b.f38191i) ? m15258b : null;
                    if (c9099l52 != null) {
                        if (!booleanValue && c9099l52.m15227a()) {
                            EnumC9062H4 enumC9062H4 = c9099l52.f38187e;
                            List<EnumC9062H4> m7871M = enumC9062H4 != null ? AbstractC4759u.m7871M(enumC9062H4) : AbstractC1148q.m2345h0(EnumC9062H4.f37939t, EnumC9062H4.f37940u);
                            if (!(m7871M instanceof Collection) || !m7871M.isEmpty()) {
                                for (EnumC9062H4 enumC9062H42 : m7871M) {
                                    C9117N5 c9117n52 = C9117N5.f38291a;
                                    ArrayList m15260d = C9117N5.m15260d(enumC9062H42);
                                    if (!m15260d.isEmpty()) {
                                        int size2 = m15260d.size();
                                        int i9 = 0;
                                        while (i9 < size2) {
                                            Object obj3 = m15260d.get(i9);
                                            i9++;
                                            if (!AbstractC5444k.m9023c(((C9099L5) obj3).f38183a, str2)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Set set = C9117N5.f38299i;
                        C9117N5.f38299i = booleanValue ? AbstractC1130L.m2240S(set, str2) : AbstractC1130L.m2243V(set, str2);
                        C9117N5.m15263h();
                    }
                }
                return C0900B.f3255a;
        }
    }
}
