package p320k5;

import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLException;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p109M4.C3057n0;
import p172U1.C4672X;
import p188W.C5115V0;
import p195W6.AbstractC5444k;
import p225a2.C5901y;
import p239b5.C6365P;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: k5.h2 */
/* loaded from: classes3.dex */
public abstract class AbstractC9300h2 {

    /* renamed from: a */
    public static final C5115V0 f39203a = new C5115V0(new C6365P(26));

    /* renamed from: b */
    public static final C7047n f39204b = new C7047n("(?:HTTP\\s+|response code:\\s*|/h)(\\d{3})\\b", EnumC7048o.f28389n);

    /* renamed from: a */
    public static final void m15450a(String str, String str2, EnumC9266d8 enumC9266d8) {
        AbstractC5444k.m9028h(str2, "provider");
        C3057n0.m5402f(C3057n0.f11008a, "source", "frog.issue", AbstractC1125G.m2226e0(new C0911j("area", str), new C0911j("provider", str2), new C0911j("issue", enumC9266d8.name())), 8);
    }

    /* renamed from: b */
    public static final EnumC9266d8 m15451b(Throwable th) {
        Integer num;
        String message;
        String str;
        AbstractC5444k.m9028h(th, "error");
        List<Throwable> m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C9023D1(6)), 8));
        Iterator it = m12199B0.iterator();
        while (true) {
            if (!it.hasNext()) {
                num = null;
                break;
            }
            Throwable th2 = (Throwable) it.next();
            C9126O5 c9126o5 = th2 instanceof C9126O5 ? (C9126O5) th2 : null;
            if (c9126o5 != null) {
                num = Integer.valueOf(c9126o5.f38339m);
            } else {
                C5901y c5901y = th2 instanceof C5901y ? (C5901y) th2 : null;
                if (c5901y != null) {
                    num = Integer.valueOf(c5901y.f23223q);
                } else {
                    String message2 = th2.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    C7045l m12323b = f39204b.m12323b(message2, 0);
                    num = (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12394L0(str);
                }
            }
            if (num != null) {
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12199B0) {
            if (obj instanceof C4672X) {
                arrayList.add(obj);
            }
        }
        C4672X c4672x = (C4672X) AbstractC1147p.m2301M0(arrayList);
        Integer valueOf = c4672x != null ? Integer.valueOf(c4672x.f18252m) : null;
        if (valueOf == null || valueOf.intValue() != 1000001) {
            boolean z8 = m12199B0 instanceof Collection;
            if (!z8 || !m12199B0.isEmpty()) {
                Iterator it2 = m12199B0.iterator();
                while (it2.hasNext()) {
                    String message3 = ((Throwable) it2.next()).getMessage();
                    if (message3 == null) {
                        message3 = "";
                    }
                    if (AbstractC7049p.m12340O0(message3, "No verified English audio is available.", true)) {
                    }
                }
            }
            if (AbstractC1147p.m2294F0(AbstractC1130L.m2244W(401, 403, 451), num) || (valueOf != null && new C6434f(6000, 6999, 1).m11008h(valueOf.intValue()))) {
                return EnumC9266d8.f39054o;
            }
            if ((num != null && num.intValue() == 404) || (num != null && num.intValue() == 410)) {
                return EnumC9266d8.f39053n;
            }
            if (num != null && num.intValue() == 429) {
                return EnumC9266d8.f39055p;
            }
            if (num != null && new C6434f(500, 599, 1).m11008h(num.intValue())) {
                return EnumC9266d8.f39056q;
            }
            if (!z8 || !m12199B0.isEmpty()) {
                Iterator it3 = m12199B0.iterator();
                while (it3.hasNext()) {
                    if (((Throwable) it3.next()) instanceof C9346l8) {
                        return EnumC9266d8.f39062w;
                    }
                }
            }
            if (!z8 || !m12199B0.isEmpty()) {
                Iterator it4 = m12199B0.iterator();
                while (it4.hasNext()) {
                    if (((Throwable) it4.next()) instanceof UnknownHostException) {
                        return EnumC9266d8.f39057r;
                    }
                }
            }
            if (!z8 || !m12199B0.isEmpty()) {
                Iterator it5 = m12199B0.iterator();
                while (it5.hasNext()) {
                    if (((Throwable) it5.next()) instanceof SSLException) {
                        return EnumC9266d8.f39060u;
                    }
                }
            }
            if (valueOf == null || valueOf.intValue() != 2002) {
                if (!z8 || !m12199B0.isEmpty()) {
                    for (Throwable th3 : m12199B0) {
                        if (!(th3 instanceof SocketTimeoutException) && !(th3 instanceof InterruptedIOException) && ((message = th3.getMessage()) == null || !AbstractC7056w.m12383A0(message, "source timed out", true))) {
                        }
                    }
                }
                if (valueOf == null || valueOf.intValue() != 2001) {
                    if (!z8 || !m12199B0.isEmpty()) {
                        for (Throwable th4 : m12199B0) {
                            if (!(th4 instanceof ConnectException) && !(th4 instanceof SocketException)) {
                            }
                        }
                    }
                    return ((valueOf != null && valueOf.intValue() == 4005) || (valueOf != null && valueOf.intValue() == 3003) || (valueOf != null && valueOf.intValue() == 3004)) ? EnumC9266d8.f39061v : EnumC9266d8.f39063x;
                }
                return EnumC9266d8.f39058s;
            }
            return EnumC9266d8.f39059t;
        }
        return EnumC9266d8.f39052m;
    }
}
