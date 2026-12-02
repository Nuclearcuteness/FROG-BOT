package p091K4;

import com.anilili.data.model.AppNotification;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.K0 */
/* loaded from: classes3.dex */
public final class C2134K0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7722q;

    /* renamed from: r */
    public ArrayList f7723r;

    /* renamed from: s */
    public int f7724s;

    /* renamed from: t */
    public final /* synthetic */ C2379c1 f7725t;

    /* renamed from: u */
    public final /* synthetic */ boolean f7726u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2134K0(C2379c1 c2379c1, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7725t = c2379c1;
        this.f7726u = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2134K0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2134K0(this.f7725t, this.f7726u, interfaceC2717d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0276, code lost:
    
        if (r10.equals("MediaMergeNotification") == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x028a, code lost:
    
        r1 = "MEDIA UPDATE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0287, code lost:
    
        if (r10.equals("MediaDataChangeNotification") == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0228, code lost:
    
        if (r10.equals("MediaMergeNotification") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x023b, code lost:
    
        r18 = com.anilili.data.model.AppNotification.Kind.MEDIA;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x022f, code lost:
    
        if (r10.equals("RelatedMediaAdditionNotification") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0236, code lost:
    
        if (r10.equals("MediaDataChangeNotification") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0042, code lost:
    
        if (r3 == r2) goto L224;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0248  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m4516k;
        int intValue;
        ArrayList arrayList;
        int i8;
        ArrayList arrayList2;
        EnumC2975a enumC2975a;
        Iterator it;
        int i9;
        AppNotification appNotification;
        String m19048e;
        AbstractC11857n abstractC11857n;
        Integer m19051h;
        String str;
        AbstractC11857n abstractC11857n2;
        String m19048e2;
        AppNotification.Kind kind;
        AppNotification.Kind kind2;
        String str2;
        String str3;
        C11869z c11869z;
        C11869z c11869z2;
        String str4;
        AbstractC11857n abstractC11857n3;
        String m19048e3;
        AbstractC11857n abstractC11857n4;
        AbstractC11857n abstractC11857n5;
        AbstractC11857n abstractC11857n6;
        AbstractC11857n abstractC11857n7;
        String m19048e4;
        Long m12395M0;
        AbstractC11857n abstractC11857n8;
        AbstractC11857n abstractC11857n9;
        AbstractC11857n abstractC11857n10;
        Integer m19051h2;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i10 = this.f7724s;
        C2379c1 c2379c1 = this.f7725t;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m12378t0 = AbstractC7050q.m12378t0("\n                query {\n                  Viewer { unreadNotificationCount }\n                  Page(page: 1, perPage: 50) {\n                    notifications(resetNotificationCount: false) {\n                      __typename\n                      ... on AiringNotification { id createdAt episode media { id title { romaji english userPreferred } coverImage { large } bannerImage } }\n                      ... on RelatedMediaAdditionNotification { id createdAt context media { id title { romaji english userPreferred } coverImage { large } bannerImage } }\n                      ... on MediaDataChangeNotification { id createdAt context media { id title { romaji english userPreferred } coverImage { large } bannerImage } }\n                      ... on MediaMergeNotification { id createdAt reason media { id title { romaji english userPreferred } coverImage { large } bannerImage } }\n                      ... on FollowingNotification { id createdAt context user { id name avatar { large } } }\n                      ... on ActivityMessageNotification { id createdAt context user { id name avatar { large } } }\n                      ... on ActivityMentionNotification { id createdAt context user { id name avatar { large } } }\n                      ... on ActivityReplyNotification { id createdAt context user { id name avatar { large } } }\n                      ... on ActivityLikeNotification { id createdAt context user { id name avatar { large } } }\n                      ... on ActivityReplyLikeNotification { id createdAt context user { id name avatar { large } } }\n                    }\n                  }\n                }\n            ");
            C11869z c11869z3 = new C11869z(new LinkedHashMap());
            this.f7724s = 1;
            Set set = C2379c1.f8572o;
            m4516k = c2379c1.m4516k(m12378t0, c11869z3, true, this);
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = this.f7722q;
                arrayList2 = this.f7723r;
                AbstractC4759u.m7881Y(obj);
                intValue = i8;
                arrayList = arrayList2;
                return new C0911j(arrayList, new Integer(intValue));
            }
            AbstractC4759u.m7881Y(obj);
            m4516k = obj;
        }
        AbstractC11857n abstractC11857n11 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) m4516k)).get("data");
        C11869z m19053j = abstractC11857n11 != null ? AbstractC11858o.m19053j(abstractC11857n11) : null;
        intValue = (m19053j == null || (abstractC11857n9 = (AbstractC11857n) m19053j.get("Viewer")) == null || (abstractC11857n10 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n9).get("unreadNotificationCount")) == null || (m19051h2 = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n10))) == null) ? 0 : m19051h2.intValue();
        AbstractC11857n abstractC11857n12 = (m19053j == null || (abstractC11857n8 = (AbstractC11857n) m19053j.get("Page")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n8).get("notifications");
        Iterable iterable = abstractC11857n12 instanceof C11849f ? (C11849f) abstractC11857n12 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        arrayList = new ArrayList();
        Iterator it2 = iterable.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            AbstractC11857n abstractC11857n13 = (AbstractC11857n) next;
            C11869z c11869z4 = abstractC11857n13 instanceof C11869z ? (C11869z) abstractC11857n13 : null;
            if (c11869z4 == null) {
                enumC2975a = enumC2975a2;
                it = it2;
                i9 = i12;
                appNotification = null;
            } else {
                boolean z8 = i11 < intValue;
                AbstractC11857n abstractC11857n14 = (AbstractC11857n) c11869z4.get("__typename");
                if (abstractC11857n14 == null || (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n14))) == null || (abstractC11857n = (AbstractC11857n) c11869z4.get("id")) == null || (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n))) == null) {
                    enumC2975a = enumC2975a2;
                    it = it2;
                    i9 = i12;
                    appNotification = null;
                } else {
                    int intValue2 = m19051h.intValue();
                    AbstractC11857n abstractC11857n15 = (AbstractC11857n) c11869z4.get("createdAt");
                    long longValue = (abstractC11857n15 == null || (m19048e4 = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n15))) == null || (m12395M0 = AbstractC7056w.m12395M0(m19048e4)) == null) ? 0L : m12395M0.longValue();
                    Object obj2 = c11869z4.get("media");
                    C11869z c11869z5 = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                    Object obj3 = c11869z4.get("user");
                    C11869z c11869z6 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                    AbstractC11857n abstractC11857n16 = c11869z5 != null ? (AbstractC11857n) c11869z5.get("title") : null;
                    C11869z c11869z7 = abstractC11857n16 instanceof C11869z ? (C11869z) abstractC11857n16 : null;
                    if (c11869z7 != null) {
                        AbstractC11857n abstractC11857n17 = (AbstractC11857n) c11869z7.get("english");
                        if (abstractC11857n17 == null || (str = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n17))) == null) {
                            AbstractC11857n abstractC11857n18 = (AbstractC11857n) c11869z7.get("userPreferred");
                            str = abstractC11857n18 != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n18)) : null;
                            if (str == null) {
                                AbstractC11857n abstractC11857n19 = (AbstractC11857n) c11869z7.get("romaji");
                                if (abstractC11857n19 != null) {
                                    str = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n19));
                                }
                            }
                        }
                        String m19048e5 = (c11869z6 != null || (abstractC11857n7 = (AbstractC11857n) c11869z6.get("name")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n7));
                        abstractC11857n2 = (AbstractC11857n) c11869z4.get("context");
                        if (abstractC11857n2 != null || (m19048e2 = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2))) == null) {
                            AbstractC11857n abstractC11857n20 = (AbstractC11857n) c11869z4.get("reason");
                            m19048e2 = abstractC11857n20 == null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n20)) : null;
                        }
                        String str5 = str;
                        it = it2;
                        String str6 = m19048e2;
                        i9 = i12;
                        switch (m19048e.hashCode()) {
                            case -340001047:
                                break;
                            case 276170304:
                                break;
                            case 746565087:
                                break;
                            case 2113140611:
                                if (m19048e.equals("AiringNotification")) {
                                    kind = AppNotification.Kind.AIRING;
                                    break;
                                }
                                kind = AppNotification.Kind.SOCIAL;
                                break;
                            default:
                                kind = AppNotification.Kind.SOCIAL;
                                break;
                        }
                        enumC2975a = enumC2975a2;
                        kind2 = kind;
                        AbstractC11857n abstractC11857n21 = (AbstractC11857n) c11869z4.get("episode");
                        Integer m19051h3 = abstractC11857n21 == null ? AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n21)) : null;
                        switch (m19048e.hashCode()) {
                            case -340001047:
                                break;
                            case 276170304:
                                if (m19048e.equals("RelatedMediaAdditionNotification")) {
                                    str2 = "NEW RELATED";
                                    break;
                                }
                                str2 = null;
                                break;
                            case 746565087:
                                break;
                            case 2113140611:
                                if (m19048e.equals("AiringNotification") && m19051h3 != null) {
                                    str2 = AbstractC10303E.m16467u(m19051h3.intValue(), "EP ");
                                    break;
                                }
                                str2 = null;
                                break;
                            default:
                                str2 = null;
                                break;
                        }
                        String str7 = str5 != null ? m19048e5 == null ? "AniList" : m19048e5 : str5;
                        if (kind2 != AppNotification.Kind.SOCIAL) {
                            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m19048e5, str6 != null ? AbstractC7049p.m12333E1(str6).toString() : null}), " ", null, null, 0, null, null, 62);
                            if (AbstractC7049p.m12354c1(m2306R0)) {
                                m2306R0 = null;
                            }
                            str3 = m2306R0;
                        } else {
                            str3 = null;
                        }
                        if (!m19048e.equals("AiringNotification")) {
                            m19051h3 = null;
                        }
                        Integer m19051h4 = (c11869z5 != null || (abstractC11857n6 = (AbstractC11857n) c11869z5.get("id")) == null) ? null : AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n6));
                        AbstractC11857n abstractC11857n22 = c11869z5 == null ? (AbstractC11857n) c11869z5.get("coverImage") : null;
                        c11869z = !(abstractC11857n22 instanceof C11869z) ? (C11869z) abstractC11857n22 : null;
                        if (c11869z != null || (abstractC11857n5 = (AbstractC11857n) c11869z.get("large")) == null || (m19048e3 = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n5))) == null) {
                            AbstractC11857n abstractC11857n23 = c11869z6 == null ? (AbstractC11857n) c11869z6.get("avatar") : null;
                            c11869z2 = !(abstractC11857n23 instanceof C11869z) ? (C11869z) abstractC11857n23 : null;
                            if (c11869z2 != null || (abstractC11857n3 = (AbstractC11857n) c11869z2.get("large")) == null) {
                                str4 = null;
                                appNotification = new AppNotification(intValue2, kind2, longValue, str7, str2, str3, m19051h3, m19051h4, str4, (c11869z5 != null || (abstractC11857n4 = (AbstractC11857n) c11869z5.get("bannerImage")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n4)), z8);
                            } else {
                                m19048e3 = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n3));
                            }
                        }
                        str4 = m19048e3;
                        appNotification = new AppNotification(intValue2, kind2, longValue, str7, str2, str3, m19051h3, m19051h4, str4, (c11869z5 != null || (abstractC11857n4 = (AbstractC11857n) c11869z5.get("bannerImage")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n4)), z8);
                    }
                    str = null;
                    if (c11869z6 != null) {
                    }
                    abstractC11857n2 = (AbstractC11857n) c11869z4.get("context");
                    if (abstractC11857n2 != null) {
                    }
                    AbstractC11857n abstractC11857n202 = (AbstractC11857n) c11869z4.get("reason");
                    if (abstractC11857n202 == null) {
                    }
                    String str52 = str;
                    it = it2;
                    String str62 = m19048e2;
                    i9 = i12;
                    switch (m19048e.hashCode()) {
                        case -340001047:
                            break;
                        case 276170304:
                            break;
                        case 746565087:
                            break;
                        case 2113140611:
                            break;
                    }
                    enumC2975a = enumC2975a2;
                    kind2 = kind;
                    AbstractC11857n abstractC11857n212 = (AbstractC11857n) c11869z4.get("episode");
                    if (abstractC11857n212 == null) {
                    }
                    switch (m19048e.hashCode()) {
                        case -340001047:
                            break;
                        case 276170304:
                            break;
                        case 746565087:
                            break;
                        case 2113140611:
                            break;
                    }
                    if (str52 != null) {
                    }
                    if (kind2 != AppNotification.Kind.SOCIAL) {
                    }
                    if (!m19048e.equals("AiringNotification")) {
                    }
                    if (c11869z5 != null) {
                    }
                    if (c11869z5 == null) {
                    }
                    if (!(abstractC11857n22 instanceof C11869z)) {
                    }
                    if (c11869z != null) {
                    }
                    if (c11869z6 == null) {
                    }
                    if (!(abstractC11857n23 instanceof C11869z)) {
                    }
                    if (c11869z2 != null) {
                    }
                    str4 = null;
                    appNotification = new AppNotification(intValue2, kind2, longValue, str7, str2, str3, m19051h3, m19051h4, str4, (c11869z5 != null || (abstractC11857n4 = (AbstractC11857n) c11869z5.get("bannerImage")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n4)), z8);
                }
            }
            if (appNotification != null) {
                arrayList.add(appNotification);
            }
            it2 = it;
            i11 = i9;
            enumC2975a2 = enumC2975a;
        }
        EnumC2975a enumC2975a3 = enumC2975a2;
        if (this.f7726u && intValue > 0) {
            this.f7723r = arrayList;
            this.f7722q = intValue;
            this.f7724s = 2;
            Object m4516k2 = c2379c1.m4516k("query {\n  Page(page: 1, perPage: 1) {\n    notifications(resetNotificationCount: true) { __typename }\n  }\n}", new C11869z(new LinkedHashMap()), true, this);
            if (m4516k2 != EnumC2975a.f10724m) {
                m4516k2 = C0900B.f3255a;
            }
            enumC2975a2 = enumC2975a3;
            if (m4516k2 != enumC2975a2) {
                i8 = intValue;
                arrayList2 = arrayList;
                intValue = i8;
                arrayList = arrayList2;
            }
            return enumC2975a2;
        }
        return new C0911j(arrayList, new Integer(intValue));
    }
}
