package p125O4;

import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.net.URLEncoder;
import java.util.Locale;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: O4.N1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3304N1 {

    /* renamed from: a */
    public static final C7047n f11881a = new C7047n("(?:^|/)segment-(\\d+)-", EnumC7048o.f28389n);

    /* renamed from: a */
    public static final StreamItem m5859a(StreamItem streamItem, String str) {
        StreamItem copy;
        AbstractC5444k.m9028h(streamItem, "stream");
        AbstractC5444k.m9028h(str, "fileName");
        if (!streamItem.isHls()) {
            return null;
        }
        String m12374w1 = AbstractC7049p.m12374w1(streamItem.getUrl(), "://", "");
        if (m12374w1.length() == 0) {
            return null;
        }
        String url = streamItem.getUrl();
        String m12377z1 = AbstractC7049p.m12377z1(url, "://", url);
        String m12376y1 = AbstractC7049p.m12376y1('/', m12374w1, m12374w1);
        String substring = m12374w1.substring(m12376y1.length());
        AbstractC5444k.m9027g(substring, "substring(...)");
        String m12376y12 = AbstractC7049p.m12376y1('?', substring, substring);
        String m12376y13 = AbstractC7049p.m12376y1('#', m12376y12, m12376y12);
        String lowerCase = m12376y1.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (!AbstractC7056w.m12391I0(lowerCase, "vault-", false) || !AbstractC7056w.m12391I0(m12376y13, "/stream/", false) || !AbstractC7056w.m12383A0(m12376y13, "/uwu.m3u8", false)) {
            return null;
        }
        String m12364m1 = AbstractC7049p.m12364m1(m12376y13, "/uwu.m3u8");
        int m12352a1 = AbstractC7049p.m12352a1(m12364m1, "/stream/", 0, false, 2);
        if (m12352a1 >= 0) {
            m12364m1 = AbstractC7049p.m12366o1(m12364m1, m12352a1, 8 + m12352a1, "/mp4/").toString();
        }
        String encode = URLEncoder.encode(str, "UTF-8");
        AbstractC5444k.m9027g(encode, "encode(...)");
        copy = streamItem.copy((r32 & 1) != 0 ? streamItem.url : m12377z1 + "://" + m12376y1 + m12364m1 + "?file=" + AbstractC7056w.m12388F0(encode, "+", "%20", false), (r32 & 2) != 0 ? streamItem.type : "mp4", (r32 & 4) != 0 ? streamItem.quality : null, (r32 & 8) != 0 ? streamItem.audio : null, (r32 & 16) != 0 ? streamItem.referer : null, (r32 & 32) != 0 ? streamItem.isActive : false, (r32 & 64) != 0 ? streamItem.width : null, (r32 & 128) != 0 ? streamItem.height : null, (r32 & 256) != 0 ? streamItem.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem.headers : null, (r32 & 1024) != 0 ? streamItem.avoidCronet : false, (r32 & 2048) != 0 ? streamItem.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem.clipEndMs : null, (r32 & 8192) != 0 ? streamItem.verifiedFile : null);
        return copy;
    }
}
