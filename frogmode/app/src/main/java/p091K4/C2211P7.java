package p091K4;

import android.content.Context;
import com.anilili.MiruroApp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p013B4.C0358t;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p449z7.C12470D;

/* renamed from: K4.P7 */
/* loaded from: classes.dex */
public final class C2211P7 {

    /* renamed from: a */
    public final C12470D f8037a;

    /* renamed from: b */
    public final C11862s f8038b;

    /* renamed from: c */
    public final C0358t f8039c;

    /* renamed from: d */
    public final Context f8040d;

    /* renamed from: e */
    public volatile LinkedHashMap f8041e;

    /* renamed from: f */
    public volatile LinkedHashMap f8042f;

    /* renamed from: g */
    public volatile LinkedHashMap f8043g;

    /* renamed from: h */
    public volatile C0911j f8044h;

    /* renamed from: i */
    public volatile C0911j f8045i;

    public C2211P7(MiruroApp miruroApp, C12470D c12470d, C11862s c11862s, C0358t c0358t) {
        this.f8037a = c12470d;
        this.f8038b = c11862s;
        this.f8039c = c0358t;
        this.f8040d = miruroApp.getApplicationContext();
        AbstractC7635F.m13243x(AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b)), null, null, new C2693y7(this, null), 3);
    }

    /* renamed from: a */
    public final Object m4373a(int i8, AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2001A7(i8, this, null), abstractC3097c);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4374b(AbstractC3097c abstractC3097c) {
        C2057E7 c2057e7;
        int i8;
        if (abstractC3097c instanceof C2057E7) {
            c2057e7 = (C2057E7) abstractC3097c;
            int i9 = c2057e7.f7476r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2057e7.f7476r = i9 - Integer.MIN_VALUE;
                Object obj = c2057e7.f7474p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2057e7.f7476r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j c0911j = this.f8044h;
                    if (c0911j != null) {
                        if (System.currentTimeMillis() - ((Number) c0911j.f3268m).longValue() >= 3600000) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            return c0911j.f3269n;
                        }
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C2085G7 c2085g7 = new C2085G7(this, null);
                    c2057e7.f7476r = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c2085g7, c2057e7);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Map m4498a = ((C2369b5) obj).m4498a();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : m4498a.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Integer m12394L0 = AbstractC7056w.m12394L0(str);
                    C0911j c0911j2 = m12394L0 != null ? new C0911j(new Integer(m12394L0.intValue()), AbstractC1147p.m2337w1(list)) : null;
                    if (c0911j2 != null) {
                        arrayList.add(c0911j2);
                    }
                }
                Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
                this.f8044h = new C0911j(new Long(System.currentTimeMillis()), m2232k0);
                return m2232k0;
            }
        }
        c2057e7 = new C2057E7(this, abstractC3097c);
        Object obj2 = c2057e7.f7474p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2057e7.f7476r;
        if (i8 != 0) {
        }
        Map m4498a2 = ((C2369b5) obj2).m4498a();
        ArrayList arrayList2 = new ArrayList();
        while (r10.hasNext()) {
        }
        Map m2232k02 = AbstractC1125G.m2232k0(arrayList2);
        this.f8044h = new C0911j(new Long(System.currentTimeMillis()), m2232k02);
        return m2232k02;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4375c(AbstractC3097c abstractC3097c) {
        C2099H7 c2099h7;
        int i8;
        if (abstractC3097c instanceof C2099H7) {
            c2099h7 = (C2099H7) abstractC3097c;
            int i9 = c2099h7.f7616r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2099h7.f7616r = i9 - Integer.MIN_VALUE;
                Object obj = c2099h7.f7614p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2099h7.f7616r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j c0911j = this.f8045i;
                    if (c0911j != null) {
                        if (System.currentTimeMillis() - ((Number) c0911j.f3268m).longValue() >= 43200000) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            return c0911j.f3269n;
                        }
                    }
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C2113I7 c2113i7 = new C2113I7(this, null);
                    c2099h7.f7616r = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c2113i7, c2099h7);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Map m4717a = ((C2496k6) obj).m4717a();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : m4717a.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    Integer m12394L0 = AbstractC7056w.m12394L0(str);
                    C0911j c0911j2 = m12394L0 != null ? new C0911j(new Integer(m12394L0.intValue()), str2) : null;
                    if (c0911j2 != null) {
                        arrayList.add(c0911j2);
                    }
                }
                Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
                this.f8045i = new C0911j(new Long(System.currentTimeMillis()), m2232k0);
                return m2232k0;
            }
        }
        c2099h7 = new C2099H7(this, abstractC3097c);
        Object obj2 = c2099h7.f7614p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2099h7.f7616r;
        if (i8 != 0) {
        }
        Map m4717a2 = ((C2496k6) obj2).m4717a();
        ArrayList arrayList2 = new ArrayList();
        while (r10.hasNext()) {
        }
        Map m2232k02 = AbstractC1125G.m2232k0(arrayList2);
        this.f8045i = new C0911j(new Long(System.currentTimeMillis()), m2232k02);
        return m2232k02;
    }

    /* renamed from: d */
    public final Map m4376d() {
        Integer m19051h;
        Integer m19051h2;
        Integer m19051h3;
        LinkedHashMap linkedHashMap = this.f8041e;
        if (linkedHashMap != null) {
            return linkedHashMap;
        }
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap2 = this.f8041e;
                if (linkedHashMap2 != null) {
                    return linkedHashMap2;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                try {
                    Context context = this.f8040d;
                    AbstractC5444k.m9027g(context, "context");
                    for (Map.Entry entry : ((C11869z) AbstractC6513v.m11402G(context, "id-map.json", new C2679x7(0, this))).f50184m.entrySet()) {
                        String str = (String) entry.getKey();
                        AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                        Integer m12394L0 = AbstractC7056w.m12394L0(str);
                        if (m12394L0 != null) {
                            C11869z m19053j = AbstractC11858o.m19053j(abstractC11857n);
                            AbstractC11857n abstractC11857n2 = (AbstractC11857n) m19053j.get("tmdb");
                            if (abstractC11857n2 != null && (m19051h3 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n2))) != null) {
                                int intValue = m19051h3.intValue();
                                AbstractC11857n abstractC11857n3 = (AbstractC11857n) m19053j.get("tmdb_type");
                                linkedHashMap4.put(m12394L0, new C2516lc(intValue, abstractC11857n3 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n3)) : null));
                            }
                            AbstractC11857n abstractC11857n4 = (AbstractC11857n) m19053j.get("tvdb");
                            if (abstractC11857n4 != null && (m19051h2 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n4))) != null) {
                                int intValue2 = m19051h2.intValue();
                                AbstractC11857n abstractC11857n5 = (AbstractC11857n) m19053j.get("tvdb_season");
                                linkedHashMap5.put(m12394L0, new C2090Gc(intValue2, abstractC11857n5 != null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n5)) : null));
                            }
                            AbstractC11857n abstractC11857n6 = (AbstractC11857n) m19053j.get("mal");
                            if (abstractC11857n6 != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n6))) != null) {
                                linkedHashMap3.put(m19051h, m12394L0);
                            }
                        }
                    }
                } catch (Exception e3) {
                    C3057n0.f11008a.m5419t("Failed to load id-map.json", e3);
                }
                this.f8041e = linkedHashMap3;
                this.f8042f = linkedHashMap4;
                this.f8043g = linkedHashMap5;
                return linkedHashMap3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final C2516lc m4377e(int i8) {
        LinkedHashMap linkedHashMap = this.f8042f;
        if (linkedHashMap == null) {
            m4376d();
            linkedHashMap = this.f8042f;
        }
        if (linkedHashMap != null) {
            return (C2516lc) linkedHashMap.get(Integer.valueOf(i8));
        }
        return null;
    }
}
