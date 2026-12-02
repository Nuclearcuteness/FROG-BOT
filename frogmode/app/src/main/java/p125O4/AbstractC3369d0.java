package p125O4;

import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0916o;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2294V9;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p300i5.AbstractC7939O5;
import p322k7.AbstractC9502Z;
import p322k7.C9528m0;
import p442z0.AbstractC12295c;

/* renamed from: O4.d0 */
/* loaded from: classes3.dex */
public abstract class AbstractC3369d0 {

    /* renamed from: a */
    public static final C9528m0 f12144a = AbstractC9502Z.m15748b(null);

    /* renamed from: b */
    public static final C7047n f12145b = new C7047n("(?:en|eng)(?:[-_][a-z0-9]{2,8})*");

    /* renamed from: c */
    public static final C7047n f12146c = new C7047n("english(?:\\s*\\((?:us|uk|united states|united kingdom|original)\\))?(?:\\s+(?:audio|dub(?:bed)?|original|stereo|surround|[257]\\.1))*");

    /* renamed from: d */
    public static final Set f12147d = AbstractC1130L.m2244W("", "und", "zxx", "default", "auto", "unknown", "undefined", "undetermined");

    /* renamed from: e */
    public static final C0916o f12148e = AbstractC12295c.m19507B(new C2294V9(11));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* renamed from: a */
    public static final List m6018a(List list) {
        Iterable iterable;
        Object obj;
        AbstractC5444k.m9028h(list, "streams");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (m6023f(((StreamItem) obj2).getAudio())) {
                arrayList.add(obj2);
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C3364c0(0));
        if (m2324j1.isEmpty()) {
            return C1157z.f3959m;
        }
        if (m6022e(((StreamItem) AbstractC1147p.m2299K0(m2324j1)).getAudio())) {
            iterable = new ArrayList();
            for (Object obj3 : m2324j1) {
                if (!m6022e(((StreamItem) obj3).getAudio())) {
                    break;
                }
                iterable.add(obj3);
            }
        } else {
            iterable = m2324j1;
        }
        Iterator it = iterable.iterator();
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
        if (streamItem == null) {
            streamItem = (StreamItem) AbstractC1147p.m2299K0(iterable);
        }
        List<StreamItem> list2 = m2324j1;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        for (StreamItem streamItem2 : list2) {
            boolean z8 = streamItem2 == streamItem;
            if (streamItem2.isActive() != z8) {
                streamItem2 = streamItem2.copy((r32 & 1) != 0 ? streamItem2.url : null, (r32 & 2) != 0 ? streamItem2.type : null, (r32 & 4) != 0 ? streamItem2.quality : null, (r32 & 8) != 0 ? streamItem2.audio : null, (r32 & 16) != 0 ? streamItem2.referer : null, (r32 & 32) != 0 ? streamItem2.isActive : z8, (r32 & 64) != 0 ? streamItem2.width : null, (r32 & 128) != 0 ? streamItem2.height : null, (r32 & 256) != 0 ? streamItem2.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem2.headers : null, (r32 & 1024) != 0 ? streamItem2.avoidCronet : false, (r32 & 2048) != 0 ? streamItem2.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem2.clipEndMs : null, (r32 & 8192) != 0 ? streamItem2.verifiedFile : null);
            }
            arrayList2.add(streamItem2);
        }
        return arrayList2;
    }

    /* renamed from: b */
    public static final boolean m6019b(String str, String str2, boolean z8) {
        if (str == null) {
            str = "";
        }
        String obj = AbstractC7049p.m12333E1(str).toString();
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        Set set = f12147d;
        if (!set.contains(m516q)) {
            return m6022e(m516q);
        }
        if (m6022e(str2)) {
            return true;
        }
        if (str2 == null) {
            str2 = "";
        }
        String obj2 = AbstractC7049p.m12333E1(str2).toString();
        AbstractC5444k.m9027g(locale, "ROOT");
        String lowerCase = obj2.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (z8) {
            return set.contains(lowerCase) || AbstractC1130L.m2244W("audio", "stereo", "mono").contains(lowerCase);
        }
        return false;
    }

    /* renamed from: c */
    public static final C9528m0 m6020c() {
        return f12144a;
    }

    /* renamed from: d */
    public static final boolean m6021d(String str) {
        return AbstractC1147p.m2294F0(AbstractC1130L.m2244W("sub", "ssub", "hsub", "softsub", "hardsub"), str);
    }

    /* renamed from: e */
    public static final boolean m6022e(String str) {
        if (str == null) {
            str = "";
        }
        String obj = AbstractC7049p.m12333E1(str).toString();
        Locale locale = Locale.ROOT;
        String m516q = AbstractC0203L.m516q(locale, "ROOT", obj, locale, "toLowerCase(...)");
        return f12145b.m12325e(m516q) || f12146c.m12325e(m516q);
    }

    /* renamed from: f */
    public static final boolean m6023f(String str) {
        String m13569b;
        return m6022e(str) || (m13569b = AbstractC7939O5.m13569b(str)) == null || m13569b.equals("English") || !((Set) f12148e.getValue()).contains(m13569b);
    }
}
