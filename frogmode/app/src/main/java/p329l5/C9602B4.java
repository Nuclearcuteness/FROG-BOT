package p329l5;

import android.content.Context;
import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5253C;
import p193W4.C5269H0;
import p193W4.C5318Y;
import p193W4.C5376n;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p300i5.C7903K8;
import p304j$.time.LocalDate;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9256c8;
import p320k5.C9342l4;
import p320k5.C9352m4;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: l5.B4 */
/* loaded from: classes3.dex */
public final class C9602B4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f40468q;

    /* renamed from: r */
    public int f40469r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f40470s;

    /* renamed from: t */
    public final /* synthetic */ LocalDate f40471t;

    /* renamed from: u */
    public final /* synthetic */ Context f40472u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40473v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f40474w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40475x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9602B4(C9181U7 c9181u7, LocalDate localDate, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40470s = c9181u7;
        this.f40471t = localDate;
        this.f40472u = context;
        this.f40473v = interfaceC5122Z;
        this.f40474w = interfaceC5122Z2;
        this.f40475x = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9602B4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9602B4(this.f40470s, this.f40471t, this.f40472u, this.f40473v, this.f40474w, this.f40475x, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:116|117|(5:120|121|122|(4:124|(1:126)(1:132)|(2:128|129)(1:131)|130)(3:133|134|135)|118)|139|140|20|21|22|23|24|25|26|27|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:145|146|(1:148)|149|150|151|(4:154|(2:156|157)(1:159)|158|152)|160|161|162|163|(1:165)|166|167|(4:169|(4:172|(2:174|175)(1:177)|176|170)|178|179)|180|25|26|27|(1:29)(2:32|33)) */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0121, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x042d, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(60000, r29) == r4) goto L170;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x017d A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x036b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00df A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x012b A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c9 A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x023e A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026a A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0297 A[Catch: all -> 0x003a, CancellationException -> 0x0046, Exception -> 0x00fa, TRY_LEAVE, TryCatch #7 {Exception -> 0x00fa, blocks: (B:151:0x00cb, B:152:0x00d9, B:154:0x00df, B:156:0x00f5, B:161:0x00fe, B:167:0x0125, B:169:0x012b, B:170:0x0143, B:172:0x0149, B:174:0x015f, B:179:0x0164, B:206:0x0178, B:185:0x0123, B:11:0x017d, B:18:0x0192, B:39:0x019b, B:43:0x01b2, B:44:0x01c3, B:46:0x01c9, B:50:0x01ec, B:54:0x020b, B:58:0x021f, B:59:0x0238, B:61:0x023e, B:64:0x024f, B:69:0x0253, B:71:0x026a, B:73:0x0280, B:78:0x0285, B:80:0x0297, B:84:0x02ac, B:85:0x02ba, B:87:0x02c0), top: B:2:0x0015 }] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v36 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x042d -> B:8:0x0430). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9181U7 c9181u7;
        ?? r17;
        InterfaceC2717d interfaceC2717d;
        List list;
        Map map;
        InterfaceC2717d interfaceC2717d2;
        InterfaceC2717d interfaceC2717d3;
        Object obj2;
        Object obj3;
        LinkedHashMap m15576D;
        InterfaceC5122Z interfaceC5122Z;
        Object obj4;
        RandomAccess randomAccess;
        C9765T6 c9765t6;
        Object obj5;
        int size;
        int i8;
        int size2;
        int i9;
        InterfaceC5122Z interfaceC5122Z2;
        Object obj6;
        Object obj7;
        Object obj8;
        RandomAccess randomAccess2;
        Boolean bool;
        InterfaceC2717d interfaceC2717d4;
        InterfaceC2717d interfaceC2717d5;
        InterfaceC2717d interfaceC2717d6;
        Object obj9;
        int i10 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f40469r;
        C9181U7 c9181u72 = this.f40470s;
        Context context = this.f40472u;
        InterfaceC2717d interfaceC2717d7 = null;
        int i12 = 2;
        InterfaceC5122Z interfaceC5122Z3 = this.f40475x;
        InterfaceC5122Z interfaceC5122Z4 = this.f40473v;
        InterfaceC5122Z interfaceC5122Z5 = this.f40474w;
        LocalDate localDate = this.f40471t;
        try {
            try {
                try {
                    try {
                    } catch (Exception unused) {
                        c9181u7 = c9181u72;
                        r17 = interfaceC2717d7;
                        List list2 = AbstractC9674J4.f40847a;
                        interfaceC5122Z3.setValue(Boolean.TRUE);
                        bool = Boolean.FALSE;
                        interfaceC2717d4 = r17;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                    }
                } catch (Exception unused2) {
                    c9181u7 = c9181u72;
                    List list22 = AbstractC9674J4.f40847a;
                    interfaceC5122Z3.setValue(Boolean.TRUE);
                    bool = Boolean.FALSE;
                    interfaceC2717d4 = r17;
                    interfaceC5122Z5.setValue(bool);
                    if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                    }
                }
                switch (i11) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z5.setValue(Boolean.valueOf(AbstractC9674J4.m15906d(interfaceC5122Z4).isEmpty()));
                        interfaceC5122Z3.setValue(Boolean.FALSE);
                        if (c9181u72.m15313j() != EnumC9062H4.f37941v) {
                            try {
                            } catch (Exception unused3) {
                                r17 = interfaceC2717d7;
                                c9181u7 = c9181u72;
                                List list222 = AbstractC9674J4.f40847a;
                                interfaceC5122Z3.setValue(Boolean.TRUE);
                                bool = Boolean.FALSE;
                                interfaceC2717d4 = r17;
                                interfaceC5122Z5.setValue(bool);
                                if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                }
                            }
                            C9352m4 c9352m4 = C9352m4.f39410a;
                            AbstractC5444k.m9025e(localDate);
                            this.f40469r = i10;
                            obj3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9342l4(localDate, interfaceC2717d7), this);
                            if (obj3 == enumC2975a) {
                            }
                            list = (List) obj3;
                            m15576D = C9352m4.f39410a.m15576D(false, list);
                            C9193W1 m15310g = c9181u72.m15310g();
                            Collection values = m15576D.values();
                            interfaceC2717d = interfaceC2717d7;
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj10 : values) {
                                if (hashSet.add(AbstractC12295c.m19530g(((C9132P2) obj10).m15269c()))) {
                                    arrayList.add(obj10);
                                }
                            }
                            m15310g.m15342g(arrayList);
                            AbstractC5444k.m9025e(localDate);
                            interfaceC5122Z4.setValue(AbstractC9674J4.m15907e(list, localDate, m15576D));
                            interfaceC5122Z5.setValue(Boolean.FALSE);
                            C9352m4 c9352m42 = C9352m4.f39410a;
                            this.f40468q = list;
                            this.f40469r = i12;
                            obj2 = C9352m4.m15572v(list, this);
                            interfaceC2717d3 = interfaceC2717d;
                            if (obj2 == enumC2975a) {
                            }
                            map = (Map) obj2;
                            interfaceC2717d2 = interfaceC2717d3;
                            if (!map.isEmpty()) {
                                C9193W1 m15310g2 = c9181u72.m15310g();
                                Collection values2 = map.values();
                                HashSet hashSet2 = new HashSet();
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj11 : values2) {
                                    if (hashSet2.add(AbstractC12295c.m19530g(((C9132P2) obj11).m15269c()))) {
                                        arrayList2.add(obj11);
                                    }
                                }
                                m15310g2.m15342g(arrayList2);
                                AbstractC5444k.m9025e(localDate);
                                interfaceC5122Z4.setValue(AbstractC9674J4.m15907e(list, localDate, map));
                            }
                            c9181u7 = c9181u72;
                            interfaceC2717d6 = interfaceC2717d2;
                            List list3 = AbstractC9674J4.f40847a;
                            bool = Boolean.FALSE;
                            interfaceC5122Z3.setValue(bool);
                            interfaceC2717d4 = interfaceC2717d6;
                            interfaceC5122Z5.setValue(bool);
                            if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                return C0900B.f3255a;
                            }
                            interfaceC2717d5 = interfaceC2717d4;
                            this.f40468q = interfaceC2717d5;
                            this.f40469r = 6;
                            break;
                        } else {
                            r17 = interfaceC2717d7;
                            int ordinal = c9181u72.m15313j().ordinal();
                            if (ordinal == 0) {
                                c9181u7 = c9181u72;
                                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                                if (c12221l1 == null) {
                                    AbstractC5444k.m9032l("repository");
                                    throw r17;
                                }
                                AbstractC5444k.m9025e(localDate);
                                this.f40468q = interfaceC5122Z4;
                                this.f40469r = 3;
                                obj4 = c12221l1.m19414R(localDate, false, this);
                                if (obj4 != enumC2975a) {
                                    interfaceC5122Z = interfaceC5122Z4;
                                    r17 = r17;
                                    ArrayList arrayList3 = new ArrayList();
                                    int i13 = 0;
                                    for (Object obj12 : (Iterable) obj4) {
                                        try {
                                        } catch (Exception unused4) {
                                            List list2222 = AbstractC9674J4.f40847a;
                                            interfaceC5122Z3.setValue(Boolean.TRUE);
                                            bool = Boolean.FALSE;
                                            interfaceC2717d4 = r17;
                                            interfaceC5122Z5.setValue(bool);
                                            if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                            }
                                        }
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            AbstractC1148q.m2353p0();
                                            throw r17;
                                        }
                                        AiringSchedule airingSchedule = (AiringSchedule) obj12;
                                        Media media = airingSchedule.getMedia();
                                        if (media == null) {
                                            c9765t6 = r17;
                                        } else {
                                            C9256c8 c9256c8 = C9256c8.f39014a;
                                            C9132P2 m15396c = C9256c8.m15396c(i14, media);
                                            c9181u7.m15310g().m15341f(m15396c);
                                            c9765t6 = new C9765T6(m15396c.m15270d(), "Episode " + airingSchedule.getEpisode() + " · AniList", m15396c.m15268b(), new Long(airingSchedule.getAiringAt()), AbstractC12295c.m19530g(m15396c.m15269c()), m15396c.m15270d());
                                        }
                                        if (c9765t6 != null) {
                                            arrayList3.add(c9765t6);
                                        }
                                        i13 = i14;
                                    }
                                    randomAccess = arrayList3;
                                    r17 = r17;
                                    List m2324j1 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                                    List list4 = AbstractC9674J4.f40847a;
                                    interfaceC5122Z.setValue(m2324j1);
                                    interfaceC2717d6 = r17;
                                    List list32 = AbstractC9674J4.f40847a;
                                    bool = Boolean.FALSE;
                                    interfaceC5122Z3.setValue(bool);
                                    interfaceC2717d4 = interfaceC2717d6;
                                    interfaceC5122Z5.setValue(bool);
                                    if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                    }
                                }
                            } else if (ordinal == 1) {
                                C5253C c5253c = C5253C.f21161a;
                                AbstractC5444k.m9025e(localDate);
                                this.f40468q = interfaceC5122Z4;
                                this.f40469r = 4;
                                obj5 = C5253C.m8743d(context, localDate, this);
                                if (obj5 != enumC2975a) {
                                    interfaceC5122Z = interfaceC5122Z4;
                                    r17 = r17;
                                    List m8867a = ((C5376n) obj5).m8867a();
                                    C10725c c10725c = C5269H0.f21286a;
                                    List list5 = C5269H0.m8786c(context).f21523b;
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj13 : list5) {
                                        if (AbstractC5444k.m9023c(((C5318Y) obj13).m8810b(), localDate)) {
                                            arrayList4.add(obj13);
                                        }
                                    }
                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(m8867a, arrayList4);
                                    HashSet hashSet3 = new HashSet();
                                    ArrayList arrayList5 = new ArrayList();
                                    size = m2317c1.size();
                                    i8 = 0;
                                    while (i8 < size) {
                                        Object obj14 = m2317c1.get(i8);
                                        i8++;
                                        if (hashSet3.add(((C5318Y) obj14).m8811c())) {
                                            arrayList5.add(obj14);
                                        }
                                    }
                                    ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                                    size2 = arrayList5.size();
                                    i9 = 0;
                                    while (i9 < size2) {
                                        Object obj15 = arrayList5.get(i9);
                                        i9++;
                                        C5318Y c5318y = (C5318Y) obj15;
                                        String str = c5318y.f21520j;
                                        boolean m12354c1 = AbstractC7049p.m12354c1(str);
                                        String str2 = c5318y.f21511a;
                                        if (m12354c1) {
                                            str = str2;
                                        }
                                        Iterator it = c9181u72.m15310g().m15346n().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                obj6 = it.next();
                                                C9132P2 c9132p2 = (C9132P2) obj6;
                                                interfaceC5122Z2 = interfaceC5122Z;
                                                c9181u7 = c9181u72;
                                                try {
                                                } catch (Exception unused5) {
                                                    List list22222 = AbstractC9674J4.f40847a;
                                                    interfaceC5122Z3.setValue(Boolean.TRUE);
                                                    bool = Boolean.FALSE;
                                                    interfaceC2717d4 = r17;
                                                    interfaceC5122Z5.setValue(bool);
                                                    if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                                    }
                                                }
                                                if (!AbstractC7056w.m12384B0(c9132p2.m15270d(), str, true) && !AbstractC7056w.m12384B0(c9132p2.m15270d(), str2, true)) {
                                                    interfaceC5122Z = interfaceC5122Z2;
                                                    c9181u72 = c9181u7;
                                                }
                                            } else {
                                                interfaceC5122Z2 = interfaceC5122Z;
                                                c9181u7 = c9181u72;
                                                obj6 = r17;
                                            }
                                        }
                                        C9132P2 c9132p22 = (C9132P2) obj6;
                                        arrayList6.add(new C9765T6(c5318y.f21511a, c5318y.m8809a() + " · " + c5318y.f21514d, c5318y.f21512b, c5318y.f21519i, c9132p22 != null ? AbstractC12295c.m19530g(c9132p22.m15269c()) : r17, str));
                                        interfaceC5122Z = interfaceC5122Z2;
                                        c9181u72 = c9181u7;
                                    }
                                    c9181u7 = c9181u72;
                                    randomAccess2 = arrayList6;
                                    obj9 = r17;
                                    randomAccess = randomAccess2;
                                    r17 = obj9;
                                    List m2324j12 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                                    List list42 = AbstractC9674J4.f40847a;
                                    interfaceC5122Z.setValue(m2324j12);
                                    interfaceC2717d6 = r17;
                                    List list322 = AbstractC9674J4.f40847a;
                                    bool = Boolean.FALSE;
                                    interfaceC5122Z3.setValue(bool);
                                    interfaceC2717d4 = interfaceC2717d6;
                                    interfaceC5122Z5.setValue(bool);
                                    if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                    }
                                }
                            } else if (ordinal == 2 || ordinal == 3) {
                                C9443w5 c9443w5 = C9443w5.f39873a;
                                EnumC9062H4 m15313j = c9181u72.m15313j();
                                AbstractC5444k.m9025e(localDate);
                                this.f40468q = interfaceC5122Z4;
                                this.f40469r = 5;
                                obj8 = c9443w5.m15685x(m15313j, localDate, this);
                                if (obj8 != enumC2975a) {
                                    interfaceC5122Z = interfaceC5122Z4;
                                    obj7 = r17;
                                    Iterable<C9132P2> iterable = (Iterable) obj8;
                                    ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                                    for (C9132P2 c9132p23 : iterable) {
                                        c9181u72.m15310g().m15341f(c9132p23);
                                        arrayList7.add(new C9765T6(c9132p23.m15270d(), c9181u72.m15313j() == EnumC9062H4.f37939t ? "Movie release · TMDB" : "Airing · TMDB", c9132p23.m15268b(), null, AbstractC12295c.m19530g(c9132p23.m15269c()), c9132p23.m15270d()));
                                    }
                                    c9181u7 = c9181u72;
                                    randomAccess2 = arrayList7;
                                    obj9 = obj7;
                                    randomAccess = randomAccess2;
                                    r17 = obj9;
                                    List m2324j122 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                                    List list422 = AbstractC9674J4.f40847a;
                                    interfaceC5122Z.setValue(m2324j122);
                                    interfaceC2717d6 = r17;
                                    List list3222 = AbstractC9674J4.f40847a;
                                    bool = Boolean.FALSE;
                                    interfaceC5122Z3.setValue(bool);
                                    interfaceC2717d4 = interfaceC2717d6;
                                    interfaceC5122Z5.setValue(bool);
                                    if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                    }
                                }
                            } else {
                                c9181u7 = c9181u72;
                                interfaceC5122Z = interfaceC5122Z4;
                                randomAccess2 = C1157z.f3959m;
                                obj9 = r17;
                                randomAccess = randomAccess2;
                                r17 = obj9;
                                List m2324j1222 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                                List list4222 = AbstractC9674J4.f40847a;
                                interfaceC5122Z.setValue(m2324j1222);
                                interfaceC2717d6 = r17;
                                List list32222 = AbstractC9674J4.f40847a;
                                bool = Boolean.FALSE;
                                interfaceC5122Z3.setValue(bool);
                                interfaceC2717d4 = interfaceC2717d6;
                                interfaceC5122Z5.setValue(bool);
                                if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                                }
                            }
                        }
                        return enumC2975a;
                    case 1:
                        AbstractC4759u.m7881Y(obj);
                        obj3 = obj;
                        list = (List) obj3;
                        m15576D = C9352m4.f39410a.m15576D(false, list);
                        C9193W1 m15310g3 = c9181u72.m15310g();
                        Collection values3 = m15576D.values();
                        interfaceC2717d = interfaceC2717d7;
                        HashSet hashSet4 = new HashSet();
                        ArrayList arrayList8 = new ArrayList();
                        while (r16.hasNext()) {
                        }
                        m15310g3.m15342g(arrayList8);
                        AbstractC5444k.m9025e(localDate);
                        interfaceC5122Z4.setValue(AbstractC9674J4.m15907e(list, localDate, m15576D));
                        interfaceC5122Z5.setValue(Boolean.FALSE);
                        C9352m4 c9352m422 = C9352m4.f39410a;
                        this.f40468q = list;
                        this.f40469r = i12;
                        obj2 = C9352m4.m15572v(list, this);
                        interfaceC2717d3 = interfaceC2717d;
                        if (obj2 == enumC2975a) {
                        }
                        map = (Map) obj2;
                        interfaceC2717d2 = interfaceC2717d3;
                        if (!map.isEmpty()) {
                        }
                        c9181u7 = c9181u72;
                        interfaceC2717d6 = interfaceC2717d2;
                        List list322222 = AbstractC9674J4.f40847a;
                        bool = Boolean.FALSE;
                        interfaceC5122Z3.setValue(bool);
                        interfaceC2717d4 = interfaceC2717d6;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                        break;
                    case 2:
                        list = (List) this.f40468q;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            obj2 = obj;
                            interfaceC2717d3 = null;
                        } catch (CancellationException e3) {
                            throw e3;
                        } catch (Exception unused6) {
                            interfaceC2717d = null;
                            map = C1119A.f3913m;
                            interfaceC2717d2 = interfaceC2717d;
                            if (!map.isEmpty()) {
                            }
                            c9181u7 = c9181u72;
                            interfaceC2717d6 = interfaceC2717d2;
                            List list3222222 = AbstractC9674J4.f40847a;
                            bool = Boolean.FALSE;
                            interfaceC5122Z3.setValue(bool);
                            interfaceC2717d4 = interfaceC2717d6;
                            interfaceC5122Z5.setValue(bool);
                            if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                            }
                        }
                        map = (Map) obj2;
                        interfaceC2717d2 = interfaceC2717d3;
                        if (!map.isEmpty()) {
                        }
                        c9181u7 = c9181u72;
                        interfaceC2717d6 = interfaceC2717d2;
                        List list32222222 = AbstractC9674J4.f40847a;
                        bool = Boolean.FALSE;
                        interfaceC5122Z3.setValue(bool);
                        interfaceC2717d4 = interfaceC2717d6;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                        break;
                    case 3:
                        InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) this.f40468q;
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z = interfaceC5122Z6;
                        c9181u7 = c9181u72;
                        r17 = 0;
                        obj4 = obj;
                        ArrayList arrayList32 = new ArrayList();
                        int i132 = 0;
                        while (r0.hasNext()) {
                        }
                        randomAccess = arrayList32;
                        r17 = r17;
                        List m2324j12222 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                        List list42222 = AbstractC9674J4.f40847a;
                        interfaceC5122Z.setValue(m2324j12222);
                        interfaceC2717d6 = r17;
                        List list322222222 = AbstractC9674J4.f40847a;
                        bool = Boolean.FALSE;
                        interfaceC5122Z3.setValue(bool);
                        interfaceC2717d4 = interfaceC2717d6;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                        break;
                    case 4:
                        InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) this.f40468q;
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z = interfaceC5122Z7;
                        r17 = 0;
                        obj5 = obj;
                        List m8867a2 = ((C5376n) obj5).m8867a();
                        C10725c c10725c2 = C5269H0.f21286a;
                        List list52 = C5269H0.m8786c(context).f21523b;
                        ArrayList arrayList42 = new ArrayList();
                        while (r7.hasNext()) {
                        }
                        ArrayList m2317c12 = AbstractC1147p.m2317c1(m8867a2, arrayList42);
                        HashSet hashSet32 = new HashSet();
                        ArrayList arrayList52 = new ArrayList();
                        size = m2317c12.size();
                        i8 = 0;
                        while (i8 < size) {
                        }
                        ArrayList arrayList62 = new ArrayList(AbstractC1149r.m2354q0(arrayList52, 10));
                        size2 = arrayList52.size();
                        i9 = 0;
                        while (i9 < size2) {
                        }
                        c9181u7 = c9181u72;
                        randomAccess2 = arrayList62;
                        obj9 = r17;
                        randomAccess = randomAccess2;
                        r17 = obj9;
                        List m2324j122222 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                        List list422222 = AbstractC9674J4.f40847a;
                        interfaceC5122Z.setValue(m2324j122222);
                        interfaceC2717d6 = r17;
                        List list3222222222 = AbstractC9674J4.f40847a;
                        bool = Boolean.FALSE;
                        interfaceC5122Z3.setValue(bool);
                        interfaceC2717d4 = interfaceC2717d6;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                        break;
                    case 5:
                        InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) this.f40468q;
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z = interfaceC5122Z8;
                        obj7 = null;
                        obj8 = obj;
                        Iterable<C9132P2> iterable2 = (Iterable) obj8;
                        ArrayList arrayList72 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                        while (r0.hasNext()) {
                        }
                        c9181u7 = c9181u72;
                        randomAccess2 = arrayList72;
                        obj9 = obj7;
                        randomAccess = randomAccess2;
                        r17 = obj9;
                        List m2324j1222222 = AbstractC1147p.m2324j1((Iterable) randomAccess, new C7903K8(21, new C9661I0(4)));
                        List list4222222 = AbstractC9674J4.f40847a;
                        interfaceC5122Z.setValue(m2324j1222222);
                        interfaceC2717d6 = r17;
                        List list32222222222 = AbstractC9674J4.f40847a;
                        bool = Boolean.FALSE;
                        interfaceC5122Z3.setValue(bool);
                        interfaceC2717d4 = interfaceC2717d6;
                        interfaceC5122Z5.setValue(bool);
                        if (c9181u7.m15313j() != EnumC9062H4.f37941v) {
                        }
                        break;
                    case 6:
                        AbstractC4759u.m7881Y(obj);
                        c9181u7 = c9181u72;
                        interfaceC2717d5 = null;
                        interfaceC2717d7 = interfaceC2717d5;
                        c9181u72 = c9181u7;
                        i10 = 1;
                        i12 = 2;
                        if (c9181u72.m15313j() != EnumC9062H4.f37941v) {
                        }
                        return enumC2975a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                List list6 = AbstractC9674J4.f40847a;
                interfaceC5122Z5.setValue(Boolean.FALSE);
                throw th;
            }
        } catch (CancellationException e8) {
            throw e8;
        }
    }
}
