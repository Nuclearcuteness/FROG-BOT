package p091K4;

import android.os.SystemClock;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.ProviderData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: K4.b3 */
/* loaded from: classes3.dex */
public final class C2367b3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C2382c4 f8509A;

    /* renamed from: B */
    public final /* synthetic */ int f8510B;

    /* renamed from: C */
    public final /* synthetic */ Media f8511C;

    /* renamed from: D */
    public final /* synthetic */ ConcurrentHashMap f8512D;

    /* renamed from: E */
    public final /* synthetic */ ConcurrentHashMap f8513E;

    /* renamed from: F */
    public final /* synthetic */ Map f8514F;

    /* renamed from: G */
    public final /* synthetic */ boolean f8515G;

    /* renamed from: H */
    public final /* synthetic */ ConcurrentHashMap f8516H;

    /* renamed from: I */
    public final /* synthetic */ long f8517I;

    /* renamed from: J */
    public final /* synthetic */ long f8518J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5042c f8519K;

    /* renamed from: L */
    public final /* synthetic */ int f8520L;

    /* renamed from: q */
    public C2382c4 f8521q;

    /* renamed from: r */
    public Media f8522r;

    /* renamed from: s */
    public Collection f8523s;

    /* renamed from: t */
    public Iterator f8524t;

    /* renamed from: u */
    public String f8525u;

    /* renamed from: v */
    public int f8526v;

    /* renamed from: w */
    public /* synthetic */ Object f8527w;

    /* renamed from: x */
    public final /* synthetic */ List f8528x;

    /* renamed from: y */
    public final /* synthetic */ List f8529y;

    /* renamed from: z */
    public final /* synthetic */ Set f8530z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2367b3(List list, List list2, Set set, C2382c4 c2382c4, int i8, Media media, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, Map map, boolean z8, ConcurrentHashMap concurrentHashMap3, long j8, long j9, InterfaceC5042c interfaceC5042c, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8528x = list;
        this.f8529y = list2;
        this.f8530z = set;
        this.f8509A = c2382c4;
        this.f8510B = i8;
        this.f8511C = media;
        this.f8512D = concurrentHashMap;
        this.f8513E = concurrentHashMap2;
        this.f8514F = map;
        this.f8515G = z8;
        this.f8516H = concurrentHashMap3;
        this.f8517I = j8;
        this.f8518J = j9;
        this.f8519K = interfaceC5042c;
        this.f8520L = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2367b3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2367b3 c2367b3 = new C2367b3(this.f8528x, this.f8529y, this.f8530z, this.f8509A, this.f8510B, this.f8511C, this.f8512D, this.f8513E, this.f8514F, this.f8515G, this.f8516H, this.f8517I, this.f8518J, this.f8519K, this.f8520L, interfaceC2717d);
        c2367b3.f8527w = obj;
        return c2367b3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x018a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0102 -> B:23:0x0104). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        char c6;
        char c8;
        ConcurrentHashMap concurrentHashMap;
        Iterator it;
        Collection collection;
        Map map;
        C2382c4 c2382c4;
        Media media;
        Media media2;
        List list;
        EpisodesResult episodesResult;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ProviderData providerData;
        String status;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8526v;
        ConcurrentHashMap concurrentHashMap4 = this.f8513E;
        ConcurrentHashMap concurrentHashMap5 = this.f8516H;
        ConcurrentHashMap concurrentHashMap6 = this.f8512D;
        C2382c4 c2382c42 = this.f8509A;
        Media media3 = this.f8511C;
        List list2 = this.f8529y;
        if (i8 == 0) {
            c6 = 0;
            c8 = '\b';
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f8527w;
            List list3 = this.f8528x;
            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list3, 10));
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
            for (Object obj2 : list3) {
                ConcurrentHashMap concurrentHashMap7 = concurrentHashMap5;
                linkedHashMap.put(obj2, AbstractC7635F.m13224e(interfaceC7631D, null, EnumC7633E.f31446p, new C2353a3(this.f8515G, c2382c42, (String) obj2, this.f8510B, this.f8514F, this.f8518J, concurrentHashMap7, concurrentHashMap4, this.f8530z, this.f8519K, this.f8511C, this.f8520L, concurrentHashMap6, null), 1));
                concurrentHashMap5 = concurrentHashMap7;
            }
            concurrentHashMap = concurrentHashMap5;
            ArrayList arrayList = new ArrayList();
            it = list2.iterator();
            collection = arrayList;
            map = linkedHashMap;
            c2382c4 = c2382c42;
            media = media3;
            if (it.hasNext()) {
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            episodesResult = (EpisodesResult) this.f8527w;
            AbstractC4759u.m7881Y(obj);
            concurrentHashMap = concurrentHashMap5;
            media2 = media3;
            list = list2;
            c6 = 0;
            c8 = '\b';
            C3057n0 c3057n0 = C3057n0.f11008a;
            C0911j c0911j = new C0911j("anilistId", new Integer(this.f8510B));
            status = media2.getStatus();
            if (status == null) {
                status = "UNKNOWN";
            }
            C0911j c0911j2 = new C0911j("status", status);
            C0911j c0911j3 = new C0911j("asked", new Integer(list.size()));
            C0911j c0911j4 = new C0911j("answered", new Integer(episodesResult.getProviders().size()));
            C0911j c0911j5 = new C0911j("refresh", Boolean.valueOf(this.f8515G));
            Integer num = (Integer) concurrentHashMap.get("disk");
            C7047n c7047n = AbstractC2410e4.f8727a;
            C0911j c0911j6 = new C0911j("fromDisk", new Integer(num == null ? num.intValue() : 0));
            Integer num2 = (Integer) concurrentHashMap.get("seed");
            C0911j c0911j7 = new C0911j("fromSeed", new Integer(num2 == null ? num2.intValue() : 0));
            C0911j c0911j8 = new C0911j("fetched", new Integer(concurrentHashMap6.size()));
            C0911j c0911j9 = new C0911j("tookMs", new Long(SystemClock.elapsedRealtime() - this.f8517I));
            C0911j[] c0911jArr = new C0911j[9];
            c0911jArr[c6] = c0911j;
            c0911jArr[1] = c0911j2;
            c0911jArr[2] = c0911j3;
            c0911jArr[3] = c0911j4;
            c0911jArr[4] = c0911j5;
            c0911jArr[5] = c0911j6;
            c0911jArr[6] = c0911j7;
            c0911jArr[7] = c0911j8;
            c0911jArr[c8] = c0911j9;
            C3057n0.m5402f(c3057n0, "catalog", "catalog.summary", AbstractC1125G.m2226e0(c0911jArr), 8);
            return episodesResult;
        }
        String str = this.f8525u;
        it = this.f8524t;
        collection = this.f8523s;
        c6 = 0;
        media = this.f8522r;
        c8 = '\b';
        C2382c4 c2382c43 = this.f8521q;
        map = (Map) this.f8527w;
        AbstractC4759u.m7881Y(obj);
        Object mo13253A = obj;
        concurrentHashMap = concurrentHashMap5;
        C2328Y4 c2328y4 = (C2328Y4) mo13253A;
        if (c2328y4 == null) {
            concurrentHashMap2 = concurrentHashMap6;
            concurrentHashMap3 = concurrentHashMap4;
            providerData = new ProviderData(str, C2382c4.m4537a(c2382c43, str, media, "sub", c2328y4.f8404a), C2382c4.m4537a(c2382c43, str, media, "dub", c2328y4.f8405b));
        } else {
            concurrentHashMap2 = concurrentHashMap6;
            concurrentHashMap3 = concurrentHashMap4;
            providerData = null;
        }
        if (providerData != null) {
            collection.add(providerData);
        }
        c2382c4 = c2382c43;
        concurrentHashMap4 = concurrentHashMap3;
        concurrentHashMap6 = concurrentHashMap2;
        if (it.hasNext()) {
            String str2 = (String) it.next();
            InterfaceC7641I interfaceC7641I = (InterfaceC7641I) AbstractC1125G.m2222a0(str2, map);
            this.f8527w = map;
            this.f8521q = c2382c4;
            this.f8522r = media;
            this.f8523s = collection;
            this.f8524t = it;
            this.f8525u = str2;
            this.f8526v = 1;
            mo13253A = interfaceC7641I.mo13253A(this);
            if (mo13253A != enumC2975a) {
                c2382c43 = c2382c4;
                str = str2;
                C2328Y4 c2328y42 = (C2328Y4) mo13253A;
                if (c2328y42 == null) {
                }
                if (providerData != null) {
                }
                c2382c4 = c2382c43;
                concurrentHashMap4 = concurrentHashMap3;
                concurrentHashMap6 = concurrentHashMap2;
                if (it.hasNext()) {
                    Set set = this.f8530z;
                    AbstractC5444k.m9025e(set);
                    Set set2 = set;
                    EpisodesResult episodesResult2 = new EpisodesResult((List) collection, AbstractC1147p.m2323i1(set2));
                    List m2332r1 = AbstractC1147p.m2332r1(set2);
                    this.f8527w = episodesResult2;
                    this.f8521q = null;
                    this.f8522r = null;
                    this.f8523s = null;
                    this.f8524t = null;
                    this.f8525u = null;
                    this.f8526v = 2;
                    media2 = media3;
                    list = list2;
                    concurrentHashMap6 = concurrentHashMap6;
                    if (C2382c4.m4541d(c2382c42, this.f8510B, this.f8511C, concurrentHashMap6, concurrentHashMap4, this.f8514F, m2332r1, this) != enumC2975a) {
                        episodesResult = episodesResult2;
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        C0911j c0911j10 = new C0911j("anilistId", new Integer(this.f8510B));
                        status = media2.getStatus();
                        if (status == null) {
                        }
                        C0911j c0911j22 = new C0911j("status", status);
                        C0911j c0911j32 = new C0911j("asked", new Integer(list.size()));
                        C0911j c0911j42 = new C0911j("answered", new Integer(episodesResult.getProviders().size()));
                        C0911j c0911j52 = new C0911j("refresh", Boolean.valueOf(this.f8515G));
                        Integer num3 = (Integer) concurrentHashMap.get("disk");
                        C7047n c7047n2 = AbstractC2410e4.f8727a;
                        C0911j c0911j62 = new C0911j("fromDisk", new Integer(num3 == null ? num3.intValue() : 0));
                        Integer num22 = (Integer) concurrentHashMap.get("seed");
                        C0911j c0911j72 = new C0911j("fromSeed", new Integer(num22 == null ? num22.intValue() : 0));
                        C0911j c0911j82 = new C0911j("fetched", new Integer(concurrentHashMap6.size()));
                        C0911j c0911j92 = new C0911j("tookMs", new Long(SystemClock.elapsedRealtime() - this.f8517I));
                        C0911j[] c0911jArr2 = new C0911j[9];
                        c0911jArr2[c6] = c0911j10;
                        c0911jArr2[1] = c0911j22;
                        c0911jArr2[2] = c0911j32;
                        c0911jArr2[3] = c0911j42;
                        c0911jArr2[4] = c0911j52;
                        c0911jArr2[5] = c0911j62;
                        c0911jArr2[6] = c0911j72;
                        c0911jArr2[7] = c0911j82;
                        c0911jArr2[c8] = c0911j92;
                        C3057n0.m5402f(c3057n02, "catalog", "catalog.summary", AbstractC1125G.m2226e0(c0911jArr2), 8);
                        return episodesResult;
                    }
                }
            }
        }
        return enumC2975a;
    }
}
