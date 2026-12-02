package p091K4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p304j$.util.Map;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12487h;

/* renamed from: K4.j7 */
/* loaded from: classes3.dex */
public final class C2483j7 {

    /* renamed from: h */
    public static final List f8979h = AbstractC1148q.m2345h0("iBusCdh5-L1Q-2-AYohA6BM-PxazVhRtbb1azsHV524", "bbytX_j6mSa4UXcPXhkghKSpm3fonM2n9hQI9nNKdoQ", "yQarz-Kjvnw1idAFFvuT-XOtNrfGcJx-fqU0k3jEifI");

    /* renamed from: a */
    public final C12470D f8980a;

    /* renamed from: b */
    public final C11862s f8981b;

    /* renamed from: c */
    public final C10207e f8982c;

    /* renamed from: d */
    public final String f8983d;

    /* renamed from: e */
    public final C2525m7 f8984e;

    /* renamed from: f */
    public final AtomicBoolean f8985f;

    /* renamed from: g */
    public final AtomicBoolean f8986g;

    public C2483j7(C12470D c12470d, C11862s c11862s, C10207e c10207e) {
        List list = f8979h;
        AbstractC5444k.m9028h(list, "tokens");
        this.f8980a = c12470d;
        this.f8981b = c11862s;
        this.f8982c = c10207e;
        this.f8983d = "https://huggingface.co/HF_USER/HF_REPO/resolve/main/latest/kartoons-tokens.json";
        this.f8984e = new C2525m7(list);
        this.f8985f = new AtomicBoolean(false);
        this.f8986g = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public final void m4709a(String str) {
        C3057n0.m5402f(C3057n0.f11008a, "provider", "kartoons.token.failed", AbstractC10303E.m16471y("token", AbstractC7049p.m12332D1(4, str).concat("…")), 8);
        C2525m7 c2525m7 = this.f8984e;
        synchronized (c2525m7) {
            C2511l7 c2511l7 = (C2511l7) c2525m7.f9115b.get(str);
            if (c2511l7 == null) {
                return;
            }
            c2511l7.f9067a++;
            c2511l7.f9068b = ((Number) c2525m7.f9114a.mo15a()).longValue() + ((Number) C2525m7.f9113d.get(AbstractC3487a.m6301E(c2511l7.f9067a - 1, 0, r4.size() - 1))).longValue();
            if (AbstractC5444k.m9023c(c2525m7.f9116c, str)) {
                c2525m7.f9116c = null;
            }
        }
    }

    /* renamed from: b */
    public final void m4710b(boolean z8) {
        Object m7903z;
        try {
            C12472F c12472f = new C12472F();
            c12472f.m19719i(this.f8983d);
            c12472f.m19715e("Accept", "application/json");
            c12472f.m19713c(C12487h.f52655n);
            C12476J m2010f = this.f8980a.m19710b(c12472f.m19712b()).m2010f();
            try {
                if (m2010f.m19739e()) {
                    C7047n c7047n = AbstractC2317X6.f8381a;
                    C11862s c11862s = this.f8981b;
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    m7903z = AbstractC2317X6.m4463i(m19744m, c11862s);
                    m2010f.close();
                } else {
                    m2010f.close();
                    m7903z = null;
                }
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Kartoons token mirror fetch failed", m1988a);
        }
        List list = (List) (m7903z instanceof C0913l ? null : m7903z);
        if (list == null) {
            list = C1157z.f3959m;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            C2525m7 c2525m7 = this.f8984e;
            synchronized (c2525m7) {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (!AbstractC7049p.m12354c1((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        Map.EL.putIfAbsent(c2525m7.f9115b, (String) obj2, new C2511l7());
                    }
                } finally {
                }
            }
        }
        C3057n0.m5402f(C3057n0.f11008a, "provider", "kartoons.tokens.refreshed", AbstractC1125G.m2226e0(new C0911j("fetched", Integer.valueOf(list.size())), new C0911j("forced", Boolean.valueOf(z8))), 8);
    }
}
