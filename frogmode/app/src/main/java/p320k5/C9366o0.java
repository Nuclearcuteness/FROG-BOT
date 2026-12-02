package p320k5;

import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.List;
import java.util.Set;
import p050F6.AbstractC1148q;
import p050F6.C1120B;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p195W6.AbstractC5444k;

/* renamed from: k5.o0 */
/* loaded from: classes3.dex */
public final class C9366o0 {

    /* renamed from: a */
    public static final C9366o0 f39506a = new C9366o0();

    /* renamed from: b */
    public static final List f39507b;

    /* renamed from: c */
    public static SharedPreferences f39508c;

    /* renamed from: d */
    public static Set f39509d;

    /* renamed from: e */
    public static final C5130d0 f39510e;

    static {
        C9357n0 c9357n0 = new C9357n0("lilypad-video", "LilyPad Reality", EnumC9348m0.f39378n, "Native catalogue and direct HLS/MP4 playback");
        EnumC9348m0 enumC9348m0 = EnumC9348m0.f39379o;
        f39507b = AbstractC1148q.m2345h0(c9357n0, new C9357n0("hanime", "HAnime", enumC9348m0, "Native anime video adapter"), new C9357n0("hentaihaven", "HentaiHaven", enumC9348m0, "Native HLS anime adapter"), new C9357n0("hstream", "HStream", enumC9348m0, "Native anime video adapter"), new C9357n0("hentaifox", "HentaiFox", enumC9348m0, "Native gallery and page reader"), new C9357n0("models-public", "Models", EnumC9348m0.f39380p, "Live public catalogue with native photo and video playback"));
        f39509d = C1120B.f3914m;
        f39510e = AbstractC5157r.m8562Q(0);
    }

    /* renamed from: b */
    public static boolean m15587b(String str) {
        AbstractC5444k.m9028h(str, "id");
        return !f39509d.contains(str);
    }

    /* renamed from: a */
    public final synchronized void m15588a(MiruroApp miruroApp) {
        try {
            if (f39508c != null) {
                return;
            }
            SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("frog_adult_sources", 0);
            f39508c = sharedPreferences;
            Set<String> stringSet = sharedPreferences != null ? sharedPreferences.getStringSet("disabled", C1120B.f3914m) : null;
            if (stringSet == null) {
                stringSet = C1120B.f3914m;
            }
            f39509d = stringSet;
            C5130d0 c5130d0 = f39510e;
            c5130d0.m8390g(c5130d0.m8389f() + 1);
        } catch (Throwable th) {
            throw th;
        }
    }
}
