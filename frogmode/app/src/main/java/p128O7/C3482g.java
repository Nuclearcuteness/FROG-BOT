package p128O7;

import java.io.IOException;
import java.net.SocketTimeoutException;
import p008B.AbstractC0203L;
import p034D7.AbstractC0640a;
import p136P7.C3591m;
import p195W6.AbstractC5444k;

/* renamed from: O7.g */
/* loaded from: classes3.dex */
public final class C3482g extends AbstractC0640a {

    /* renamed from: e */
    public final /* synthetic */ C3483h f12604e;

    /* renamed from: f */
    public final /* synthetic */ long f12605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3482g(String str, C3483h c3483h, long j8) {
        super(str, true);
        this.f12604e = c3483h;
        this.f12605f = j8;
    }

    @Override // p034D7.AbstractC0640a
    /* renamed from: a */
    public final long mo1193a() {
        C3483h c3483h = this.f12604e;
        synchronized (c3483h) {
            try {
                if (!c3483h.f12626t) {
                    C3486k c3486k = c3483h.f12616j;
                    if (c3486k != null) {
                        int i8 = c3483h.f12628v ? c3483h.f12627u : -1;
                        c3483h.f12627u++;
                        c3483h.f12628v = true;
                        if (i8 != -1) {
                            StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                            sb.append(c3483h.f12609c);
                            sb.append("ms (after ");
                            c3483h.m6285c(new SocketTimeoutException(AbstractC0203L.m514o(sb, i8 - 1, " successful ping/pongs)")), null);
                        } else {
                            try {
                                C3591m c3591m = C3591m.f12992p;
                                AbstractC5444k.m9028h(c3591m, "payload");
                                c3486k.m6295b(9, c3591m);
                            } catch (IOException e3) {
                                c3483h.m6285c(e3, null);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f12605f;
    }
}
