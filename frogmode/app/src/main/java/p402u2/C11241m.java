package p402u2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.chromium.net.C10375b;
import p003A2.C0047P;
import p189W0.C5179E;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8306E;
import p301i6.C8315N;
import p301i6.C8319S;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p301i6.C8371w;
import p301i6.C8375y;

/* renamed from: u2.m */
/* loaded from: classes3.dex */
public final class C11241m {

    /* renamed from: a */
    public final C8319S f47802a;

    static {
        new C11241m(new C10375b(14));
    }

    public C11241m(C10375b c10375b) {
        C8319S c8319s;
        C8375y c8375y = (C8375y) ((C5179E) c10375b.f44270n).f20878n;
        if (c8375y == null) {
            c8319s = C8306E.f35891q;
        } else {
            Collection entrySet = c8375y.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                c8319s = C8306E.f35891q;
            } else {
                C8371w c8371w = (C8371w) entrySet;
                C0047P c0047p = new C0047P(c8371w.f36023n.size(), 11);
                Iterator it = c8371w.iterator();
                int i8 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    C8354n0 m13918i = ((C8315N) entry.getValue()).m13918i();
                    c0047p.mo96C(key, m13918i);
                    i8 += m13918i.f35982p;
                }
                c8319s = new C8319S((C8364s0) c0047p.mo106c(), i8);
            }
        }
        this.f47802a = c8319s;
    }

    /* renamed from: a */
    public static String m18452a(String str) {
        return AbstractC6581D.m11792q(str, "Accept") ? "Accept" : AbstractC6581D.m11792q(str, "Allow") ? "Allow" : AbstractC6581D.m11792q(str, "Authorization") ? "Authorization" : AbstractC6581D.m11792q(str, "Bandwidth") ? "Bandwidth" : AbstractC6581D.m11792q(str, "Blocksize") ? "Blocksize" : AbstractC6581D.m11792q(str, "Cache-Control") ? "Cache-Control" : AbstractC6581D.m11792q(str, "Connection") ? "Connection" : AbstractC6581D.m11792q(str, "Content-Base") ? "Content-Base" : AbstractC6581D.m11792q(str, "Content-Encoding") ? "Content-Encoding" : AbstractC6581D.m11792q(str, "Content-Language") ? "Content-Language" : AbstractC6581D.m11792q(str, "Content-Length") ? "Content-Length" : AbstractC6581D.m11792q(str, "Content-Location") ? "Content-Location" : AbstractC6581D.m11792q(str, "Content-Type") ? "Content-Type" : AbstractC6581D.m11792q(str, "CSeq") ? "CSeq" : AbstractC6581D.m11792q(str, "Date") ? "Date" : AbstractC6581D.m11792q(str, "Expires") ? "Expires" : AbstractC6581D.m11792q(str, "Location") ? "Location" : AbstractC6581D.m11792q(str, "Proxy-Authenticate") ? "Proxy-Authenticate" : AbstractC6581D.m11792q(str, "Proxy-Require") ? "Proxy-Require" : AbstractC6581D.m11792q(str, "Public") ? "Public" : AbstractC6581D.m11792q(str, "Range") ? "Range" : AbstractC6581D.m11792q(str, "RTP-Info") ? "RTP-Info" : AbstractC6581D.m11792q(str, "RTCP-Interval") ? "RTCP-Interval" : AbstractC6581D.m11792q(str, "Scale") ? "Scale" : AbstractC6581D.m11792q(str, "Session") ? "Session" : AbstractC6581D.m11792q(str, "Speed") ? "Speed" : AbstractC6581D.m11792q(str, "Supported") ? "Supported" : AbstractC6581D.m11792q(str, "Timestamp") ? "Timestamp" : AbstractC6581D.m11792q(str, "Transport") ? "Transport" : AbstractC6581D.m11792q(str, "User-Agent") ? "User-Agent" : AbstractC6581D.m11792q(str, "Via") ? "Via" : AbstractC6581D.m11792q(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    /* renamed from: b */
    public final String m18453b(String str) {
        AbstractC8318Q m13930d = this.f47802a.m13930d(m18452a(str));
        if (m13930d.isEmpty()) {
            return null;
        }
        return (String) AbstractC8367u.m13987p(m13930d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11241m) {
            return this.f47802a.equals(((C11241m) obj).f47802a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47802a.hashCode();
    }
}
