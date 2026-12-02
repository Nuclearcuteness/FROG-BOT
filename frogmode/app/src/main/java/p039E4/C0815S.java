package p039E4;

import com.anilili.data.model.Media;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7056w;

/* renamed from: E4.S */
/* loaded from: classes3.dex */
public final class C0815S {
    /* renamed from: a */
    public static C0816T m1879a(Media media, String str, int i8, double d8, boolean z8) {
        AbstractC5444k.m9028h(media, "media");
        AbstractC5444k.m9028h(str, "status");
        Integer idMal = media.getIdMal();
        if (idMal == null) {
            return null;
        }
        int intValue = idMal.intValue();
        Integer episodes = media.getEpisodes();
        if (str.equals("Completed") && i8 <= 0 && episodes != null) {
            i8 = episodes.intValue();
        }
        int i9 = i8;
        String preferred = media.getTitle().getPreferred();
        String format = media.getFormat();
        Double valueOf = d8 > 0.0d ? Double.valueOf(d8) : null;
        return new C0816T(intValue, preferred, format, episodes, i9, valueOf != null ? AbstractC5779a.m9569L(valueOf.doubleValue()) : 0, str, z8);
    }

    /* renamed from: b */
    public static String m1880b(String str) {
        return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false), "'", "&apos;", false);
    }
}
