package p176U5;

import android.app.job.JobInfo;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.NetworkRequest;
import android.os.Build;
import android.text.Layout;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.datastore.preferences.protobuf.AbstractC6103A;
import androidx.datastore.preferences.protobuf.C6105C;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.datastore.preferences.protobuf.InterfaceC6177z;
import com.anilili.MiruroApp;
import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioConnection;
import com.anilili.data.model.Trailer;
import com.frogmode.skeleton.R;
import java.io.ByteArrayInputStream;
import java.net.NetworkInterface;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p004A3.C0109A;
import p005A4.AbstractC0165m;
import p005A4.C0153a;
import p007A7.C0178b;
import p008B.AbstractC0203L;
import p008B.C0236j;
import p010B1.C0312c;
import p010B1.C0316g;
import p019C1.AbstractC0437g;
import p019C1.AbstractC0440j;
import p019C1.C0433c;
import p019C1.C0436f;
import p028D1.C0543o;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1150s;
import p050F6.C1157z;
import p054G1.C1187c;
import p054G1.C1191g;
import p068H7.C1493c;
import p091K4.AbstractC2209P5;
import p091K4.C2035D;
import p091K4.C2252S7;
import p091K4.C2331Y7;
import p091K4.C2372b8;
import p091K4.C2540n8;
import p091K4.C2601s;
import p091K4.C2615t;
import p091K4.C2623t7;
import p100L4.C2792A;
import p109M4.C3052l;
import p112N.C3113J;
import p112N.C3139m;
import p112N.C3140n;
import p112N.C3141o;
import p112N.C3143q;
import p112N.C3144r;
import p112N.InterfaceC3136j;
import p113N0.C3161i;
import p136P7.C3568D;
import p136P7.C3569E;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3637r;
import p146R0.C3721A;
import p146R0.C3735m;
import p155S0.C4036c;
import p155S0.C4037d;
import p155S0.InterfaceC4038e;
import p169T7.AbstractC4587d;
import p171U0.C4641b;
import p172U1.C4670V;
import p174U3.AbstractC4759u;
import p180V0.C4848C;
import p180V0.C4855d;
import p180V0.C4856e;
import p180V0.C4876y;
import p186V6.InterfaceC5042c;
import p188W.C5144k0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p241b7.C6432d;
import p241b7.C6434f;
import p247c4.C6491A;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p403u3.C11272S;
import p407v.AbstractC11375i;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;
import p443z1.C12329d;
import p446z4.C12414J;

/* renamed from: U5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC4802a {

    /* renamed from: a */
    public static Context f19046a;

    /* renamed from: b */
    public static Boolean f19047b;

    /* renamed from: c */
    public static Context f19048c;

    /* renamed from: d */
    public static C11428g f19049d;

    /* renamed from: e */
    public static C11428g f19050e;

    /* renamed from: f */
    public static C11428g f19051f;

    /* renamed from: g */
    public static C11428g f19052g;

    /* renamed from: h */
    public static C11428g f19053h;

    /* renamed from: i */
    public static C11428g f19054i;

    /* renamed from: j */
    public static C11428g f19055j;

    /* renamed from: k */
    public static C11428g f19056k;

    /* renamed from: l */
    public static C11428g f19057l;

    /* renamed from: m */
    public static C11428g f19058m;

    /* renamed from: A */
    public static C0433c m7919A(C3569E c3569e) {
        byte[] bArr;
        try {
            C0312c m777o = C0312c.m777o(new C3568D(c3569e));
            C0433c m9595n = AbstractC5779a.m9595n(new AbstractC0437g[0]);
            Map m779m = m777o.m779m();
            AbstractC5444k.m9027g(m779m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m779m.entrySet()) {
                String str = (String) entry.getKey();
                C0316g c0316g = (C0316g) entry.getValue();
                AbstractC5444k.m9027g(str, "name");
                AbstractC5444k.m9027g(c0316g, "value");
                int m798C = c0316g.m798C();
                switch (m798C == 0 ? -1 : AbstractC0440j.f1546a[AbstractC11375i.m18602c(m798C)]) {
                    case -1:
                        throw new C12329d("Value case is null.", null);
                    case 0:
                    default:
                        throw new C0907f();
                    case 1:
                        m9595n.m1036f(AbstractC12295c.m19529f(str), Boolean.valueOf(c0316g.m799t()));
                        break;
                    case 2:
                        m9595n.m1036f(new C0436f(str), Float.valueOf(c0316g.m802x()));
                        break;
                    case 3:
                        m9595n.m1036f(new C0436f(str), Double.valueOf(c0316g.m801w()));
                        break;
                    case 4:
                        m9595n.m1036f(new C0436f(str), Integer.valueOf(c0316g.m803y()));
                        break;
                    case 5:
                        m9595n.m1036f(new C0436f(str), Long.valueOf(c0316g.m804z()));
                        break;
                    case 6:
                        C0436f c0436f = new C0436f(str);
                        String m796A = c0316g.m796A();
                        AbstractC5444k.m9027g(m796A, "value.string");
                        m9595n.m1036f(c0436f, m796A);
                        break;
                    case 7:
                        C0436f c0436f2 = new C0436f(str);
                        InterfaceC6177z m785o = c0316g.m797B().m785o();
                        AbstractC5444k.m9027g(m785o, "value.stringSet.stringsList");
                        m9595n.m1036f(c0436f2, AbstractC1147p.m2337w1(m785o));
                        break;
                    case 8:
                        C0436f c0436f3 = new C0436f(str);
                        C6140g m800u = c0316g.m800u();
                        int size = m800u.size();
                        if (size == 0) {
                            bArr = AbstractC6103A.f24614b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m800u.mo10419j(size, bArr2);
                            bArr = bArr2;
                        }
                        AbstractC5444k.m9027g(bArr, "value.bytes.toByteArray()");
                        m9595n.m1036f(c0436f3, bArr);
                        break;
                    case 9:
                        throw new C12329d("Value not set.", null);
                }
            }
            return new C0433c(AbstractC1125G.m2235n0(m9595n.m1031a()), true);
        } catch (C6105C e3) {
            throw new C12329d("Unable to parse preferences proto.", e3);
        }
    }

    /* renamed from: B */
    public static void m7920B(int i8) {
        if (m7929K(i8)) {
            Context context = f19048c;
            if (context != null) {
                AbstractC4587d.m7649k(context, i8, "remove", "");
            } else {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
        }
    }

    /* renamed from: C */
    public static String m7921C(ArrayList arrayList) {
        int i8;
        int i9;
        Integer m12394L0;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (AbstractC5444k.m9023c(((C3052l) obj).f10998m, "catalog.summary")) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return "no catalogue lookups in this window";
        }
        if (arrayList2.isEmpty()) {
            i8 = 0;
        } else {
            int size2 = arrayList2.size();
            i8 = 0;
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                if (AbstractC5444k.m9023c(((C3052l) obj2).f11000o.get("refresh"), "true") && (i8 = i8 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj3 = arrayList2.get(i13);
            i13++;
            if (!AbstractC5444k.m9023c(((C3052l) obj3).f11000o.get("refresh"), "true")) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj4 = arrayList.get(i14);
            i14++;
            if (AbstractC5444k.m9023c(((C3052l) obj4).f10998m, "catalog.availability.changed")) {
                arrayList4.add(obj4);
            }
        }
        if (arrayList.isEmpty()) {
            i9 = 0;
        } else {
            int size5 = arrayList.size();
            i9 = 0;
            int i15 = 0;
            while (i15 < size5) {
                Object obj5 = arrayList.get(i15);
                i15++;
                if (AbstractC5444k.m9023c(((C3052l) obj5).f10998m, "catalog.availability.stored") && (i9 = i9 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size6 = arrayList.size();
        int i16 = 0;
        while (i16 < size6) {
            Object obj6 = arrayList.get(i16);
            i16++;
            if (AbstractC5444k.m9023c(((C3052l) obj6).f10998m, "catalog.availability.row")) {
                arrayList5.add(obj6);
            }
        }
        if (!arrayList5.isEmpty()) {
            int size7 = arrayList5.size();
            int i17 = 0;
            int i18 = 0;
            while (i18 < size7) {
                Object obj7 = arrayList5.get(i18);
                i18++;
                String str = (String) ((C3052l) obj7).f11000o.get("providers");
                if ((((str == null || (m12394L0 = AbstractC7056w.m12394L0(str)) == null) ? -1 : m12394L0.intValue()) >= 0) && (i17 = i17 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
            i10 = i17;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("lookups=" + arrayList3.size());
        if (i8 > 0) {
            sb.append(" (+" + i8 + " refresh)");
        }
        sb.append(" asked=" + m7922D("asked", arrayList3) + " answered=" + m7922D("answered", arrayList3));
        int m7922D = m7922D("fromDisk", arrayList3);
        int m7922D2 = m7922D("fromSeed", arrayList3);
        int m7922D3 = m7922D("fetched", arrayList3);
        StringBuilder m517r = AbstractC0203L.m517r(m7922D, m7922D2, " fromDisk=", " fromSeed=", " fetched=");
        m517r.append(m7922D3);
        sb.append(m517r.toString());
        sb.append('\n');
        StringBuilder m517r2 = AbstractC0203L.m517r(i9, arrayList5.size(), "rows stored=", " read=", " found=");
        m517r2.append(i10);
        sb.append(m517r2.toString());
        if (i9 > 0 && !arrayList5.isEmpty() && i10 == 0) {
            sb.append(" — stored rows are never coming back; the cache is dropping them");
        }
        if (!arrayList4.isEmpty()) {
            sb.append('\n');
            sb.append("answers that changed under a remembered value: " + arrayList4.size());
            for (C3052l c3052l : AbstractC1147p.m2326l1(arrayList4, 8)) {
                sb.append('\n');
                Object obj8 = c3052l.f11000o.get("provider");
                Map map = c3052l.f11000o;
                sb.append("  " + obj8 + " id=" + map.get("anilistId") + " ");
                Object obj9 = map.get("from");
                StringBuilder sb2 = new StringBuilder("from=");
                sb2.append(obj9);
                sb2.append(" ");
                sb.append(sb2.toString());
                sb.append("sub " + map.get("wasSub") + "->" + map.get("nowSub") + " ");
                sb.append("dub " + map.get("wasDub") + "->" + map.get("nowDub"));
            }
        }
        return sb.toString();
    }

    /* renamed from: D */
    public static final int m7922D(String str, ArrayList arrayList) {
        Integer m12394L0;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            String str2 = (String) ((C3052l) obj).f11000o.get(str);
            i8 += (str2 == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) ? 0 : m12394L0.intValue();
        }
        return i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f4  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long m7923E(C0799B c0799b, Map map, long j8) {
        C0911j c0911j;
        Object next;
        AbstractC5444k.m9028h(c0799b, "entry");
        AbstractC5444k.m9028h(map, "upcoming");
        Map map2 = (Map) map.get(Integer.valueOf(c0799b.f2861a));
        double d8 = c0799b.f2864d;
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map2.size()));
            for (Map.Entry entry : map2.entrySet()) {
                linkedHashMap.put(entry.getKey(), Long.valueOf(((Number) entry.getValue()).longValue() + EpisodeMetadataKt.EPISODE_WATCHABLE_AFTER_SEC));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int intValue = ((Number) entry2.getKey()).intValue();
                long longValue = ((Number) entry2.getValue()).longValue();
                if (intValue >= d8 && j8 < longValue) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Iterator it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int intValue2 = ((Number) ((Map.Entry) next).getKey()).intValue();
                    do {
                        Object next2 = it.next();
                        int intValue3 = ((Number) ((Map.Entry) next2).getKey()).intValue();
                        if (intValue2 > intValue3) {
                            next = next2;
                            intValue2 = intValue3;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry3 = (Map.Entry) next;
            if (entry3 != null) {
                c0911j = new C0911j(entry3.getKey(), entry3.getValue());
                if (c0911j != null) {
                    return null;
                }
                int intValue4 = ((Number) c0911j.f3268m).intValue();
                long longValue2 = ((Number) c0911j.f3269n).longValue();
                if (c0799b.f2868h > 0 || d8 < intValue4 - 1) {
                    return null;
                }
                if (d8 < intValue4) {
                    Set set = c0799b.f2871k;
                    if (!set.isEmpty() && !set.contains(Double.valueOf(d8))) {
                        return null;
                    }
                }
                if (AbstractC0802E.m1844j(c0799b, d8) != null) {
                    return null;
                }
                return Long.valueOf(longValue2);
            }
        }
        c0911j = null;
        if (c0911j != null) {
        }
    }

    /* renamed from: F */
    public static void m7924F(int i8, boolean z8) {
        if (m7929K(i8)) {
            Context context = f19048c;
            if (context != null) {
                AbstractC4587d.m7649k(context, i8, "saved", String.valueOf(z8));
            } else {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
        }
    }

    /* renamed from: G */
    public static final void m7925G(JobInfo.Builder builder, NetworkRequest networkRequest) {
        AbstractC5444k.m9028h(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }

    /* renamed from: H */
    public static void m7926H(int i8, String str) {
        AbstractC5444k.m9028h(str, "aniListStatus");
        if (m7929K(i8)) {
            Context context = f19048c;
            if (context != null) {
                AbstractC4587d.m7649k(context, i8, "status", str);
            } else {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
        }
    }

    /* renamed from: I */
    public static final AiringSchedule m7927I(C2623t7 c2623t7) {
        AbstractC5444k.m9028h(c2623t7, "<this>");
        int i8 = c2623t7.f9412a;
        String str = null;
        String str2 = null;
        String str3 = c2623t7.f9419h;
        String str4 = null;
        Integer num = c2623t7.f9420i;
        Integer num2 = null;
        Integer num3 = null;
        String str5 = null;
        Integer num4 = null;
        Integer num5 = null;
        Integer num6 = null;
        Integer num7 = null;
        boolean z8 = c2623t7.f9421j;
        String str6 = null;
        List list = null;
        List list2 = null;
        StudioConnection studioConnection = null;
        NextAiringEpisode nextAiringEpisode = null;
        FuzzyDate fuzzyDate = null;
        FuzzyDate fuzzyDate2 = null;
        Trailer trailer = null;
        MediaRelationConnection mediaRelationConnection = null;
        List list3 = null;
        Integer num8 = null;
        return new AiringSchedule(c2623t7.f9413b, c2623t7.f9414c, new Media(i8, num8, new MediaTitle(c2623t7.f9416e, c2623t7.f9415d, c2623t7.f9417f, (String) null, 8, (AbstractC5439f) null), str, new CoverImage(c2623t7.f9418g, (String) null, (String) null, 6, (AbstractC5439f) null), str2, str3, str4, num, num2, num3, str5, num4, num5, num6, num7, z8, str6, list, list2, studioConnection, nextAiringEpisode, fuzzyDate, fuzzyDate2, trailer, mediaRelationConnection, list3, 134151850, (AbstractC5439f) null));
    }

    /* renamed from: J */
    public static final Media m7928J(C2252S7 c2252s7, int i8) {
        C2331Y7 c2331y7 = c2252s7.f8161a;
        Integer num = c2331y7.f8410a;
        int intValue = num != null ? num.intValue() : i8;
        C2540n8 c2540n8 = c2252s7.f8162b;
        String str = c2540n8.f9157a;
        String str2 = c2540n8.f9158b;
        MediaTitle mediaTitle = new MediaTitle(str, str2, c2540n8.f9159c, str2 == null ? str : str2);
        C2372b8 c2372b8 = c2252s7.f8173m;
        return new Media(intValue, c2331y7.f8411b, mediaTitle, c2252s7.f8169i, new CoverImage(c2372b8.f8551a, (String) null, c2372b8.f8552b, 2, (AbstractC5439f) null), c2372b8.f8553c, c2252s7.f8163c, c2252s7.f8165e, c2252s7.f8166f, c2252s7.f8167g, c2252s7.f8168h, c2252s7.f8164d, c2252s7.f8171k, (Integer) null, c2252s7.f8172l, (Integer) null, false, (String) null, c2252s7.f8170j, (List) null, (StudioConnection) null, (NextAiringEpisode) null, (FuzzyDate) null, (FuzzyDate) null, (Trailer) null, (MediaRelationConnection) null, (List) null, 133931008, (AbstractC5439f) null);
    }

    /* renamed from: K */
    public static boolean m7929K(int i8) {
        if (f19048c == null) {
            return false;
        }
        C12414J c12414j = C12414J.f52388a;
        if (!C12414J.m19656f()) {
            return false;
        }
        C7047n c7047n = AbstractC2209P5.f8035a;
        return i8 >= 0;
    }

    /* renamed from: a */
    public static final C3141o m7930a(C3113J c3113j, InterfaceC3136j interfaceC3136j) {
        boolean z8 = c3113j.m5487b() == 1;
        C3139m c3139m = (C3139m) c3113j.f11146p;
        return new C3141o(m7933d(c3139m, z8, true, interfaceC3136j), m7933d(c3139m, z8, false, interfaceC3136j), z8);
    }

    /* renamed from: b */
    public static final C0911j m7931b(ArrayList arrayList, C4848C c4848c, C6491A c6491a, C0543o c0543o, C0109A c0109a) {
        Object obj;
        if (arrayList.size() <= 0) {
            return new C0911j(null, c0109a.mo350c(c4848c));
        }
        C4876y c4876y = (C4876y) arrayList.get(0);
        c4876y.getClass();
        synchronized (((C2792A) c6491a.f26216p)) {
            try {
                c0543o.getClass();
                C4856e c4856e = new C4856e(c4876y);
                C4855d c4855d = (C4855d) ((C1493c) c6491a.f26214n).m3199b(c4856e);
                if (c4855d == null) {
                    c4855d = (C4855d) ((C4641b) c6491a.f26215o).m7686a(c4856e);
                }
                if (c4855d != null) {
                    obj = c4855d.f19445a;
                } else {
                    try {
                        Typeface m1355b = c0543o.m1355b(c4876y);
                        C6491A.m11260O(c6491a, c4876y, c0543o, m1355b);
                        obj = m1355b;
                    } catch (Exception e3) {
                        throw new IllegalStateException("Unable to load font " + c4876y, e3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            return new C0911j(null, AbstractC5427e.m8907T(c4848c.f19426d, obj, c4876y, c4848c.f19424b, c4848c.f19425c));
        }
        throw new IllegalStateException("Unable to load font " + c4876y);
    }

    /* renamed from: c */
    public static final C3140n m7932c(C3113J c3113j, C3139m c3139m, C3140n c3140n) {
        boolean z8 = c3113j.f11144n;
        int i8 = c3139m.f11242c;
        int i9 = c3139m.f11241b;
        int i10 = z8 ? i9 : i8;
        EnumC0909h enumC0909h = EnumC0909h.f3266o;
        InterfaceC0908g m19506A = AbstractC12295c.m19506A(enumC0909h, new C3144r(c3139m, i10));
        InterfaceC0908g m19506A2 = AbstractC12295c.m19506A(enumC0909h, new C3143q(c3139m, i10, z8 ? i8 : i9, c3113j, m19506A));
        if (1 != c3140n.f11247c) {
            return (C3140n) m19506A2.getValue();
        }
        int i11 = c3139m.f11243d;
        if (i10 == i11) {
            return c3140n;
        }
        C3613I c3613i = (C3613I) c3139m.f11244e;
        if (((Number) m19506A.getValue()).intValue() != c3613i.m6703f(i11)) {
            return (C3140n) m19506A2.getValue();
        }
        int i12 = c3140n.f11246b;
        long m6709l = c3613i.m6709l(i12);
        if (i11 != -1) {
            if (i10 != i11) {
                if (!(z8 ^ (i9 >= i8 && i9 > i8))) {
                }
            }
            return c3139m.m5529a(i10);
        }
        int i13 = C3616L.f13120c;
        return (i12 == ((int) (m6709l >> 32)) || i12 == ((int) (4294967295L & m6709l))) ? (C3140n) m19506A2.getValue() : c3139m.m5529a(i10);
    }

    /* renamed from: d */
    public static final C3140n m7933d(C3139m c3139m, boolean z8, boolean z9, InterfaceC3136j interfaceC3136j) {
        long j8;
        long mo5527a = interfaceC3136j.mo5527a(c3139m, z9 ? c3139m.f11241b : c3139m.f11242c);
        if (z8 ^ z9) {
            int i8 = C3616L.f13120c;
            j8 = mo5527a >> 32;
        } else {
            int i9 = C3616L.f13120c;
            j8 = 4294967295L & mo5527a;
        }
        return c3139m.m5529a((int) j8);
    }

    /* renamed from: e */
    public static final int m7934e(float f8) {
        return (int) Math.ceil(f8);
    }

    /* renamed from: f */
    public static final C3140n m7935f(C3140n c3140n, C3139m c3139m, int i8) {
        return new C3140n(((C3613I) c3139m.f11244e).m6698a(i8), i8, c3140n.f11247c);
    }

    /* renamed from: g */
    public static final int m7936g(float f8) {
        return ((int) (f8 >= 0.0f ? Math.ceil(f8) : Math.floor(f8))) * (-1);
    }

    /* renamed from: h */
    public static Bitmap m7937h(byte[] bArr, int i8, BitmapFactory.Options options, int i9) {
        int i10 = 0;
        int i11 = 1;
        if (i9 != -1) {
            if (options == null) {
                options = new BitmapFactory.Options();
            }
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, i8, options);
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
            for (int max = Math.max(options.outWidth, options.outHeight); max > i9; max /= 2) {
                options.inSampleSize *= 2;
            }
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i8, options);
        if (options != null) {
            options.inSampleSize = 1;
        }
        if (decodeByteArray == null) {
            throw C4670V.m7743a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C1191g c1191g = new C1191g(byteArrayInputStream);
            byteArrayInputStream.close();
            C1187c m2406c = c1191g.m2406c("Orientation");
            if (m2406c != null) {
                try {
                    i11 = m2406c.m2398e(c1191g.f4070f);
                } catch (NumberFormatException unused) {
                }
            }
            switch (i11) {
                case 3:
                case 4:
                    i10 = 180;
                    break;
                case 5:
                case 8:
                    i10 = 270;
                    break;
                case 6:
                case 7:
                    i10 = 90;
                    break;
            }
            if (i10 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i10);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } finally {
        }
    }

    /* renamed from: i */
    public static boolean m7938i(String str, String str2) {
        AbstractC5444k.m9028h(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i8 < str.length()) {
                    char charAt = str.charAt(i8);
                    int i11 = i10 + 1;
                    if (i10 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i9 - 1 == 0 && i10 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i9++;
                    }
                    i8++;
                    i10 = i11;
                } else if (i9 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return AbstractC5444k.m9023c(AbstractC7049p.m12333E1(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final int m7939j(int i8, List list) {
        int size = list.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) >>> 1;
            C3637r c3637r = (C3637r) list.get(i10);
            char c6 = c3637r.f13186b > i8 ? (char) 1 : c3637r.f13187c <= i8 ? (char) 65535 : (char) 0;
            if (c6 < 0) {
                i9 = i10 + 1;
            } else {
                if (c6 <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* renamed from: k */
    public static final int m7940k(int i8, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i9 = 0;
        while (i9 <= size) {
            int i10 = (i9 + size) >>> 1;
            C3637r c3637r = (C3637r) arrayList.get(i10);
            char c6 = c3637r.f13188d > i8 ? (char) 1 : c3637r.f13189e <= i8 ? (char) 65535 : (char) 0;
            if (c6 < 0) {
                i9 = i10 + 1;
            } else {
                if (c6 <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i9 + 1);
    }

    /* renamed from: l */
    public static final int m7941l(ArrayList arrayList, float f8) {
        if (f8 <= 0.0f) {
            return 0;
        }
        if (f8 >= ((C3637r) AbstractC1147p.m2307S0(arrayList)).f13191g) {
            return AbstractC1148q.m2344g0(arrayList);
        }
        int size = arrayList.size() - 1;
        int i8 = 0;
        while (i8 <= size) {
            int i9 = (i8 + size) >>> 1;
            C3637r c3637r = (C3637r) arrayList.get(i9);
            char c6 = c3637r.f13190f > f8 ? (char) 1 : c3637r.f13191g <= f8 ? (char) 65535 : (char) 0;
            if (c6 < 0) {
                i8 = i9 + 1;
            } else {
                if (c6 <= 0) {
                    return i9;
                }
                size = i9 - 1;
            }
        }
        return -(i8 + 1);
    }

    /* renamed from: m */
    public static final void m7942m(ArrayList arrayList, long j8, InterfaceC5042c interfaceC5042c) {
        int size = arrayList.size();
        for (int m7939j = m7939j(C3616L.m6720e(j8), arrayList); m7939j < size; m7939j++) {
            C3637r c3637r = (C3637r) arrayList.get(m7939j);
            if (c3637r.f13186b >= C3616L.m6719d(j8)) {
                return;
            }
            if (c3637r.f13186b != c3637r.f13187c) {
                interfaceC5042c.mo350c(c3637r);
            }
        }
    }

    /* renamed from: n */
    public static final float m7943n(int i8, int i9, float[] fArr) {
        return fArr[((i8 - i9) * 2) + 1];
    }

    /* renamed from: o */
    public static final C11428g m7944o() {
        C11428g c11428g = f19051f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Clear", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 6.41f);
        c5144k0.m8411o(17.59f, 5.0f);
        c5144k0.m8411o(12.0f, 10.59f);
        c5144k0.m8411o(6.41f, 5.0f);
        c5144k0.m8411o(5.0f, 6.41f);
        c5144k0.m8411o(10.59f, 12.0f);
        c5144k0.m8411o(5.0f, 17.59f);
        c5144k0.m8411o(6.41f, 19.0f);
        c5144k0.m8411o(12.0f, 13.41f);
        c5144k0.m8411o(17.59f, 19.0f);
        c5144k0.m8411o(19.0f, 17.59f);
        c5144k0.m8411o(13.41f, 12.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19051f = m18651b;
        return m18651b;
    }

    /* renamed from: p */
    public static int m7945p(Context context) {
        float fraction;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean z8 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(z8 ? R.dimen.mr_dialog_fixed_width_minor : R.dimen.mr_dialog_fixed_width_major, typedValue, true);
        int i8 = typedValue.type;
        if (i8 == 5) {
            fraction = typedValue.getDimension(displayMetrics);
        } else {
            if (i8 != 6) {
                return -2;
            }
            int i9 = displayMetrics.widthPixels;
            fraction = typedValue.getFraction(i9, i9);
        }
        return (int) fraction;
    }

    /* renamed from: q */
    public static final C11428g m7946q() {
        C11428g c11428g = f19052g;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.FastForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(4.0f, 18.0f);
        c5144k0.m8412p(8.5f, -6.0f);
        AbstractC0165m.m380C(c5144k0, 4.0f, 6.0f, 12.0f);
        c5144k0.m8413q(13.0f, 6.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8412p(8.5f, -6.0f);
        c5144k0.m8411o(13.0f, 6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19052g = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static final C11428g m7947r() {
        C11428g c11428g = f19058m;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 22.0f);
        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m504e.m8410n(-4.0f);
        m504e.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(18.0f, 16.0f);
        m504e.m8421y(-5.0f);
        m504e.m8407k(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
        m504e.m8411o(13.5f, 4.0f);
        m504e.m8407k(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        m504e.m8415s(-1.5f, 0.67f, -1.5f, 1.5f);
        m504e.m8421y(0.68f);
        m504e.m8406j(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
        m504e.m8421y(5.0f);
        m504e.m8412p(-2.0f, 2.0f);
        m504e.m8421y(1.0f);
        m504e.m8410n(16.0f);
        m504e.m8421y(-1.0f);
        m504e.m8412p(-2.0f, -2.0f);
        m504e.m8405i();
        m504e.m8413q(16.0f, 17.0f);
        m504e.m8411o(8.0f, 17.0f);
        m504e.m8421y(-6.0f);
        m504e.m8407k(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
        m504e.m8415s(4.0f, 2.02f, 4.0f, 4.5f);
        m504e.m8421y(6.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19058m = m18651b;
        return m18651b;
    }

    /* renamed from: s */
    public static final int[] m7948s(C3721A c3721a, Layout layout, C0178b c0178b, RectF rectF, int i8, C0236j c0236j) {
        InterfaceC4038e c4036c;
        int i9;
        if (i8 == 1) {
            c4036c = new C11272S(c3721a.f13506e.getText(), 16, c3721a.m6890j());
        } else {
            CharSequence text = c3721a.f13506e.getText();
            c4036c = Build.VERSION.SDK_INT >= 29 ? new C4036c(text, c3721a.f13502a) : new C4037d(text);
        }
        InterfaceC4038e interfaceC4038e = c4036c;
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > c3721a.m6885e(lineForVertical) && (lineForVertical = lineForVertical + 1) >= c3721a.f13507f) {
            return null;
        }
        int i10 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < c3721a.m6887g(0)) {
            return null;
        }
        int m7950u = m7950u(c3721a, layout, c0178b, i10, rectF, interfaceC4038e, c0236j, true);
        while (true) {
            i9 = i10;
            if (m7950u != -1 || i9 >= lineForVertical2) {
                break;
            }
            i10 = i9 + 1;
            m7950u = m7950u(c3721a, layout, c0178b, i10, rectF, interfaceC4038e, c0236j, true);
        }
        if (m7950u == -1) {
            return null;
        }
        int m7950u2 = m7950u(c3721a, layout, c0178b, lineForVertical2, rectF, interfaceC4038e, c0236j, false);
        while (m7950u2 == -1 && i9 < lineForVertical2) {
            int i11 = lineForVertical2 - 1;
            m7950u2 = m7950u(c3721a, layout, c0178b, i11, rectF, interfaceC4038e, c0236j, false);
            lineForVertical2 = i11;
        }
        if (m7950u2 == -1) {
            return null;
        }
        return new int[]{interfaceC4038e.mo2747b(m7950u + 1), interfaceC4038e.mo2748e(m7950u2 - 1)};
    }

    /* renamed from: t */
    public static final C11428g m7949t() {
        C11428g c11428g = f19056k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(6.0f, 6.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8411o(6.0f, 18.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(9.5f, 12.0f);
        c5144k0.m8412p(8.5f, 6.0f);
        c5144k0.m8411o(18.0f, 6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f19056k = m18651b;
        return m18651b;
    }

    /* renamed from: u */
    public static final int m7950u(C3721A c3721a, Layout layout, C0178b c0178b, int i8, RectF rectF, InterfaceC4038e interfaceC4038e, C0236j c0236j, boolean z8) {
        C3735m[] c3735mArr;
        int i9;
        int i10;
        C3735m[] c3735mArr2;
        int i11;
        int i12;
        int mo2748e;
        int i13;
        int i14;
        int mo2747b;
        Bidi createLineBidi;
        boolean z9;
        int i15;
        float m5536a;
        float m5536a2;
        float f8;
        int lineTop = layout.getLineTop(i8);
        int lineBottom = layout.getLineBottom(i8);
        int lineStart = layout.getLineStart(i8);
        int lineEnd = layout.getLineEnd(i8);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i16 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i16];
        Layout layout2 = c3721a.f13506e;
        int lineStart2 = layout2.getLineStart(i8);
        int m6886f = c3721a.m6886f(i8);
        if (i16 < (m6886f - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        C3161i c3161i = new C3161i(c3721a);
        boolean z10 = layout2.getParagraphDirection(i8) == 1;
        int i17 = 0;
        while (lineStart2 < m6886f) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (!z10 || isRtlCharAt) {
                z9 = z10;
                if (z9 && isRtlCharAt) {
                    i15 = i17;
                    f8 = c3161i.m5536a(lineStart2, false, false, false);
                    m5536a = c3161i.m5536a(lineStart2 + 1, true, true, false);
                } else {
                    i15 = i17;
                    if (isRtlCharAt) {
                        m5536a2 = c3161i.m5536a(lineStart2, false, false, true);
                        m5536a = c3161i.m5536a(lineStart2 + 1, true, true, true);
                    } else {
                        m5536a = c3161i.m5536a(lineStart2, false, false, false);
                        m5536a2 = c3161i.m5536a(lineStart2 + 1, true, true, false);
                    }
                    f8 = m5536a2;
                }
            } else {
                z9 = z10;
                m5536a = c3161i.m5536a(lineStart2, false, false, true);
                f8 = c3161i.m5536a(lineStart2 + 1, true, true, true);
                i15 = i17;
            }
            fArr[i15] = m5536a;
            fArr[i15 + 1] = f8;
            i17 = i15 + 2;
            lineStart2++;
            z10 = z9;
        }
        Layout layout3 = (Layout) c0178b.f634o;
        int lineStart3 = layout3.getLineStart(i8);
        int lineEnd2 = layout3.getLineEnd(i8);
        int m444o = c0178b.m444o(lineStart3, false);
        int m446q = c0178b.m446q(m444o);
        int i18 = lineStart3 - m446q;
        int i19 = lineEnd2 - m446q;
        Bidi m431b = c0178b.m431b(m444o);
        if (m431b == null || (createLineBidi = m431b.createLineBidi(i18, i19)) == null) {
            C3735m c3735m = new C3735m(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3));
            i9 = 0;
            c3735mArr = new C3735m[]{c3735m};
        } else {
            int runCount = createLineBidi.getRunCount();
            c3735mArr = new C3735m[runCount];
            int i20 = 0;
            while (i20 < runCount) {
                int i21 = runCount;
                c3735mArr[i20] = new C3735m(createLineBidi.getRunStart(i20) + lineStart3, createLineBidi.getRunLimit(i20) + lineStart3, createLineBidi.getRunLevel(i20) % 2 == 1);
                i20++;
                runCount = i21;
            }
            i9 = 0;
        }
        C6432d c6434f = z8 ? new C6434f(i9, c3735mArr.length - 1, 1) : new C6432d(c3735mArr.length - 1, i9, -1);
        int i22 = c6434f.f25935m;
        int i23 = c6434f.f25936n;
        int i24 = c6434f.f25937o;
        if ((i24 <= 0 || i22 > i23) && (i24 >= 0 || i23 > i22)) {
            return -1;
        }
        while (true) {
            C3735m c3735m2 = c3735mArr[i22];
            boolean z11 = c3735m2.f13533c;
            int i25 = c3735m2.f13531a;
            int i26 = c3735m2.f13532b;
            float f9 = z11 ? fArr[((i26 - 1) - lineStart) * 2] : fArr[(i25 - lineStart) * 2];
            float m7943n = z11 ? m7943n(i25, lineStart, fArr) : m7943n(i26 - 1, lineStart, fArr);
            boolean z12 = c3735m2.f13533c;
            if (z8) {
                float f10 = rectF.left;
                if (m7943n >= f10) {
                    i10 = i24;
                    float f11 = rectF.right;
                    if (f9 <= f11) {
                        if ((z12 || f10 > f9) && (!z12 || f11 < m7943n)) {
                            int i27 = i25;
                            int i28 = i26;
                            while (true) {
                                i13 = i28;
                                if (i28 - i27 <= 1) {
                                    break;
                                }
                                int i29 = (i13 + i27) / 2;
                                float f12 = fArr[(i29 - lineStart) * 2];
                                if ((z12 || f12 <= rectF.left) && (!z12 || f12 >= rectF.right)) {
                                    i28 = i13;
                                    i27 = i29;
                                } else {
                                    i28 = i29;
                                }
                            }
                            i14 = z12 ? i13 : i27;
                        } else {
                            i14 = i25;
                        }
                        int mo2748e2 = interfaceC4038e.mo2748e(i14);
                        if (mo2748e2 != -1 && (mo2747b = interfaceC4038e.mo2747b(mo2748e2)) < i26) {
                            if (mo2747b >= i25) {
                                i25 = mo2747b;
                            }
                            if (mo2748e2 > i26) {
                                mo2748e2 = i26;
                            }
                            c3735mArr2 = c3735mArr;
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i30 = mo2748e2;
                            while (true) {
                                rectF2.left = z12 ? fArr[((i30 - 1) - lineStart) * 2] : fArr[(i25 - lineStart) * 2];
                                rectF2.right = z12 ? m7943n(i25, lineStart, fArr) : m7943n(i30 - 1, lineStart, fArr);
                                if (((Boolean) c0236j.mo3i(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                i25 = interfaceC4038e.mo2749n(i25);
                                if (i25 == -1 || i25 >= i26) {
                                    break;
                                }
                                i30 = interfaceC4038e.mo2748e(i25);
                                if (i30 > i26) {
                                    i30 = i26;
                                }
                            }
                            i25 = -1;
                        }
                    }
                } else {
                    i10 = i24;
                }
                c3735mArr2 = c3735mArr;
                i25 = -1;
            } else {
                i10 = i24;
                c3735mArr2 = c3735mArr;
                float f13 = rectF.left;
                if (m7943n >= f13) {
                    float f14 = rectF.right;
                    if (f9 <= f14) {
                        if ((z12 || f14 < m7943n) && (!z12 || f13 > f9)) {
                            int i31 = i25;
                            i12 = i26;
                            for (int i32 = 1; i12 - i31 > i32; i32 = 1) {
                                int i33 = (i12 + i31) / 2;
                                float f15 = fArr[(i33 - lineStart) * 2];
                                if ((z12 || f15 <= rectF.right) && (!z12 || f15 >= rectF.left)) {
                                    i31 = i33;
                                } else {
                                    i12 = i33;
                                }
                            }
                            if (!z12) {
                                i12 = i31;
                            }
                        } else {
                            i12 = i26 - 1;
                        }
                        int mo2747b2 = interfaceC4038e.mo2747b(i12 + 1);
                        if (mo2747b2 != -1 && (mo2748e = interfaceC4038e.mo2748e(mo2747b2)) > i25) {
                            if (mo2747b2 < i25) {
                                mo2747b2 = i25;
                            }
                            if (mo2748e <= i26) {
                                i26 = mo2748e;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i34 = mo2747b2;
                            while (true) {
                                rectF3.left = z12 ? fArr[((i26 - 1) - lineStart) * 2] : fArr[(i34 - lineStart) * 2];
                                rectF3.right = z12 ? m7943n(i34, lineStart, fArr) : m7943n(i26 - 1, lineStart, fArr);
                                if (((Boolean) c0236j.mo3i(rectF3, rectF)).booleanValue()) {
                                    i11 = i26;
                                    break;
                                }
                                i26 = interfaceC4038e.mo2750o(i26);
                                if (i26 == -1 || i26 <= i25) {
                                    break;
                                }
                                i34 = interfaceC4038e.mo2747b(i26);
                                if (i34 < i25) {
                                    i34 = i25;
                                }
                            }
                        } else {
                            i11 = -1;
                        }
                        i25 = i11;
                    }
                }
                i11 = -1;
                i25 = i11;
            }
            if (i25 >= 0) {
                return i25;
            }
            if (i22 == i23) {
                return -1;
            }
            i22 += i10;
            i24 = i10;
            c3735mArr = c3735mArr2;
        }
    }

    /* renamed from: v */
    public static void m7951v(MiruroApp miruroApp) {
        f19048c = miruroApp.getApplicationContext();
    }

    /* renamed from: w */
    public static final boolean m7952w(Throwable th) {
        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC6904o.m12207t0(th, new C2601s(0)), C2615t.f9385m));
        while (c6897h.hasNext()) {
            int i8 = ((C2035D) c6897h.next()).f7373m;
            if (500 <= i8 && i8 < 600) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public static final List m7953x() {
        Object m7903z;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            AbstractC5444k.m9027g(networkInterfaces, "getNetworkInterfaces(...)");
            m7903z = AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(new C6900k(AbstractC6904o.m12205r0(AbstractC6904o.m12202o0(new C1150s(networkInterfaces)), new C0153a(17)), new C0153a(18), C6908s.f27715u), new C0153a(19)));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        return (List) m7903z;
    }

    /* renamed from: y */
    public static final String m7954y(int i8) {
        return i8 != 0 ? i8 != 3 ? i8 != 4 ? AbstractC10303E.m16467u(i8, "code ") : "MAX_LIMIT" : "ALREADY_ACTIVE" : "INTERNAL_ERROR";
    }

    /* renamed from: z */
    public static void m7955z(int i8, int i9) {
        if (i9 <= 0 || !m7929K(i8)) {
            return;
        }
        Context context = f19048c;
        if (context != null) {
            AbstractC4587d.m7649k(context, i8, "progress", String.valueOf(i9));
        } else {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
    }
}
