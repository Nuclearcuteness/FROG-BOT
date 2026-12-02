package p320k5;

import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.V5 */
/* loaded from: classes3.dex */
public final class C9188V5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f38700q;

    /* renamed from: r */
    public String f38701r;

    /* renamed from: s */
    public int f38702s;

    /* renamed from: t */
    public /* synthetic */ Object f38703t;

    /* renamed from: u */
    public final /* synthetic */ C9263d5 f38704u;

    /* renamed from: v */
    public final /* synthetic */ C12470D f38705v;

    /* renamed from: w */
    public final /* synthetic */ Set f38706w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9188V5(C9263d5 c9263d5, C12470D c12470d, Set set, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38704u = c9263d5;
        this.f38705v = c12470d;
        this.f38706w = set;
    }

    /* renamed from: s */
    public static final Object m15329s(String str, C12470D c12470d, C12505z c12505z, AbstractC3103i abstractC3103i) {
        C12472F c12472f = new C12472F();
        c12472f.f52579a = c12505z;
        c12472f.m19715e("User-Agent", "FrogMode/1.0 (Android)");
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19715e("Referer", str + "/");
        return AbstractC9053G4.m15176g(c12470d, c12472f.m19712b(), new C9124O3(13), abstractC3103i);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9188V5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9188V5 c9188v5 = new C9188V5(this.f38704u, this.f38705v, this.f38706w, interfaceC2717d);
        c9188v5.f38703t = obj;
        return c9188v5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0086, code lost:
    
        if (r10 == r2) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0180 A[LOOP:0: B:7:0x017e->B:8:0x0180, LOOP_END] */
    /* JADX WARN: Type inference failed for: r11v1, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C12505z c12505z;
        String str;
        Object m15329s;
        String str2;
        Object m13225f;
        Collection collection;
        ArrayList arrayList;
        int size;
        int i8;
        int size2;
        int i9;
        ArrayList arrayList2;
        int size3;
        int i10;
        StreamItem copy;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f38702s;
        C9263d5 c9263d5 = this.f38704u;
        if (i11 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f38703t;
            String str3 = c9263d5.f39044c;
            AbstractC5444k.m9028h(str3, "<this>");
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, str3);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            str = c12505z.f52732a + "://" + c12505z.f52735d;
            this.f38703t = interfaceC7631D;
            this.f38700q = c12505z;
            this.f38701r = str;
            this.f38702s = 1;
            m15329s = m15329s(str, this.f38705v, c12505z, this);
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (Collection) this.f38700q;
                String str4 = (String) this.f38703t;
                AbstractC4759u.m7881Y(obj);
                str2 = str4;
                m13225f = obj;
                ArrayList m2317c1 = AbstractC1147p.m2317c1(collection, AbstractC1147p.m2297I0((Iterable) m13225f));
                ArrayList arrayList3 = new ArrayList();
                size = m2317c1.size();
                int i12 = 0;
                i8 = 0;
                while (i8 < size) {
                    Object obj2 = m2317c1.get(i8);
                    i8++;
                    C9215Y5 c9215y5 = C9215Y5.f38841a;
                    AbstractC1154w.m2361v0(arrayList3, C9215Y5.m15378p((JSONObject) obj2, str2, str2 + "/"));
                }
                ArrayList arrayList4 = new ArrayList();
                size2 = arrayList3.size();
                i9 = 0;
                while (i9 < size2) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (!this.f38706w.contains(((StreamItem) obj3).getUrl())) {
                        arrayList4.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                arrayList2 = new ArrayList();
                size3 = arrayList4.size();
                i10 = 0;
                while (i10 < size3) {
                    Object obj4 = arrayList4.get(i10);
                    i10++;
                    if (hashSet.add(((StreamItem) obj4).getUrl())) {
                        arrayList2.add(obj4);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    throw new IllegalStateException("No direct video was published for this title");
                }
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size4 = arrayList2.size();
                int i13 = 0;
                int i14 = 0;
                while (i14 < size4) {
                    Object obj5 = arrayList2.get(i14);
                    i14++;
                    int i15 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    copy = r18.copy((r32 & 1) != 0 ? r18.url : null, (r32 & 2) != 0 ? r18.type : null, (r32 & 4) != 0 ? r18.quality : null, (r32 & 8) != 0 ? r18.audio : null, (r32 & 16) != 0 ? r18.referer : null, (r32 & 32) != 0 ? r18.isActive : i13 == 0, (r32 & 64) != 0 ? r18.width : null, (r32 & 128) != 0 ? r18.height : null, (r32 & 256) != 0 ? r18.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r18.headers : null, (r32 & 1024) != 0 ? r18.avoidCronet : false, (r32 & 2048) != 0 ? r18.clipStartMs : 0L, (r32 & 4096) != 0 ? r18.clipEndMs : null, (r32 & 8192) != 0 ? ((StreamItem) obj5).verifiedFile : null);
                    arrayList5.add(copy);
                    i13 = i15;
                }
                C9215Y5 c9215y52 = C9215Y5.f38841a;
                ArrayList arrayList6 = new ArrayList();
                int size5 = m2317c1.size();
                int i16 = 0;
                while (i16 < size5) {
                    Object obj6 = m2317c1.get(i16);
                    i16++;
                    AbstractC1154w.m2361v0(arrayList6, C9215Y5.m15379q((JSONObject) obj6));
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList7 = new ArrayList();
                int size6 = arrayList6.size();
                while (i12 < size6) {
                    Object obj7 = arrayList6.get(i12);
                    i12++;
                    if (hashSet2.add(((SubtitleItem) obj7).getUrl())) {
                        arrayList7.add(obj7);
                    }
                }
                return new C9144Q5(c9263d5, arrayList5, arrayList7, 8);
            }
            str = this.f38701r;
            c12505z = (C12505z) this.f38700q;
            interfaceC7631D = (InterfaceC7631D) this.f38703t;
            AbstractC4759u.m7881Y(obj);
            m15329s = obj;
        }
        str2 = str;
        C12505z c12505z2 = c12505z;
        JSONObject jSONObject = (JSONObject) m15329s;
        JSONObject optJSONObject = jSONObject.optJSONObject("stream");
        if (optJSONObject == null) {
            optJSONObject = jSONObject;
        }
        boolean m9023c = AbstractC5444k.m9023c(c9263d5.f39042a, "willow");
        ?? r11 = C1157z.f3959m;
        if (m9023c) {
            JSONObject optJSONObject2 = jSONObject.optJSONObject("source");
            String optString = optJSONObject2 != null ? optJSONObject2.optString("id") : null;
            JSONArray optJSONArray = jSONObject.optJSONArray("sources");
            if (optJSONArray != null) {
                C9215Y5 c9215y53 = C9215Y5.f38841a;
                arrayList = C9215Y5.m15374k(optJSONArray);
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                r11 = arrayList;
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it = ((Iterable) r11).iterator();
            while (it.hasNext()) {
                Object opt = ((JSONObject) it.next()).opt("id");
                String str5 = opt instanceof String ? (String) opt : null;
                if (str5 == null || AbstractC7049p.m12354c1(str5)) {
                    str5 = null;
                }
                if (str5 != null) {
                    arrayList8.add(str5);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList8);
            r11 = new ArrayList();
            for (Object obj8 : m2295G0) {
                if (!AbstractC5444k.m9023c((String) obj8, optString)) {
                    r11.add(obj8);
                }
            }
        }
        List m7871M = AbstractC4759u.m7871M(optJSONObject);
        Iterable iterable = (Iterable) r11;
        ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList9.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9179U5(c12505z2, (String) it2.next(), str2, this.f38705v, null), 3));
        }
        this.f38703t = str2;
        this.f38700q = m7871M;
        this.f38701r = null;
        this.f38702s = 2;
        m13225f = AbstractC7635F.m13225f(arrayList9, this);
        if (m13225f != enumC2975a) {
            collection = m7871M;
            ArrayList m2317c12 = AbstractC1147p.m2317c1(collection, AbstractC1147p.m2297I0((Iterable) m13225f));
            ArrayList arrayList32 = new ArrayList();
            size = m2317c12.size();
            int i122 = 0;
            i8 = 0;
            while (i8 < size) {
            }
            ArrayList arrayList42 = new ArrayList();
            size2 = arrayList32.size();
            i9 = 0;
            while (i9 < size2) {
            }
            HashSet hashSet3 = new HashSet();
            arrayList2 = new ArrayList();
            size3 = arrayList42.size();
            i10 = 0;
            while (i10 < size3) {
            }
            if (!arrayList2.isEmpty()) {
            }
        }
        return enumC2975a;
    }
}
