package p091K4;

import java.net.URI;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p005A4.C0163k;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1133b;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3906j3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5363j2;
import p193W4.C5371l2;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p259d7.AbstractC6904o;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p333m0.AbstractC10108l;
import p414v7.C11588d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p437y4.C12221l1;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.M7 */
/* loaded from: classes3.dex */
public final class C2169M7 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f7889q;

    /* renamed from: r */
    public final /* synthetic */ Object f7890r;

    /* renamed from: s */
    public final /* synthetic */ Object f7891s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2169M7(Object obj, Object obj2, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f7889q = i8;
        this.f7890r = obj;
        this.f7891s = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f7889q) {
            case 0:
                return new C2169M7((String) this.f7890r, (C2211P7) this.f7891s, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C2169M7((C5363j2) this.f7890r, (C5379n2) this.f7891s, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            default:
                return new C2169M7((C12221l1) this.f7890r, (Integer) this.f7891s, interfaceC2717d, 2).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C12476J m2010f;
        Object obj2;
        Object obj3;
        AbstractC11857n abstractC11857n;
        Boolean m19047d;
        AbstractC11857n abstractC11857n2;
        Integer m19051h;
        String str = "";
        Object obj4 = this.f7891s;
        Object obj5 = this.f7890r;
        switch (this.f7889q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                String m8448s = AbstractC5147m.m8448s(new StringBuilder("https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/schedule/"), (String) obj5, ".json");
                C12472F c12472f = new C12472F();
                c12472f.m19719i(m8448s);
                c12472f.m19715e("Accept", "application/json");
                C2211P7 c2211p7 = (C2211P7) obj4;
                m2010f = c2211p7.f8037a.m19710b(c12472f.m19712b()).m2010f();
                int i8 = m2010f.f52603p;
                try {
                    if (i8 == 404) {
                        obj2 = C1157z.f3959m;
                    } else {
                        if (!m2010f.m19739e()) {
                            throw new IllegalStateException(("Konoha HTTP " + i8).toString());
                        }
                        C11862s c11862s = c2211p7.f8038b;
                        C11588d m16108K = AbstractC10108l.m16108K(C2623t7.Companion.serializer());
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m != null) {
                            str = m19744m;
                        }
                        obj2 = (List) c11862s.m19038b(str, m16108K);
                    }
                    m2010f.close();
                    return obj2;
                } finally {
                }
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C5257D0 c5257d0 = C5257D0.f21180a;
                C5379n2 c5379n2 = (C5379n2) obj4;
                String encode = URLEncoder.encode(c5379n2.f21845b, "UTF-8");
                C5363j2 c5363j2 = (C5363j2) obj5;
                StringBuilder sb = new StringBuilder();
                String str2 = c5363j2.f21768c;
                sb.append(str2);
                sb.append("/?s=");
                sb.append(encode);
                sb.append("&post_type=wp-manga");
                Iterator it = AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(new C7047n("<a\\s+[^>]*href=[\"']([^\"']+)[\"'][^>]*>(.*?)</a>", EnumC7048o.f28391p), C5257D0.m8765m(sb.toString())), new C0163k(23, c5363j2, new URI(str2).getHost())), new C3906j3(29)).iterator();
                while (true) {
                    AbstractC1133b abstractC1133b = (AbstractC1133b) it;
                    if (abstractC1133b.hasNext()) {
                        obj3 = abstractC1133b.next();
                        C0911j c0911j = (C0911j) obj3;
                        C5257D0 c5257d02 = C5257D0.f21180a;
                        if (!C5257D0.m8772u((String) c0911j.f3268m, c5379n2.f21845b) && !C5257D0.m8772u((String) c0911j.f3268m, c5379n2.f21846c)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                C0911j c0911j2 = (C0911j) obj3;
                if (c0911j2 == null) {
                    return null;
                }
                String str3 = (String) c0911j2.f3269n;
                C5371l2 c5371l2 = C5371l2.f21793a;
                String str4 = c5363j2.f21766a;
                AbstractC5444k.m9028h(str4, "id");
                return new C5359i2(c5363j2.f21767b, str3, "custom-madara:".concat(str4));
            default:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                C6494c c6494c = ((C12221l1) obj5).f51591d;
                int intValue = ((Integer) obj4).intValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i9 = 1;
                while (true) {
                    if (i9 <= 15) {
                        if (i9 > 1) {
                            Thread.sleep(400L);
                        }
                        C12472F c12472f2 = new C12472F();
                        c12472f2.m19719i("https://api.jikan.moe/v4/anime/" + intValue + "/episodes?page=" + i9);
                        c12472f2.m19715e("Accept", "application/json");
                        m2010f = ((C12470D) c6494c.f26220m).m19710b(c12472f2.m19712b()).m2010f();
                        int i10 = m2010f.f52603p;
                        if (i10 == 404) {
                            m2010f.close();
                        } else {
                            try {
                                if (!m2010f.m19739e()) {
                                    throw new IllegalStateException(("Jikan HTTP " + i10).toString());
                                }
                                C11862s c11862s2 = (C11862s) c6494c.f26221n;
                                AbstractC12477K abstractC12477K2 = m2010f.f52606s;
                                String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                                if (m19744m2 == null) {
                                    m19744m2 = "";
                                }
                                C11869z m19053j = AbstractC11858o.m19053j(c11862s2.m19040d(m19744m2));
                                m2010f.close();
                                AbstractC11857n abstractC11857n3 = (AbstractC11857n) m19053j.get("data");
                                if (abstractC11857n3 != null) {
                                    Iterator it2 = AbstractC11858o.m19052i(abstractC11857n3).f50146m.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            C11869z m19053j2 = AbstractC11858o.m19053j((AbstractC11857n) it2.next());
                                            AbstractC11857n abstractC11857n4 = (AbstractC11857n) m19053j2.get("filler");
                                            if ((abstractC11857n4 != null ? AbstractC5444k.m9023c(AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n4)), Boolean.TRUE) : false) && (abstractC11857n2 = (AbstractC11857n) m19053j2.get("mal_id")) != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n2))) != null) {
                                                linkedHashSet.add(Integer.valueOf(m19051h.intValue()));
                                            }
                                        } else {
                                            AbstractC11857n abstractC11857n5 = (AbstractC11857n) m19053j.get("pagination");
                                            if (abstractC11857n5 != null && (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n5).get("has_next_page")) != null && (m19047d = AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n))) != null) {
                                                r12 = m19047d.booleanValue();
                                            }
                                            if (r12) {
                                                i9++;
                                            }
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                }
                return linkedHashSet;
        }
    }
}
