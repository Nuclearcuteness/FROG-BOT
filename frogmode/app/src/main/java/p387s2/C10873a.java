package p387s2;

import p157S2.C4041b;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p182V2.C4892a;
import p188W.AbstractC5147m;
import p191W2.C5229h;
import p209Y2.C5742c;

/* renamed from: s2.a */
/* loaded from: classes3.dex */
public final class C10873a {

    /* renamed from: a */
    public static final C10873a f46270a = new C10873a();

    /* renamed from: a */
    public final AbstractC4881d m17554a(C4711s c4711s) {
        String str = c4711s.f18564n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new C4041b(0);
                case "application/x-icy":
                    return new C4892a();
                case "application/id3":
                    return new C5229h(null);
                case "application/x-emsg":
                    return new C4041b(1);
                case "application/x-scte35":
                    return new C5742c();
            }
        }
        throw new IllegalArgumentException(AbstractC5147m.m8427F("Attempted to create decoder for unsupported MIME type: ", str));
    }

    /* renamed from: b */
    public final boolean m17555b(C4711s c4711s) {
        String str = c4711s.f18564n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
