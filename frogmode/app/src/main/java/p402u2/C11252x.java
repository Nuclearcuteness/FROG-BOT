package p402u2;

import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.chromium.net.C10375b;
import p028D1.C0548t;
import p037E2.C0734p;
import p129P.AbstractC3489c;
import p301i6.C8354n0;
import p304j$.util.DesugarCollections;
import p317k2.C8991t;
import p396t3.RunnableC11039R0;

/* renamed from: u2.x */
/* loaded from: classes3.dex */
public final class C11252x implements Closeable, AutoCloseable {

    /* renamed from: s */
    public static final Charset f47858s = StandardCharsets.UTF_8;

    /* renamed from: m */
    public final C8991t f47859m;

    /* renamed from: n */
    public final C0734p f47860n = new C0734p("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* renamed from: o */
    public final Map f47861o = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: p */
    public C11251w f47862p;

    /* renamed from: q */
    public Socket f47863q;

    /* renamed from: r */
    public volatile boolean f47864r;

    public C11252x(C8991t c8991t) {
        this.f47859m = c8991t;
    }

    /* renamed from: b */
    public final void m18463b(Socket socket) {
        this.f47863q = socket;
        this.f47862p = new C11251w(this, socket.getOutputStream());
        this.f47860n.m1599f(new C11249u(this, socket.getInputStream()), new C10375b(17, this), 0);
    }

    /* renamed from: c */
    public final void m18464c(C8354n0 c8354n0) {
        AbstractC3489c.m6427G(this.f47862p);
        C11251w c11251w = this.f47862p;
        c11251w.getClass();
        c11251w.f47856o.post(new RunnableC11039R0(c11251w, new C0548t(AbstractC11253y.f47872h).m1361c(c8354n0).getBytes(f47858s), c8354n0));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47864r) {
            return;
        }
        try {
            C11251w c11251w = this.f47862p;
            if (c11251w != null) {
                c11251w.close();
            }
            this.f47860n.m1598e(null);
            Socket socket = this.f47863q;
            if (socket != null) {
                socket.close();
            }
            this.f47864r = true;
        } catch (Throwable th) {
            this.f47864r = true;
            throw th;
        }
    }
}
