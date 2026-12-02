package p039E4;

import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaListGroup;
import com.anilili.data.model.Viewer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p437y4.C12221l1;
import p437y4.C12226n0;
import p446z4.AbstractC12440f;
import p446z4.C12438e;
import p446z4.EnumC12436d;

/* renamed from: E4.H */
/* loaded from: classes3.dex */
public final class C0805H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f2880q;

    /* renamed from: r */
    public int f2881r;

    /* renamed from: s */
    public /* synthetic */ Object f2882s;

    /* renamed from: t */
    public final /* synthetic */ EnumC12436d f2883t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0805H(EnumC12436d enumC12436d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2883t = enumC12436d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0805H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0805H c0805h = new C0805H(this.f2883t, interfaceC2717d);
        c0805h.f2882s = obj;
        return c0805h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x006e, code lost:
    
        if (r9 == r1) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108 A[Catch: all -> 0x0038, TryCatch #3 {all -> 0x0038, blocks: (B:29:0x0033, B:30:0x0104, B:32:0x0108, B:33:0x011b, B:35:0x0121, B:37:0x0131, B:39:0x0142, B:42:0x0159, B:48:0x0193, B:49:0x019a), top: B:28:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0193 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #3 {all -> 0x0038, blocks: (B:29:0x0033, B:30:0x0104, B:32:0x0108, B:33:0x011b, B:35:0x0121, B:37:0x0131, B:39:0x0142, B:42:0x0159, B:48:0x0193, B:49:0x019a), top: B:28:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:53:0x0042, B:54:0x00d6, B:56:0x00da, B:58:0x00e7, B:59:0x00ee, B:61:0x00f2, B:65:0x019b, B:66:0x019e, B:67:0x019f, B:68:0x01a6, B:77:0x0082, B:79:0x0086, B:82:0x00a1, B:83:0x00a4, B:84:0x00a5, B:85:0x00aa, B:86:0x00ab, B:88:0x00b3, B:90:0x00bb, B:91:0x00c0, B:93:0x00c4, B:97:0x01a7, B:98:0x01aa, B:100:0x0076), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:53:0x0042, B:54:0x00d6, B:56:0x00da, B:58:0x00e7, B:59:0x00ee, B:61:0x00f2, B:65:0x019b, B:66:0x019e, B:67:0x019f, B:68:0x01a6, B:77:0x0082, B:79:0x0086, B:82:0x00a1, B:83:0x00a4, B:84:0x00a5, B:85:0x00aa, B:86:0x00ab, B:88:0x00b3, B:90:0x00bb, B:91:0x00c0, B:93:0x00c4, B:97:0x01a7, B:98:0x01aa, B:100:0x0076), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:53:0x0042, B:54:0x00d6, B:56:0x00da, B:58:0x00e7, B:59:0x00ee, B:61:0x00f2, B:65:0x019b, B:66:0x019e, B:67:0x019f, B:68:0x01a6, B:77:0x0082, B:79:0x0086, B:82:0x00a1, B:83:0x00a4, B:84:0x00a5, B:85:0x00aa, B:86:0x00ab, B:88:0x00b3, B:90:0x00bb, B:91:0x00c0, B:93:0x00c4, B:97:0x01a7, B:98:0x01aa, B:100:0x0076), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019b A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #2 {all -> 0x0047, blocks: (B:53:0x0042, B:54:0x00d6, B:56:0x00da, B:58:0x00e7, B:59:0x00ee, B:61:0x00f2, B:65:0x019b, B:66:0x019e, B:67:0x019f, B:68:0x01a6, B:77:0x0082, B:79:0x0086, B:82:0x00a1, B:83:0x00a4, B:84:0x00a5, B:85:0x00aa, B:86:0x00ab, B:88:0x00b3, B:90:0x00bb, B:91:0x00c0, B:93:0x00c4, B:97:0x01a7, B:98:0x01aa, B:100:0x0076), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:53:0x0042, B:54:0x00d6, B:56:0x00da, B:58:0x00e7, B:59:0x00ee, B:61:0x00f2, B:65:0x019b, B:66:0x019e, B:67:0x019f, B:68:0x01a6, B:77:0x0082, B:79:0x0086, B:82:0x00a1, B:83:0x00a4, B:84:0x00a5, B:85:0x00aa, B:86:0x00ab, B:88:0x00b3, B:90:0x00bb, B:91:0x00c0, B:93:0x00c4, B:97:0x01a7, B:98:0x01aa, B:100:0x0076), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r2v14, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC10723a interfaceC10723a;
        Object m7903z;
        Throwable m1988a;
        EnumC12436d enumC12436d;
        C10725c c10725c;
        EnumC12436d enumC12436d2;
        int intValue;
        EnumC12436d enumC12436d3;
        C10725c c10725c2;
        C12221l1 c12221l1;
        InterfaceC10723a interfaceC10723a2;
        EnumC12436d enumC12436d4;
        C10725c c10725c3;
        Integer num;
        MediaListCollection mediaListCollection;
        List<String> customListNames;
        List list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r22 = this.f2881r;
        C0900B c0900b = C0900B.f3255a;
        try {
            try {
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (r22 == 0) {
                AbstractC4759u.m7881Y(obj);
                enumC12436d = this.f2883t;
                C10725c c10725c4 = C0812O.f2918f;
                this.f2882s = enumC12436d;
                this.f2880q = c10725c4;
                this.f2881r = 1;
                Object m17199d = c10725c4.m17199d(this);
                c10725c = c10725c4;
            } else {
                if (r22 != 1) {
                    if (r22 == 2) {
                        ?? r23 = this.f2880q;
                        enumC12436d2 = (EnumC12436d) this.f2882s;
                        AbstractC4759u.m7881Y(obj);
                        c10725c3 = r23;
                        Viewer viewer = (Viewer) obj;
                        num = viewer == null ? new Integer(viewer.getId()) : null;
                        if (num != null) {
                            throw new IllegalStateException("Couldn't load your AniList account");
                        }
                        EnumC12436d enumC12436d5 = enumC12436d2;
                        intValue = num.intValue();
                        enumC12436d = enumC12436d5;
                        c10725c2 = c10725c3;
                        c12221l1 = AbstractC10102f.f43269a;
                        if (c12221l1 != null) {
                            AbstractC5444k.m9032l("repository");
                            throw null;
                        }
                        this.f2882s = enumC12436d;
                        this.f2880q = c10725c2;
                        this.f2881r = 3;
                        Object m4517l = c12221l1.f51588a.m4517l(intValue, this);
                        if (m4517l != enumC2975a) {
                            interfaceC10723a2 = c10725c2;
                            enumC12436d4 = enumC12436d;
                            obj = m4517l;
                            mediaListCollection = (MediaListCollection) obj;
                            if (mediaListCollection != null) {
                            }
                        }
                        return enumC2975a;
                    }
                    if (r22 != 3) {
                        if (r22 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC10723a = this.f2880q;
                        enumC12436d3 = (EnumC12436d) this.f2882s;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            list = (List) obj;
                            customListNames = null;
                            C0812O c0812o = C0812O.f2913a;
                            C0812O.m1854j(list, customListNames, enumC12436d3);
                            C3057n0.f11008a.m5415e(enumC12436d3.f52431m + " library refreshed statuses=" + ((Map) C0812O.f2925m.getValue()).size());
                            ((C10725c) interfaceC10723a).m17201f(null);
                            m7903z = c0900b;
                            EnumC12436d enumC12436d6 = this.f2883t;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                                C0812O c0812o2 = C0812O.f2913a;
                                C0812O.f2920h = 0L;
                                C3057n0.f11008a.m5419t(enumC12436d6.f52431m.concat(" library refresh failed"), m1988a);
                            }
                            return c0900b;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C10725c) interfaceC10723a).m17201f(null);
                            throw th;
                        }
                    }
                    interfaceC10723a2 = this.f2880q;
                    enumC12436d4 = (EnumC12436d) this.f2882s;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        mediaListCollection = (MediaListCollection) obj;
                        if (mediaListCollection != null) {
                            throw new IllegalStateException("Couldn't load your AniList library");
                        }
                        customListNames = mediaListCollection.getCustomListNames();
                        List<MediaListGroup> lists = mediaListCollection.getLists();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = lists.iterator();
                        while (it.hasNext()) {
                            AbstractC1154w.m2361v0(arrayList, ((MediaListGroup) it.next()).getEntries());
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj2 = arrayList.get(i8);
                            i8++;
                            if (hashSet.add(new Integer(((MediaListEntry) obj2).getId()))) {
                                arrayList2.add(obj2);
                            }
                        }
                        interfaceC10723a = interfaceC10723a2;
                        enumC12436d3 = enumC12436d4;
                        list = arrayList2;
                        C0812O c0812o3 = C0812O.f2913a;
                        C0812O.m1854j(list, customListNames, enumC12436d3);
                        C3057n0.f11008a.m5415e(enumC12436d3.f52431m + " library refreshed statuses=" + ((Map) C0812O.f2925m.getValue()).size());
                        ((C10725c) interfaceC10723a).m17201f(null);
                        m7903z = c0900b;
                        EnumC12436d enumC12436d62 = this.f2883t;
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        return c0900b;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC10723a = interfaceC10723a2;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        throw th;
                    }
                }
                ?? r24 = this.f2880q;
                EnumC12436d enumC12436d7 = (EnumC12436d) this.f2882s;
                AbstractC4759u.m7881Y(obj);
                enumC12436d = enumC12436d7;
                c10725c = r24;
            }
            int i9 = enumC12436d == null ? -1 : AbstractC0804G.f2879a[enumC12436d.ordinal()];
            if (i9 == 1) {
                C12438e c12438e = C12438e.f52436a;
                String m19668c = C12438e.m19668c();
                Integer m19676c = m19668c != null ? AbstractC12440f.m19676c(m19668c) : null;
                if (m19676c != null) {
                    intValue = m19676c.intValue();
                    c10725c2 = c10725c;
                    c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 != null) {
                    }
                } else {
                    C12221l1 c12221l12 = AbstractC10102f.f43269a;
                    if (c12221l12 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    this.f2882s = enumC12436d;
                    this.f2880q = c10725c;
                    this.f2881r = 2;
                    Object m4518m = c12221l12.f51588a.m4518m(this);
                    if (m4518m != enumC2975a) {
                        enumC12436d2 = enumC12436d;
                        obj = m4518m;
                        c10725c3 = c10725c;
                        Viewer viewer2 = (Viewer) obj;
                        if (viewer2 == null) {
                        }
                        if (num != null) {
                        }
                    }
                }
            } else {
                if (i9 != 2) {
                    throw new C0907f();
                }
                C12221l1 c12221l13 = AbstractC10102f.f43269a;
                if (c12221l13 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f2882s = enumC12436d;
                this.f2880q = c10725c;
                this.f2881r = 4;
                Object m13230k = AbstractC7635F.m13230k(new C12226n0(c12221l13, null), this);
                if (m13230k != enumC2975a) {
                    enumC12436d3 = enumC12436d;
                    obj = m13230k;
                    interfaceC10723a = c10725c;
                    list = (List) obj;
                    customListNames = null;
                    C0812O c0812o32 = C0812O.f2913a;
                    C0812O.m1854j(list, customListNames, enumC12436d3);
                    C3057n0.f11008a.m5415e(enumC12436d3.f52431m + " library refreshed statuses=" + ((Map) C0812O.f2925m.getValue()).size());
                    ((C10725c) interfaceC10723a).m17201f(null);
                    m7903z = c0900b;
                    EnumC12436d enumC12436d622 = this.f2883t;
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    return c0900b;
                }
            }
            return enumC2975a;
        } catch (Throwable th4) {
            th = th4;
            interfaceC10723a = r22;
        }
    }
}
