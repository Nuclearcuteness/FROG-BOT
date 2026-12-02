package p091K4;

import com.anilili.MiruroApp;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.InputStream;
import java.util.Map;
import p013B4.C0358t;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p059G6.C1329g;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p159S4.AbstractC4069E1;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p304j$.util.DesugarCollections;
import p349o.AbstractC10303E;
import p414v7.C11589d0;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.L4 */
/* loaded from: classes.dex */
public final class C2152L4 {

    /* renamed from: a */
    public final MiruroApp f7804a;

    /* renamed from: b */
    public final C0358t f7805b;

    /* renamed from: c */
    public final C11862s f7806c;

    /* renamed from: d */
    public final Map f7807d;

    /* renamed from: e */
    public volatile Map f7808e;

    public C2152L4(MiruroApp miruroApp, C0358t c0358t, C11862s c11862s) {
        this.f7804a = miruroApp;
        this.f7805b = c0358t;
        this.f7806c = c11862s;
        Map synchronizedMap = DesugarCollections.synchronizedMap(new C2110I4(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, 0.75f, true, 0));
        AbstractC5444k.m9027g(synchronizedMap, "synchronizedMap(...)");
        this.f7807d = synchronizedMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(2:10|11)(2:20|21))(3:22|(2:24|(2:26|(1:28)))|17)|12|13|14|(1:16)|17))|31|6|7|(0)(0)|12|13|14|(0)|17) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        r8 = p174U3.AbstractC4759u.m7903z(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4292a(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C2124J4 c2124j4;
        int i9;
        Throwable m1988a;
        if (abstractC3097c instanceof C2124J4) {
            c2124j4 = (C2124J4) abstractC3097c;
            int i10 = c2124j4.f7704t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2124j4.f7704t = i10 - Integer.MIN_VALUE;
                Object obj = c2124j4.f7702r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2124j4.f7704t;
                C0900B c0900b = C0900B.f3255a;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!AbstractC7049p.m12354c1(str2)) {
                        String m7231q = AbstractC4069E1.m7231q(str, i8, ":");
                        if (!AbstractC5444k.m9023c(this.f7807d.put(m7231q, str2), str2)) {
                            C0358t c0358t = this.f7805b;
                            Map m2225d0 = AbstractC1125G.m2225d0(new C0911j("slug:v1:" + m7231q, this.f7806c.m19039c(C11589d0.f49223a, str2)));
                            c2124j4.f7700p = str;
                            c2124j4.f7701q = i8;
                            c2124j4.f7704t = 1;
                            if (c0358t.m859i(m2225d0, 5184000000L, c2124j4) == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                    }
                    return c0900b;
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = c2124j4.f7701q;
                str = c2124j4.f7700p;
                AbstractC4759u.m7881Y(obj);
                C3057n0.m5402f(C3057n0.f11008a, "catalog", "catalog.identity.stored", AbstractC1125G.m2226e0(new C0911j("provider", str), new C0911j("anilistId", new Integer(i8))), 8);
                Object m7903z = c0900b;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("Catalogue identity not stored provider=" + str, m1988a);
                }
                return c0900b;
            }
        }
        c2124j4 = new C2124J4(this, abstractC3097c);
        Object obj2 = c2124j4.f7702r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2124j4.f7704t;
        C0900B c0900b2 = C0900B.f3255a;
        if (i9 != 0) {
        }
        C3057n0.m5402f(C3057n0.f11008a, "catalog", "catalog.identity.stored", AbstractC1125G.m2226e0(new C0911j("provider", str), new C0911j("anilistId", new Integer(i8))), 8);
        Object m7903z2 = c0900b2;
        m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
        }
        return c0900b2;
    }

    /* renamed from: b */
    public final C0911j m4293b(int i8, String str) {
        Object m7903z;
        Integer m19051h;
        Integer m19051h2;
        AbstractC5444k.m9028h(str, "provider");
        Map map = this.f7808e;
        if (map == null) {
            try {
                InputStream open = this.f7804a.getAssets().open("catalog-seed.json");
                try {
                    C11862s c11862s = this.f7806c;
                    AbstractC5444k.m9025e(open);
                    C11869z m19053j = AbstractC11858o.m19053j(c11862s.m19040d(AbstractC7056w.m12397z0(AbstractC5852a.m9651N(open))));
                    C1329g c1329g = new C1329g();
                    AbstractC11857n abstractC11857n = (AbstractC11857n) m19053j.get("availability");
                    if (abstractC11857n != null) {
                        for (Map.Entry entry : AbstractC11858o.m19053j(abstractC11857n).f50184m.entrySet()) {
                            String str2 = (String) entry.getKey();
                            AbstractC11857n abstractC11857n2 = (AbstractC11857n) entry.getValue();
                            C11869z c11869z = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
                            if (c11869z != null) {
                                for (Map.Entry entry2 : c11869z.f50184m.entrySet()) {
                                    String str3 = (String) entry2.getKey();
                                    AbstractC11857n abstractC11857n3 = (AbstractC11857n) entry2.getValue();
                                    C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                                    if (c11869z2 != null) {
                                        AbstractC11857n abstractC11857n4 = (AbstractC11857n) c11869z2.get("s");
                                        int i9 = 0;
                                        int intValue = (abstractC11857n4 == null || (m19051h2 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n4))) == null) ? 0 : m19051h2.intValue();
                                        AbstractC11857n abstractC11857n5 = (AbstractC11857n) c11869z2.get("d");
                                        if (abstractC11857n5 != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n5))) != null) {
                                            i9 = m19051h.intValue();
                                        }
                                        if (intValue > 0 || i9 > 0) {
                                            c1329g.put(str3 + ":" + str2, new C0911j(Integer.valueOf(intValue), Integer.valueOf(i9)));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    m7903z = c1329g.m2804c();
                    open.close();
                } finally {
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Catalogue availability seed unreadable", m1988a);
            }
            Object obj = C1119A.f3913m;
            if (m7903z instanceof C0913l) {
                m7903z = obj;
            }
            map = (Map) m7903z;
            AbstractC10303E.m16439C("Catalogue availability seed loaded entries=", map.size(), C3057n0.f11008a);
            this.f7808e = map;
        }
        C0911j c0911j = (C0911j) map.get(str + ":" + i8);
        if (c0911j != null) {
            return new C0911j(AbstractC1147p.m2337w1(new C6434f(1, ((Number) c0911j.f3268m).intValue(), 1)), AbstractC1147p.m2337w1(new C6434f(1, ((Number) c0911j.f3269n).intValue(), 1)));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4294c(int i8, AbstractC3097c abstractC3097c, String str) {
        C2138K4 c2138k4;
        int i9;
        String str2;
        String str3;
        if (abstractC3097c instanceof C2138K4) {
            c2138k4 = (C2138K4) abstractC3097c;
            int i10 = c2138k4.f7744t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2138k4.f7744t = i10 - Integer.MIN_VALUE;
                Object obj = c2138k4.f7742r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2138k4.f7744t;
                Map map = this.f7807d;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    str2 = str + ":" + i8;
                    String str4 = (String) map.get(str2);
                    if (str4 != null) {
                        return str4;
                    }
                    String m8427F = AbstractC5147m.m8427F("slug:v1:", str2);
                    C11589d0 c11589d0 = C11589d0.f49223a;
                    c2138k4.f7740p = str;
                    c2138k4.f7741q = str2;
                    c2138k4.f7744t = 1;
                    obj = this.f7805b.m856e(m8427F, c11589d0, c2138k4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c2138k4.f7741q;
                    str = c2138k4.f7740p;
                    AbstractC4759u.m7881Y(obj);
                }
                str3 = (String) obj;
                if (str3 != null) {
                    return null;
                }
                map.put(str2, str3);
                C3057n0.m5402f(C3057n0.f11008a, "catalog", "catalog.identity.hit", AbstractC1125G.m2226e0(new C0911j("provider", str), new C0911j("tier", "disk")), 8);
                return str3;
            }
        }
        c2138k4 = new C2138K4(this, abstractC3097c);
        Object obj2 = c2138k4.f7742r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2138k4.f7744t;
        Map map2 = this.f7807d;
        if (i9 != 0) {
        }
        str3 = (String) obj2;
        if (str3 != null) {
        }
    }
}
