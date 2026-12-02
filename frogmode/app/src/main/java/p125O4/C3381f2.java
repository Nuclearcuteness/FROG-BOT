package p125O4;

import java.io.IOException;
import p003A2.C0034D;
import p003A2.C0105y;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p109M4.C3057n0;
import p172U1.C4657H0;
import p172U1.C4672X;
import p172U1.C4682d0;
import p172U1.C4711s;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p279g2.C7436g;
import p288h2.C7540a;
import p288h2.C7541b;
import p288h2.InterfaceC7542c;
import p297i2.C7761k;

/* renamed from: O4.f2 */
/* loaded from: classes3.dex */
public final class C3381f2 implements InterfaceC7542c {

    /* renamed from: a */
    public String f12208a;

    /* renamed from: b */
    public String f12209b;

    /* renamed from: f */
    public static void m6072f(C4711s c4711s, String str) {
        C3057n0 c3057n0 = C3057n0.f11008a;
        String str2 = c4711s.f18564n;
        if (str2 == null) {
            str2 = "unknown";
        }
        C0911j c0911j = new C0911j("sampleMimeType", str2);
        String str3 = c4711s.f18561k;
        if (str3 == null) {
            str3 = "unknown";
        }
        C0911j c0911j2 = new C0911j("codecs", str3);
        C0911j c0911j3 = new C0911j("bitrate", Integer.valueOf(c4711s.f18560j));
        C0911j c0911j4 = new C0911j("width", Integer.valueOf(c4711s.f18571u));
        C0911j c0911j5 = new C0911j("height", Integer.valueOf(c4711s.f18572v));
        C0911j c0911j6 = new C0911j("frameRate", Float.valueOf(c4711s.f18575y));
        C0911j c0911j7 = new C0911j("channels", Integer.valueOf(c4711s.f18540F));
        C0911j c0911j8 = new C0911j("sampleRate", Integer.valueOf(c4711s.f18541G));
        String str4 = c4711s.f18554d;
        C3057n0.m5402f(c3057n0, "playback", str, AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, new C0911j("language", str4 != null ? str4 : "unknown")), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: a */
    public final /* synthetic */ void mo6041a(C7402D c7402d, C7541b c7541b) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: b */
    public final void mo6042b(C7540a c7540a, C0034D c0034d) {
        C4711s c4711s = (C4711s) c0034d.f74r;
        if (c4711s == null) {
            return;
        }
        Integer valueOf = Integer.valueOf(c4711s.f18560j);
        Integer valueOf2 = Integer.valueOf(c4711s.f18571u);
        Integer valueOf3 = Integer.valueOf(c4711s.f18572v);
        Integer valueOf4 = Integer.valueOf(c4711s.f18540F);
        Integer valueOf5 = Integer.valueOf(c4711s.f18541G);
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(c4711s.f18564n, c4711s.f18561k, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, c4711s.f18554d), "|", null, null, 0, null, null, 62);
        int i8 = c0034d.f71o;
        if (i8 == 1) {
            if (AbstractC5444k.m9023c(this.f12209b, m2306R0)) {
                return;
            }
            this.f12209b = m2306R0;
            m6072f(c4711s, "audio.format_changed");
            return;
        }
        if (i8 == 2 && !AbstractC5444k.m9023c(this.f12208a, m2306R0)) {
            this.f12208a = m2306R0;
            m6072f(c4711s, "video.format_changed");
        }
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: c */
    public final void mo6043c(int i8, long j8, C7540a c7540a) {
        if (i8 <= 0) {
            return;
        }
        C3057n0.m5402f(C3057n0.f11008a, "playback", "video.frames_dropped", AbstractC1125G.m2226e0(new C0911j("count", Integer.valueOf(i8)), new C0911j("windowMs", Long.valueOf(j8))), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: d */
    public final /* synthetic */ void mo6044d(int i8, long j8, C7540a c7540a) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: e */
    public final /* synthetic */ void mo6045e(C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: g */
    public final /* synthetic */ void mo6046g(C7540a c7540a, C7436g c7436g) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: h */
    public final void mo6047h(C7540a c7540a, String str, long j8) {
        AbstractC5444k.m9028h(str, "decoderName");
        C3057n0.m5402f(C3057n0.f11008a, "playback", "audio.decoder_initialized", AbstractC1125G.m2226e0(new C0911j("decoder", str), new C0911j("durationMs", Long.valueOf(j8))), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: i */
    public final void mo6048i(C7540a c7540a, C4657H0 c4657h0) {
        AbstractC5444k.m9028h(c4657h0, "videoSize");
        C3057n0.m5402f(C3057n0.f11008a, "playback", "video.size_changed", AbstractC1125G.m2226e0(new C0911j("width", Integer.valueOf(c4657h0.f18082a)), new C0911j("height", Integer.valueOf(c4657h0.f18083b)), new C0911j("pixelRatio", Float.valueOf(c4657h0.f18084c))), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: j */
    public final void mo6049j(C7540a c7540a, String str, long j8) {
        AbstractC5444k.m9028h(str, "decoderName");
        C3057n0.m5402f(C3057n0.f11008a, "playback", "video.decoder_initialized", AbstractC1125G.m2226e0(new C0911j("decoder", str), new C0911j("durationMs", Long.valueOf(j8))), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: m */
    public final /* synthetic */ void mo6050m(C7540a c7540a, C4711s c4711s) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: n */
    public final /* synthetic */ void mo6051n(C4672X c4672x) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: p */
    public final /* synthetic */ void mo6052p(C7540a c7540a, C7761k c7761k) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: q */
    public final /* synthetic */ void mo6053q(Exception exc) {
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: r */
    public final void mo6054r(C7540a c7540a, C0105y c0105y, C0034D c0034d, IOException iOException, boolean z8) {
        AbstractC5444k.m9028h(iOException, "error");
        C3057n0 c3057n0 = C3057n0.f11008a;
        String host = c0105y.f407a.getHost();
        if (host == null) {
            host = "unknown";
        }
        C0911j c0911j = new C0911j("host", host);
        C0911j c0911j2 = new C0911j("dataType", Integer.valueOf(c0034d.f69m));
        C0911j c0911j3 = new C0911j("trackType", Integer.valueOf(c0034d.f71o));
        C0911j c0911j4 = new C0911j("bytesLoaded", Long.valueOf(c0105y.f409c));
        C0911j c0911j5 = new C0911j("loadDurationMs", Long.valueOf(c0105y.f408b));
        C0911j c0911j6 = new C0911j("canceled", Boolean.valueOf(z8));
        C0911j c0911j7 = new C0911j("failureType", iOException.getClass().getSimpleName());
        String message = iOException.getMessage();
        if (message == null) {
            message = "none";
        }
        C3057n0.m5402f(c3057n0, "playback", "media.load_error", AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, new C0911j("failureMessage", message)), 8);
    }

    @Override // p288h2.InterfaceC7542c
    /* renamed from: s */
    public final /* synthetic */ void mo6055s(C4682d0 c4682d0, int i8) {
    }
}
