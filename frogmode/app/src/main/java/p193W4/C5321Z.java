package p193W4;

import java.net.URI;
import p041E6.C0913l;
import p050F6.C1127I;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p293h7.InterfaceC7631D;

/* renamed from: W4.Z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5321Z implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21534m = 0;

    /* renamed from: n */
    public final /* synthetic */ C5359i2 f21535n;

    public /* synthetic */ C5321Z(C5359i2 c5359i2) {
        this.f21535n = c5359i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        if (((java.lang.Boolean) r3).booleanValue() == false) goto L30;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        Object m7903z;
        Object m7903z2;
        C5359i2 c5359i2 = this.f21535n;
        boolean z8 = true;
        switch (this.f21534m) {
            case 0:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "row");
                try {
                    m7903z = new URI(c5359i2.f21756b).resolve((String) ((C1127I) c7045l.m12317a()).get(1)).toString();
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                String str = (String) m7903z;
                if (str == null || !AbstractC7056w.m12391I0(str, "https://", false)) {
                    return null;
                }
                C5257D0 c5257d0 = C5257D0.f21180a;
                String m8764l = C5257D0.m8764l((String) ((C1127I) c7045l.m12317a()).get(2));
                if (AbstractC7049p.m12354c1(m8764l)) {
                    m8764l = "Chapter";
                }
                return new C5411w(m8764l, str);
            default:
                String str2 = (String) obj;
                if (!AbstractC7056w.m12391I0(str2, "https://cdn.onepiecechapters.com/", false) && !AbstractC7056w.m12391I0(str2, "https://scans-hot.planeptune.us/", false) && !AbstractC7056w.m12391I0(str2, "https://scans.planeptune.us/", false) && !AbstractC7056w.m12391I0(str2, "https://official.lowee.us/", false)) {
                    if (AbstractC5444k.m9023c(c5359i2.f21757c, "park")) {
                        try {
                            String host = new URI(str2).getHost();
                            m7903z2 = Boolean.valueOf(host != null && AbstractC7056w.m12383A0(host, ".cubbta.club", false));
                        } catch (Throwable th2) {
                            m7903z2 = AbstractC4759u.m7903z(th2);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = obj2;
                        }
                        break;
                    }
                    if (!AbstractC5444k.m9023c(c5359i2.f21757c, "read") || !AbstractC7056w.m12391I0(str2, "https://www.mangaread.org/wp-content/uploads/WP-manga/", false)) {
                        z8 = false;
                    }
                }
                return Boolean.valueOf(z8);
        }
    }

    public /* synthetic */ C5321Z(C5359i2 c5359i2, InterfaceC7631D interfaceC7631D) {
        this.f21535n = c5359i2;
    }
}
