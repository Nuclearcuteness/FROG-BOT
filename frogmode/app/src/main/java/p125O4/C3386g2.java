package p125O4;

import android.net.Uri;
import com.anilili.playback.PlaybackService;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p164T1.C4481k;
import p172U1.C4656H;
import p172U1.C4661L;
import p172U1.C4662M;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p279g2.C7402D;
import p293h7.AbstractC7635F;
import p301i6.AbstractC8318Q;

/* renamed from: O4.g2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3386g2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f12221m;

    /* renamed from: n */
    public final /* synthetic */ PlaybackService f12222n;

    /* renamed from: o */
    public final /* synthetic */ C4481k f12223o;

    /* renamed from: p */
    public final /* synthetic */ C3411l2 f12224p;

    public /* synthetic */ C3386g2(PlaybackService playbackService, C4481k c4481k, C3411l2 c3411l2, int i8) {
        this.f12221m = i8;
        this.f12222n = playbackService;
        this.f12223o = c4481k;
        this.f12224p = c3411l2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r9 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        String str;
        Uri uri;
        C4656H c4656h;
        Object obj;
        String m5884a;
        switch (this.f12221m) {
            case 0:
                PlaybackService playbackService = this.f12222n;
                playbackService.f26576G = false;
                C7402D c7402d = playbackService.f26582s;
                if (c7402d != null) {
                    playbackService.m11593l(this.f12223o, c7402d, this.f12224p);
                    return C0900B.f3255a;
                }
                AbstractC5444k.m9032l("player");
                throw null;
            default:
                PlaybackService playbackService2 = this.f12222n;
                C4481k c4481k = this.f12223o;
                C3411l2 c3411l2 = this.f12224p;
                playbackService2.f26576G = true;
                C7402D c7402d2 = playbackService2.f26582s;
                if (c7402d2 == null) {
                    AbstractC5444k.m9032l("player");
                    throw null;
                }
                int mo5688U0 = c7402d2.mo5688U0();
                ArrayList arrayList = new ArrayList(mo5688U0);
                for (int i8 = 0; i8 < mo5688U0; i8++) {
                    arrayList.add(c7402d2.mo5678P0(i8));
                }
                String str2 = PlaybackService.f26564U;
                if (arrayList.isEmpty() || str2 != null) {
                    playbackService2.m11590i("items=" + arrayList.size() + " keyedPlaylist=" + (PlaybackService.f26564U != null), "This source can only play on this device.");
                } else {
                    String str3 = PlaybackService.f26565V;
                    C4662M c4662m = (C4662M) AbstractC1147p.m2301M0(arrayList);
                    if (c4662m != null && (c4656h = c4662m.f18121b) != null) {
                        String uri2 = c4656h.f18070a.toString();
                        AbstractC5444k.m9027g(uri2, "toString(...)");
                        String str4 = c4662m.f18120a;
                        AbstractC5444k.m9025e(str4);
                        if (AbstractC7049p.m12354c1(str4)) {
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = uri2;
                        }
                        if (str3 != null) {
                            String str5 = !AbstractC7049p.m12354c1(str3) ? str3 : null;
                            if (str5 != null) {
                                m5884a = AbstractC3313P2.m5884a("pl.m3u8", uri2, str5, str4);
                                break;
                            }
                        }
                        AbstractC8318Q abstractC8318Q = c4656h.f18076g;
                        AbstractC5444k.m9027g(abstractC8318Q, "subtitleConfigurations");
                        int size = abstractC8318Q.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                obj = abstractC8318Q.get(i9);
                                i9++;
                                String str6 = ((C4661L) obj).f18107b;
                                if (str6 == null || !str6.equalsIgnoreCase("text/vtt")) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        C4661L c4661l = (C4661L) obj;
                        if (c4661l != null) {
                            List list = AbstractC3313P2.f11919a;
                            String uri3 = c4661l.f18106a.toString();
                            AbstractC5444k.m9027g(uri3, "toString(...)");
                            m5884a = AbstractC3313P2.m5884a("sub.vtt", uri3, str3, str4);
                            str = m5884a;
                            if (str != null) {
                                playbackService2.f26575F = true;
                                playbackService2.m11593l(c7402d2, c4481k, c3411l2);
                            } else {
                                C4656H c4656h2 = ((C4662M) AbstractC1147p.m2299K0(arrayList)).f18121b;
                                AbstractC7635F.m13243x(playbackService2.f26586w, null, null, new C3421n2(playbackService2, str, PlaybackService.f26565V != null, (c4656h2 == null || (uri = c4656h2.f18070a) == null) ? null : uri.toString(), PlaybackService.f26560Q, c4481k, c7402d2, c3411l2, null), 3);
                            }
                        }
                    }
                    str = null;
                    if (str != null) {
                    }
                }
                return C0900B.f3255a;
        }
    }
}
