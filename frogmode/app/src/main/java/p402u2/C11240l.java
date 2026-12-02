package p402u2;

import android.net.Uri;
import android.util.SparseArray;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import org.chromium.net.C10375b;
import p003A2.C0047P;
import p003A2.C0052V;
import p129P.AbstractC3489c;
import p196W7.C5464C;
import p199X1.AbstractC5617G;
import p246c3.C6483m;
import p301i6.AbstractC8367u;
import p301i6.C8364s0;
import p317k2.C8991t;

/* renamed from: u2.l */
/* loaded from: classes3.dex */
public final class C11240l implements Closeable, AutoCloseable {

    /* renamed from: A */
    public int f47783A;

    /* renamed from: B */
    public boolean f47784B;

    /* renamed from: C */
    public boolean f47785C;

    /* renamed from: D */
    public boolean f47786D;

    /* renamed from: E */
    public long f47787E;

    /* renamed from: m */
    public final C10375b f47788m;

    /* renamed from: n */
    public final C10375b f47789n;

    /* renamed from: o */
    public final String f47790o;

    /* renamed from: p */
    public final SocketFactory f47791p;

    /* renamed from: q */
    public final ArrayDeque f47792q = new ArrayDeque();

    /* renamed from: r */
    public final SparseArray f47793r = new SparseArray();

    /* renamed from: s */
    public final C0047P f47794s = new C0047P(this);

    /* renamed from: t */
    public Uri f47795t;

    /* renamed from: u */
    public C11252x f47796u;

    /* renamed from: v */
    public C5464C f47797v;

    /* renamed from: w */
    public String f47798w;

    /* renamed from: x */
    public long f47799x;

    /* renamed from: y */
    public RunnableC11239k f47800y;

    /* renamed from: z */
    public C6483m f47801z;

    public C11240l(C10375b c10375b, C10375b c10375b2, String str, Uri uri, SocketFactory socketFactory) {
        Uri build;
        this.f47788m = c10375b;
        this.f47789n = c10375b2;
        this.f47790o = str;
        this.f47791p = socketFactory;
        Pattern pattern = AbstractC11253y.f47865a;
        if (uri.getUserInfo() == null) {
            build = uri;
        } else {
            String encodedAuthority = uri.getEncodedAuthority();
            encodedAuthority.getClass();
            AbstractC3489c.m6489z(encodedAuthority.contains("@"));
            String str2 = AbstractC5617G.f22445a;
            build = uri.buildUpon().encodedAuthority(encodedAuthority.split("@", -1)[1]).build();
        }
        this.f47795t = build;
        this.f47796u = new C11252x(new C8991t(this));
        this.f47799x = 60000L;
        this.f47797v = AbstractC11253y.m18468d(uri);
        this.f47787E = -9223372036854775807L;
        this.f47783A = -1;
    }

    /* renamed from: b */
    public static void m18447b(C11240l c11240l, C0052V c0052v) {
        c11240l.getClass();
        if (c11240l.f47784B) {
            c11240l.f47789n.m16619P(c0052v);
            return;
        }
        String message = c0052v.getMessage();
        if (message == null) {
            message = "";
        }
        c11240l.f47788m.m16621R(message, c0052v);
    }

    /* renamed from: c */
    public final void m18448c() {
        long m9307m0;
        C11243o c11243o = (C11243o) this.f47792q.pollFirst();
        if (c11243o == null) {
            C11245q c11245q = (C11245q) this.f47789n.f44270n;
            long j8 = c11245q.f47836z;
            if (j8 != -9223372036854775807L) {
                m9307m0 = AbstractC5617G.m9307m0(j8);
            } else {
                long j9 = c11245q.f47815A;
                m9307m0 = j9 != -9223372036854775807L ? AbstractC5617G.m9307m0(j9) : 0L;
            }
            c11245q.f47826p.m18451l(m9307m0);
            return;
        }
        Uri uri = c11243o.f47806b.f47735n.f47847b;
        AbstractC3489c.m6427G(c11243o.f47807c);
        String str = c11243o.f47807c;
        String str2 = this.f47798w;
        C0047P c0047p = this.f47794s;
        ((C11240l) c0047p.f107p).f47783A = 0;
        AbstractC8367u.m13978f("Transport", str);
        c0047p.m99F(c0047p.m113k(10, str2, C8364s0.m13966k(new Object[]{"Transport", str}), uri));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        RunnableC11239k runnableC11239k = this.f47800y;
        if (runnableC11239k != null) {
            runnableC11239k.close();
            this.f47800y = null;
            Uri uri = this.f47795t;
            String str = this.f47798w;
            str.getClass();
            C0047P c0047p = this.f47794s;
            C11240l c11240l = (C11240l) c0047p.f107p;
            int i8 = c11240l.f47783A;
            if (i8 != -1 && i8 != 0) {
                c11240l.f47783A = 0;
                c0047p.m99F(c0047p.m113k(12, str, C8364s0.f35999s, uri));
            }
        }
        this.f47796u.close();
    }

    /* renamed from: e */
    public final Socket m18449e(Uri uri) {
        AbstractC3489c.m6489z(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.f47791p.createSocket(host, port);
    }

    /* renamed from: i */
    public final void m18450i(long j8) {
        if (this.f47783A == 2 && !this.f47786D) {
            Uri uri = this.f47795t;
            String str = this.f47798w;
            str.getClass();
            C0047P c0047p = this.f47794s;
            C11240l c11240l = (C11240l) c0047p.f107p;
            AbstractC3489c.m6426F(c11240l.f47783A == 2);
            c0047p.m99F(c0047p.m113k(5, str, C8364s0.f35999s, uri));
            c11240l.f47786D = true;
        }
        this.f47787E = j8;
    }

    /* renamed from: l */
    public final void m18451l(long j8) {
        Uri uri = this.f47795t;
        String str = this.f47798w;
        str.getClass();
        C0047P c0047p = this.f47794s;
        int i8 = ((C11240l) c0047p.f107p).f47783A;
        AbstractC3489c.m6426F(i8 == 1 || i8 == 2);
        C11222A c11222a = C11222A.f47670c;
        Object[] objArr = {Double.valueOf(j8 / 1000.0d)};
        String str2 = AbstractC5617G.f22445a;
        c0047p.m99F(c0047p.m113k(6, str, C8364s0.m13966k(new Object[]{"Range", String.format(Locale.US, "npt=%.3f-", objArr)}), uri));
    }
}
