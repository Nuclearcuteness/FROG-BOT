package p320k5;

import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.Q5 */
/* loaded from: classes3.dex */
public final class C9144Q5 {

    /* renamed from: a */
    public final C9263d5 f38432a;

    /* renamed from: b */
    public final List f38433b;

    /* renamed from: c */
    public final List f38434c;

    /* renamed from: d */
    public final boolean f38435d;

    public C9144Q5(C9263d5 c9263d5, List list, List list2, boolean z8) {
        AbstractC5444k.m9028h(c9263d5, "source");
        AbstractC5444k.m9028h(list, "streams");
        AbstractC5444k.m9028h(list2, "subtitles");
        this.f38432a = c9263d5;
        this.f38433b = list;
        this.f38434c = list2;
        this.f38435d = z8;
        if (!list.isEmpty()) {
            List<StreamItem> list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                return;
            }
            for (StreamItem streamItem : list3) {
                C9215Y5 c9215y5 = C9215Y5.f38841a;
                if (!C9215Y5.m15380r(streamItem.getType())) {
                }
            }
            return;
        }
        throw new IllegalArgumentException("A native playback result requires direct media");
    }

    /* renamed from: a */
    public static C9144Q5 m15276a(C9144Q5 c9144q5, List list) {
        C9263d5 c9263d5 = c9144q5.f38432a;
        List list2 = c9144q5.f38434c;
        boolean z8 = c9144q5.f38435d;
        c9144q5.getClass();
        AbstractC5444k.m9028h(c9263d5, "source");
        AbstractC5444k.m9028h(list2, "subtitles");
        return new C9144Q5(c9263d5, list, list2, z8);
    }

    /* renamed from: b */
    public final C9144Q5 m15278b(Set set) {
        if (set.isEmpty()) {
            return this;
        }
        List list = this.f38433b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!set.contains(((StreamItem) obj).getUrl())) {
                arrayList.add(obj);
            }
        }
        return m15281f(arrayList);
    }

    /* renamed from: c */
    public final StreamItem m15279c() {
        Object obj;
        List list = this.f38433b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((StreamItem) obj).isActive()) {
                break;
            }
        }
        StreamItem streamItem = (StreamItem) obj;
        return streamItem == null ? (StreamItem) AbstractC1147p.m2299K0(list) : streamItem;
    }

    /* renamed from: d */
    public final C9144Q5 m15280d(long j8) {
        C12505z c12505z;
        String m19793h;
        Long m12395M0;
        List list = this.f38433b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            StreamItem streamItem = (StreamItem) obj;
            String url = streamItem.getUrl();
            AbstractC5444k.m9028h(url, "<this>");
            Object obj2 = null;
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, url);
                c12505z = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z = null;
            }
            if (c12505z != null) {
                if (AbstractC9053G4.m15183n(c12505z)) {
                    if (AbstractC7049p.m12340O0(streamItem.getUrl(), "expires=", true)) {
                        Iterator it = c12505z.m19794i().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (AbstractC7056w.m12384B0((String) next, "Expires", true)) {
                                obj2 = next;
                                break;
                            }
                        }
                        String str = (String) obj2;
                        if (str != null && (m19793h = c12505z.m19793h(str)) != null && (m12395M0 = AbstractC7056w.m12395M0(m19793h)) != null) {
                            long longValue = m12395M0.longValue();
                            if (longValue >= 1000000000000L) {
                                if (longValue / 1000 > j8) {
                                }
                            } else if ((longValue >= 946684800 || c12505z.m19794i().contains("Key-Pair-Id")) && longValue <= j8) {
                            }
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return m15281f(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9144Q5)) {
            return false;
        }
        C9144Q5 c9144q5 = (C9144Q5) obj;
        return AbstractC5444k.m9023c(this.f38432a, c9144q5.f38432a) && AbstractC5444k.m9023c(this.f38433b, c9144q5.f38433b) && AbstractC5444k.m9023c(this.f38434c, c9144q5.f38434c) && this.f38435d == c9144q5.f38435d;
    }

    /* renamed from: f */
    public final C9144Q5 m15281f(ArrayList arrayList) {
        StreamItem copy;
        int size = arrayList.size();
        Object obj = null;
        if (size == 0) {
            return null;
        }
        if (size == this.f38433b.size()) {
            return this;
        }
        int size2 = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                break;
            }
            Object obj2 = arrayList.get(i8);
            i8++;
            if (((StreamItem) obj2).isActive()) {
                obj = obj2;
                break;
            }
        }
        StreamItem streamItem = (StreamItem) obj;
        if (streamItem == null) {
            streamItem = (StreamItem) AbstractC1147p.m2299K0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size3 = arrayList.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj3 = arrayList.get(i9);
            i9++;
            StreamItem streamItem2 = (StreamItem) obj3;
            copy = streamItem2.copy((r32 & 1) != 0 ? streamItem2.url : null, (r32 & 2) != 0 ? streamItem2.type : null, (r32 & 4) != 0 ? streamItem2.quality : null, (r32 & 8) != 0 ? streamItem2.audio : null, (r32 & 16) != 0 ? streamItem2.referer : null, (r32 & 32) != 0 ? streamItem2.isActive : streamItem2 == streamItem, (r32 & 64) != 0 ? streamItem2.width : null, (r32 & 128) != 0 ? streamItem2.height : null, (r32 & 256) != 0 ? streamItem2.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem2.headers : null, (r32 & 1024) != 0 ? streamItem2.avoidCronet : false, (r32 & 2048) != 0 ? streamItem2.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem2.clipEndMs : null, (r32 & 8192) != 0 ? streamItem2.verifiedFile : null);
            arrayList2.add(copy);
        }
        return m15276a(this, arrayList2);
    }

    public final int hashCode() {
        return AbstractC10303E.m16462p(AbstractC10303E.m16462p(this.f38432a.hashCode() * 31, 31, this.f38433b), 31, this.f38434c) + (this.f38435d ? 1231 : 1237);
    }

    public final String toString() {
        return "Result(source=" + this.f38432a + ", streams=" + this.f38433b + ", subtitles=" + this.f38434c + ", hasUnprobedFiles=" + this.f38435d + ")";
    }

    public /* synthetic */ C9144Q5(C9263d5 c9263d5, List list, ArrayList arrayList, int i8) {
        this(c9263d5, list, (i8 & 4) != 0 ? C1157z.f3959m : arrayList, false);
    }
}
