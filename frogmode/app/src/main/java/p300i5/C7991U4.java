package p300i5;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.anilili.data.model.VerifiedProgressiveFile;
import com.anilili.playback.PlaybackService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p019C1.C0431a;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p058G5.C1300c;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3252A1;
import p125O4.AbstractC3265D2;
import p125O4.C3335V1;
import p125O4.C3367c3;
import p125O4.C3467y0;
import p125O4.EnumC3464x1;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4644B;
import p172U1.C4646C;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4660K;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4664O;
import p172U1.C4665P;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p202X4.C5664j;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p301i6.AbstractC8318Q;
import p322k7.C9528m0;
import p396t3.C11122w;

/* renamed from: i5.U4 */
/* loaded from: classes3.dex */
public final class C7991U4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ String f33491A;

    /* renamed from: B */
    public final /* synthetic */ String f33492B;

    /* renamed from: C */
    public final /* synthetic */ String f33493C;

    /* renamed from: D */
    public final /* synthetic */ String f33494D;

    /* renamed from: E */
    public final /* synthetic */ Context f33495E;

    /* renamed from: F */
    public final /* synthetic */ C5136g0 f33496F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f33497G;

    /* renamed from: H */
    public final /* synthetic */ C5136g0 f33498H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f33499I;

    /* renamed from: J */
    public final /* synthetic */ boolean f33500J;

    /* renamed from: K */
    public final /* synthetic */ C5136g0 f33501K;

    /* renamed from: L */
    public final /* synthetic */ C5132e0 f33502L;

    /* renamed from: M */
    public final /* synthetic */ String f33503M;

    /* renamed from: q */
    public C11122w f33504q;

    /* renamed from: r */
    public int f33505r;

    /* renamed from: s */
    public final /* synthetic */ String f33506s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33507t;

    /* renamed from: u */
    public final /* synthetic */ boolean f33508u;

    /* renamed from: v */
    public final /* synthetic */ boolean f33509v;

    /* renamed from: w */
    public final /* synthetic */ boolean f33510w;

    /* renamed from: x */
    public final /* synthetic */ List f33511x;

    /* renamed from: y */
    public final /* synthetic */ String f33512y;

    /* renamed from: z */
    public final /* synthetic */ int f33513z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7991U4(String str, boolean z8, boolean z9, boolean z10, boolean z11, List list, String str2, int i8, String str3, String str4, String str5, String str6, Context context, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z2, boolean z12, C5136g0 c5136g03, C5132e0 c5132e0, String str7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33506s = str;
        this.f33507t = z8;
        this.f33508u = z9;
        this.f33509v = z10;
        this.f33510w = z11;
        this.f33511x = list;
        this.f33512y = str2;
        this.f33513z = i8;
        this.f33491A = str3;
        this.f33492B = str4;
        this.f33493C = str5;
        this.f33494D = str6;
        this.f33495E = context;
        this.f33496F = c5136g0;
        this.f33497G = interfaceC5122Z;
        this.f33498H = c5136g02;
        this.f33499I = interfaceC5122Z2;
        this.f33500J = z12;
        this.f33501K = c5136g03;
        this.f33502L = c5132e0;
        this.f33503M = str7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7991U4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7991U4(this.f33506s, this.f33507t, this.f33508u, this.f33509v, this.f33510w, this.f33511x, this.f33512y, this.f33513z, this.f33491A, this.f33492B, this.f33493C, this.f33494D, this.f33495E, this.f33496F, this.f33497G, this.f33498H, this.f33499I, this.f33500J, this.f33501K, this.f33502L, this.f33503M, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x021f, code lost:
    
        if (com.anilili.playback.PlaybackService.f26569Z.getAndSet(false) != false) goto L114;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x033b  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C11122w c11122w;
        boolean z8;
        Bundle bundle;
        boolean z9;
        C11122w c11122w2;
        C7983T5 c7983t5;
        boolean z10;
        boolean z11;
        boolean z12;
        Object height;
        boolean z13;
        C3367c3 c3367c3;
        C6491A c6491a;
        String str;
        boolean z14;
        String str2;
        String str3;
        VerifiedProgressiveFile verifiedFile;
        Long clipEndMs;
        boolean z15;
        C4665P c4665p;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33505r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5136g0 c5136g0 = this.f33496F;
            List list = AbstractC8276x5.f35673a;
            C11122w c11122w3 = (C11122w) c5136g0.getValue();
            if (c11122w3 == null) {
                return c0900b;
            }
            C2880c2 c2880c2 = C2880c2.f10210a;
            this.f33504q = c11122w3;
            this.f33505r = 1;
            if (C2880c2.m5164g(this) == enumC2975a) {
                return enumC2975a;
            }
            c11122w = c11122w3;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c11122w = this.f33504q;
            AbstractC4759u.m7881Y(obj);
        }
        InterfaceC5122Z interfaceC5122Z = this.f33497G;
        List list2 = AbstractC8276x5.f35673a;
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            C4662M mo5676O0 = c11122w.mo5676O0();
            if (!AbstractC5444k.m9023c(mo5676O0 != null ? mo5676O0.f18120a : null, ((StreamItem) this.f33498H.getValue()).getUrl())) {
                C3057n0.f11008a.m5415e("PlayerSurface prepare waits for the signs merge");
                return c0900b;
            }
        }
        List<SubtitleItem> list3 = this.f33511x;
        C5136g0 c5136g02 = this.f33498H;
        InterfaceC5122Z interfaceC5122Z2 = this.f33499I;
        StringBuilder sb = new StringBuilder();
        sb.append(((StreamItem) c5136g02.getValue()).getUrl());
        sb.append('|');
        for (SubtitleItem subtitleItem : list3) {
            sb.append(subtitleItem.getUrl());
            sb.append(':');
            sb.append(subtitleItem.getMimeType());
            sb.append('|');
        }
        sb.append((String) interfaceC5122Z2.getValue());
        String sb2 = sb.toString();
        C4662M mo5676O02 = c11122w.mo5676O0();
        if (mo5676O02 != null) {
            boolean z16 = this.f33500J;
            C5136g0 c5136g03 = this.f33498H;
            if (AbstractC5444k.m9023c(mo5676O02.f18120a, ((StreamItem) c5136g03.getValue()).getUrl())) {
                Bundle bundle2 = mo5676O02.f18123d.f18207I;
                if ((bundle2 != null && bundle2.getBoolean("frogmode.offlineOnly")) == z16 && mo5676O02.f18124e.f18020a == ((StreamItem) c5136g03.getValue()).getClipStartMs()) {
                    long j8 = mo5676O02.f18124e.f18022c;
                    Long clipEndMs2 = ((StreamItem) c5136g03.getValue()).getClipEndMs();
                    if (clipEndMs2 == null) {
                        clipEndMs2 = new Long(Long.MIN_VALUE);
                    }
                    if (j8 == clipEndMs2.longValue()) {
                        z8 = true;
                        C4662M mo5676O03 = c11122w.mo5676O0();
                        bundle = (mo5676O03 != null || (c4665p = mo5676O03.f18123d) == null) ? null : c4665p.f18207I;
                        if (AbstractC5444k.m9023c(bundle == null ? bundle.getString("frog.audio.category") : null, this.f33506s)) {
                            if (AbstractC5444k.m9023c(bundle != null ? bundle.getString("frog.audio.sourceLanguage") : null, ((StreamItem) this.f33498H.getValue()).getAudio()) && bundle != null && bundle.getBoolean("frog.audio.english") == this.f33507t) {
                                z9 = true;
                                if (!z8 && z9 && AbstractC5444k.m9023c((String) this.f33501K.getValue(), sb2)) {
                                    AbstractC0165m.m381D("PlayerSurface media item already active host=", AbstractC8276x5.m13824c0((StreamItem) this.f33498H.getValue()), " type=", AbstractC8276x5.m13838j0((StreamItem) this.f33498H.getValue()), C3057n0.f11008a);
                                    return c0900b;
                                }
                                long mo5670L0 = c11122w.mo5670L0();
                                boolean mo5653D = c11122w.mo5653D();
                                long m8391f = this.f33502L.m8391f();
                                boolean booleanValue = ((Boolean) ((C9528m0) C2880c2.f10252h.f40064m).getValue()).booleanValue();
                                boolean z17 = this.f33508u;
                                if (z8) {
                                    if (mo5670L0 < 0) {
                                        mo5670L0 = 0;
                                    }
                                    c7983t5 = new C7983T5(mo5670L0, mo5653D);
                                    c11122w2 = c11122w;
                                } else {
                                    c11122w2 = c11122w;
                                    c7983t5 = new C7983T5(m8391f < 0 ? 0L : m8391f, booleanValue || z17 || mo5653D);
                                }
                                boolean z18 = !z8 && ((String) this.f33501K.getValue()) == null;
                                long j9 = c7983t5.f33403a;
                                z10 = this.f33509v;
                                if (z10) {
                                    j9 = -9223372036854775807L;
                                }
                                if (z10 && !c7983t5.f33404b) {
                                    if (!z18) {
                                    }
                                    z11 = false;
                                    boolean z19 = ((String) this.f33499I.getValue()) == null || AbstractC8276x5.m13836i0(this.f33506s, ((Boolean) ((C9528m0) C2880c2.f10277l0.f40064m).getValue()).booleanValue(), ((Boolean) ((C9528m0) C2880c2.f10253h0.f40064m).getValue()).booleanValue(), this.f33510w);
                                    C11122w c11122w4 = c11122w2;
                                    c11122w4.mo5729p0(c11122w2.mo5747y0().mo1404a().mo1393d(3).mo1403p(3, !z19).mo1391b());
                                    C3057n0 c3057n0 = C3057n0.f11008a;
                                    String m13838j0 = AbstractC8276x5.m13838j0((StreamItem) this.f33498H.getValue());
                                    String m13824c0 = AbstractC8276x5.m13824c0((StreamItem) this.f33498H.getValue());
                                    z12 = z18;
                                    StreamItem streamItem = (StreamItem) this.f33498H.getValue();
                                    height = streamItem.getHeight();
                                    if (height == null) {
                                        height = AbstractC8276x5.m13817Y(streamItem.getQuality());
                                    }
                                    if (height == null) {
                                        height = "auto";
                                    }
                                    int size = this.f33511x.size();
                                    StringBuilder m519t = AbstractC0203L.m519t("PlayerSurface prepare stream type=", m13838j0, " host=", m13824c0, " height=");
                                    m519t.append(height);
                                    m519t.append(" subtitles=");
                                    m519t.append(size);
                                    m519t.append(" subtitlesByDefault=");
                                    m519t.append(z19);
                                    m519t.append(" startMs=");
                                    m519t.append(j9);
                                    c3057n0.m5415e(m519t.toString());
                                    C0431a c0431a = PlaybackService.f26556M;
                                    String referer = ((StreamItem) this.f33498H.getValue()).getReferer();
                                    String playlistKey = ((StreamItem) this.f33498H.getValue()).getPlaylistKey();
                                    Map<String, String> headers = ((StreamItem) this.f33498H.getValue()).getHeaders();
                                    boolean avoidCronet = ((StreamItem) this.f33498H.getValue()).getAvoidCronet();
                                    boolean isProgressive = ((StreamItem) this.f33498H.getValue()).isProgressive();
                                    z13 = this.f33509v;
                                    boolean z20 = (AbstractC5444k.m9023c(this.f33506s, "models") || this.f33509v) ? false : true;
                                    AbstractC5444k.m9028h(headers, "extraHeaders");
                                    PlaybackService.f26564U = playlistKey;
                                    PlaybackService.f26559P = avoidCronet;
                                    PlaybackService.f26560Q = isProgressive;
                                    PlaybackService.f26561R = z20;
                                    PlaybackService.f26562S = z13;
                                    PlaybackService.f26565V = (referer != null || AbstractC7049p.m12354c1(referer)) ? null : referer;
                                    C1329g m5788S = AbstractC3265D2.m5788S(PlaybackService.f26565V, PlaybackService.f26563T, headers, z13);
                                    c3367c3 = PlaybackService.f26557N;
                                    if (c3367c3 != null) {
                                        c3367c3.mo6016i(m5788S);
                                    }
                                    c6491a = PlaybackService.f26558O;
                                    if (c6491a != null) {
                                        c6491a.mo6016i(m5788S);
                                    }
                                    str = PlaybackService.f26565V;
                                    if (str != null || (r1 = Uri.parse(str).getHost()) == null) {
                                        String str4 = "none";
                                    }
                                    boolean z21 = playlistKey == null;
                                    List m2323i1 = AbstractC1147p.m2323i1(headers.keySet());
                                    if (!z13) {
                                        C3335V1 c3335v1 = C3335V1.f11987a;
                                        if (C3335V1.m5906d()) {
                                            z14 = false;
                                            boolean z22 = z19;
                                            boolean z23 = z11;
                                            c3057n0.m5415e("PlaybackService.configureRequestHeaders refererHost=" + str4 + " playlistKey=" + z21 + " extraHeaders=" + m2323i1 + " avoidCronet=" + avoidCronet + " progressive=" + isProgressive + " live=" + z13 + " cacheBypass=" + z14);
                                            str2 = this.f33512y;
                                            if (str2 == null) {
                                                Set set = C5664j.f22576a;
                                                str2 = C5664j.m9468d(this.f33513z, this.f33491A, this.f33506s, this.f33492B);
                                            }
                                            C4664O c4664o = new C4664O();
                                            c4664o.f18137a = this.f33493C;
                                            c4664o.f18138b = this.f33494D;
                                            str3 = this.f33503M;
                                            if (str3 != null) {
                                                c4664o.f18149m = Uri.parse(str3);
                                            }
                                            Bundle bundle3 = new Bundle();
                                            boolean z24 = this.f33500J;
                                            String str5 = this.f33506s;
                                            boolean z25 = this.f33507t;
                                            C5136g0 c5136g04 = this.f33498H;
                                            bundle3.putBoolean("frogmode.offlineOnly", z24);
                                            bundle3.putString("watch_route", str2);
                                            bundle3.putString("frog.audio.category", str5);
                                            bundle3.putString("frog.audio.sourceLanguage", ((StreamItem) c5136g04.getValue()).getAudio());
                                            bundle3.putBoolean("frog.audio.english", z25);
                                            c4664o.f18135H = bundle3;
                                            C4665P c4665p2 = new C4665P(c4664o);
                                            C1300c c1300c = new C1300c();
                                            String url = ((StreamItem) this.f33498H.getValue()).getUrl();
                                            url.getClass();
                                            c1300c.f4445b = url;
                                            c1300c.m2686g(((StreamItem) this.f33498H.getValue()).getUrl());
                                            C5136g0 c5136g05 = this.f33498H;
                                            verifiedFile = ((StreamItem) c5136g05.getValue()).getVerifiedFile();
                                            if (verifiedFile != null) {
                                                c1300c.f4451h = verifiedFile.getCacheKey();
                                            }
                                            clipEndMs = ((StreamItem) c5136g05.getValue()).getClipEndMs();
                                            if (clipEndMs != null) {
                                                long longValue = clipEndMs.longValue();
                                                C4644B c4644b = new C4644B();
                                                long m9277V = AbstractC5617G.m9277V(((StreamItem) c5136g05.getValue()).getClipStartMs());
                                                AbstractC3489c.m6489z(m9277V >= 0);
                                                c4644b.f18005a = m9277V;
                                                c4644b.m7691a(AbstractC5617G.m9277V(longValue));
                                                c1300c.f4448e = new C4646C(c4644b).m7692a();
                                            }
                                            c1300c.f4454k = c4665p2;
                                            String type = ((StreamItem) this.f33498H.getValue()).getType();
                                            String url2 = ((StreamItem) this.f33498H.getValue()).getUrl();
                                            AbstractC5444k.m9028h(type, "type");
                                            AbstractC5444k.m9028h(url2, "url");
                                            EnumC3464x1 m5761a = AbstractC3252A1.m5761a(type, url2);
                                            c1300c.f4447d = m5761a != null ? m5761a.f12528m : "video/mp4";
                                            List list4 = this.f33511x;
                                            InterfaceC5122Z interfaceC5122Z3 = this.f33499I;
                                            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                                            int i9 = 0;
                                            for (Object obj2 : list4) {
                                                int i10 = i9 + 1;
                                                if (i9 < 0) {
                                                    AbstractC1148q.m2353p0();
                                                    throw null;
                                                }
                                                SubtitleItem subtitleItem2 = (SubtitleItem) obj2;
                                                C4660K c4660k = new C4660K(Uri.parse(subtitleItem2.getUrl()));
                                                String mimeType = subtitleItem2.getMimeType();
                                                if (mimeType == null) {
                                                    String url3 = subtitleItem2.getUrl();
                                                    if (!AbstractC7049p.m12340O0(url3, ".vtt", true)) {
                                                        if (AbstractC7049p.m12340O0(url3, ".srt", true)) {
                                                            mimeType = "application/x-subrip";
                                                        } else if (AbstractC7049p.m12340O0(url3, ".ass", true) || AbstractC7049p.m12340O0(url3, ".ssa", true)) {
                                                            mimeType = "text/x-ssa";
                                                        } else if (AbstractC7049p.m12340O0(url3, ".ttml", true) || AbstractC7049p.m12340O0(url3, ".xml", true)) {
                                                            mimeType = "application/ttml+xml";
                                                        }
                                                    }
                                                    mimeType = "text/vtt";
                                                }
                                                c4660k.f18093b = AbstractC4668T.m7742q(mimeType);
                                                c4660k.f18094c = subtitleItem2.getLanguage();
                                                c4660k.f18097f = subtitleItem2.getLabel();
                                                if (z22 && (AbstractC5444k.m9023c(subtitleItem2.getUrl(), (String) interfaceC5122Z3.getValue()) || (((String) interfaceC5122Z3.getValue()) == null && i9 == 0))) {
                                                    c4660k.f18095d = 1;
                                                }
                                                arrayList.add(new C4661L(c4660k));
                                                i9 = i10;
                                            }
                                            c1300c.f4452i = AbstractC8318Q.m13922p(arrayList);
                                            if (this.f33509v) {
                                                C4652F c4652f = new C4652F();
                                                c4652f.f18049d = 1.0f;
                                                c4652f.f18050e = 1.0f;
                                                c1300c.f4455l = new C4654G(c4652f).m7695a();
                                            }
                                            C4662M m6269e = C3467y0.f12539a.m6269e(this.f33495E, ((StreamItem) this.f33498H.getValue()).getUrl(), c1300c);
                                            if (z12) {
                                                c11122w4.stop();
                                                C3057n0 c3057n02 = C3057n0.f11008a;
                                                StringBuilder sb3 = new StringBuilder("PlayerSurface re-attached to loaded item; released decoder for a clean surface resumeMs=");
                                                sb3.append(j9);
                                                sb3.append(" resume=");
                                                z15 = z23;
                                                sb3.append(z15);
                                                c3057n02.m5415e(sb3.toString());
                                            } else {
                                                z15 = z23;
                                            }
                                            c11122w4.mo5675O(m6269e, j9);
                                            c11122w4.mo5702c();
                                            c11122w4.mo5728p(z15);
                                            this.f33501K.setValue(sb2);
                                            C3057n0.f11008a.m5415e("PlayerSurface prepare called playWhenReady=" + z15 + " autoAdvanced=" + this.f33508u);
                                            return c0900b;
                                        }
                                    }
                                    z14 = true;
                                    boolean z222 = z19;
                                    boolean z232 = z11;
                                    c3057n0.m5415e("PlaybackService.configureRequestHeaders refererHost=" + str4 + " playlistKey=" + z21 + " extraHeaders=" + m2323i1 + " avoidCronet=" + avoidCronet + " progressive=" + isProgressive + " live=" + z13 + " cacheBypass=" + z14);
                                    str2 = this.f33512y;
                                    if (str2 == null) {
                                    }
                                    C4664O c4664o2 = new C4664O();
                                    c4664o2.f18137a = this.f33493C;
                                    c4664o2.f18138b = this.f33494D;
                                    str3 = this.f33503M;
                                    if (str3 != null) {
                                    }
                                    Bundle bundle32 = new Bundle();
                                    boolean z242 = this.f33500J;
                                    String str52 = this.f33506s;
                                    boolean z252 = this.f33507t;
                                    C5136g0 c5136g042 = this.f33498H;
                                    bundle32.putBoolean("frogmode.offlineOnly", z242);
                                    bundle32.putString("watch_route", str2);
                                    bundle32.putString("frog.audio.category", str52);
                                    bundle32.putString("frog.audio.sourceLanguage", ((StreamItem) c5136g042.getValue()).getAudio());
                                    bundle32.putBoolean("frog.audio.english", z252);
                                    c4664o2.f18135H = bundle32;
                                    C4665P c4665p22 = new C4665P(c4664o2);
                                    C1300c c1300c2 = new C1300c();
                                    String url4 = ((StreamItem) this.f33498H.getValue()).getUrl();
                                    url4.getClass();
                                    c1300c2.f4445b = url4;
                                    c1300c2.m2686g(((StreamItem) this.f33498H.getValue()).getUrl());
                                    C5136g0 c5136g052 = this.f33498H;
                                    verifiedFile = ((StreamItem) c5136g052.getValue()).getVerifiedFile();
                                    if (verifiedFile != null) {
                                    }
                                    clipEndMs = ((StreamItem) c5136g052.getValue()).getClipEndMs();
                                    if (clipEndMs != null) {
                                    }
                                    c1300c2.f4454k = c4665p22;
                                    String type2 = ((StreamItem) this.f33498H.getValue()).getType();
                                    String url22 = ((StreamItem) this.f33498H.getValue()).getUrl();
                                    AbstractC5444k.m9028h(type2, "type");
                                    AbstractC5444k.m9028h(url22, "url");
                                    EnumC3464x1 m5761a2 = AbstractC3252A1.m5761a(type2, url22);
                                    c1300c2.f4447d = m5761a2 != null ? m5761a2.f12528m : "video/mp4";
                                    List list42 = this.f33511x;
                                    InterfaceC5122Z interfaceC5122Z32 = this.f33499I;
                                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list42, 10));
                                    int i92 = 0;
                                    while (r1.hasNext()) {
                                    }
                                    c1300c2.f4452i = AbstractC8318Q.m13922p(arrayList2);
                                    if (this.f33509v) {
                                    }
                                    C4662M m6269e2 = C3467y0.f12539a.m6269e(this.f33495E, ((StreamItem) this.f33498H.getValue()).getUrl(), c1300c2);
                                    if (z12) {
                                    }
                                    c11122w4.mo5675O(m6269e2, j9);
                                    c11122w4.mo5702c();
                                    c11122w4.mo5728p(z15);
                                    this.f33501K.setValue(sb2);
                                    C3057n0.f11008a.m5415e("PlayerSurface prepare called playWhenReady=" + z15 + " autoAdvanced=" + this.f33508u);
                                    return c0900b;
                                }
                                z11 = true;
                                if (((String) this.f33499I.getValue()) == null) {
                                }
                                C11122w c11122w42 = c11122w2;
                                c11122w42.mo5729p0(c11122w2.mo5747y0().mo1404a().mo1393d(3).mo1403p(3, !z19).mo1391b());
                                C3057n0 c3057n03 = C3057n0.f11008a;
                                String m13838j02 = AbstractC8276x5.m13838j0((StreamItem) this.f33498H.getValue());
                                String m13824c02 = AbstractC8276x5.m13824c0((StreamItem) this.f33498H.getValue());
                                z12 = z18;
                                StreamItem streamItem2 = (StreamItem) this.f33498H.getValue();
                                height = streamItem2.getHeight();
                                if (height == null) {
                                }
                                if (height == null) {
                                }
                                int size2 = this.f33511x.size();
                                StringBuilder m519t2 = AbstractC0203L.m519t("PlayerSurface prepare stream type=", m13838j02, " host=", m13824c02, " height=");
                                m519t2.append(height);
                                m519t2.append(" subtitles=");
                                m519t2.append(size2);
                                m519t2.append(" subtitlesByDefault=");
                                m519t2.append(z19);
                                m519t2.append(" startMs=");
                                m519t2.append(j9);
                                c3057n03.m5415e(m519t2.toString());
                                C0431a c0431a2 = PlaybackService.f26556M;
                                String referer2 = ((StreamItem) this.f33498H.getValue()).getReferer();
                                String playlistKey2 = ((StreamItem) this.f33498H.getValue()).getPlaylistKey();
                                Map<String, String> headers2 = ((StreamItem) this.f33498H.getValue()).getHeaders();
                                boolean avoidCronet2 = ((StreamItem) this.f33498H.getValue()).getAvoidCronet();
                                boolean isProgressive2 = ((StreamItem) this.f33498H.getValue()).isProgressive();
                                z13 = this.f33509v;
                                if (AbstractC5444k.m9023c(this.f33506s, "models")) {
                                }
                                AbstractC5444k.m9028h(headers2, "extraHeaders");
                                PlaybackService.f26564U = playlistKey2;
                                PlaybackService.f26559P = avoidCronet2;
                                PlaybackService.f26560Q = isProgressive2;
                                PlaybackService.f26561R = z20;
                                PlaybackService.f26562S = z13;
                                PlaybackService.f26565V = (referer2 != null || AbstractC7049p.m12354c1(referer2)) ? null : referer2;
                                C1329g m5788S2 = AbstractC3265D2.m5788S(PlaybackService.f26565V, PlaybackService.f26563T, headers2, z13);
                                c3367c3 = PlaybackService.f26557N;
                                if (c3367c3 != null) {
                                }
                                c6491a = PlaybackService.f26558O;
                                if (c6491a != null) {
                                }
                                str = PlaybackService.f26565V;
                                if (str != null) {
                                }
                                String str42 = "none";
                                if (playlistKey2 == null) {
                                }
                                List m2323i12 = AbstractC1147p.m2323i1(headers2.keySet());
                                if (!z13) {
                                }
                                z14 = true;
                                boolean z2222 = z19;
                                boolean z2322 = z11;
                                c3057n03.m5415e("PlaybackService.configureRequestHeaders refererHost=" + str42 + " playlistKey=" + z21 + " extraHeaders=" + m2323i12 + " avoidCronet=" + avoidCronet2 + " progressive=" + isProgressive2 + " live=" + z13 + " cacheBypass=" + z14);
                                str2 = this.f33512y;
                                if (str2 == null) {
                                }
                                C4664O c4664o22 = new C4664O();
                                c4664o22.f18137a = this.f33493C;
                                c4664o22.f18138b = this.f33494D;
                                str3 = this.f33503M;
                                if (str3 != null) {
                                }
                                Bundle bundle322 = new Bundle();
                                boolean z2422 = this.f33500J;
                                String str522 = this.f33506s;
                                boolean z2522 = this.f33507t;
                                C5136g0 c5136g0422 = this.f33498H;
                                bundle322.putBoolean("frogmode.offlineOnly", z2422);
                                bundle322.putString("watch_route", str2);
                                bundle322.putString("frog.audio.category", str522);
                                bundle322.putString("frog.audio.sourceLanguage", ((StreamItem) c5136g0422.getValue()).getAudio());
                                bundle322.putBoolean("frog.audio.english", z2522);
                                c4664o22.f18135H = bundle322;
                                C4665P c4665p222 = new C4665P(c4664o22);
                                C1300c c1300c22 = new C1300c();
                                String url42 = ((StreamItem) this.f33498H.getValue()).getUrl();
                                url42.getClass();
                                c1300c22.f4445b = url42;
                                c1300c22.m2686g(((StreamItem) this.f33498H.getValue()).getUrl());
                                C5136g0 c5136g0522 = this.f33498H;
                                verifiedFile = ((StreamItem) c5136g0522.getValue()).getVerifiedFile();
                                if (verifiedFile != null) {
                                }
                                clipEndMs = ((StreamItem) c5136g0522.getValue()).getClipEndMs();
                                if (clipEndMs != null) {
                                }
                                c1300c22.f4454k = c4665p222;
                                String type22 = ((StreamItem) this.f33498H.getValue()).getType();
                                String url222 = ((StreamItem) this.f33498H.getValue()).getUrl();
                                AbstractC5444k.m9028h(type22, "type");
                                AbstractC5444k.m9028h(url222, "url");
                                EnumC3464x1 m5761a22 = AbstractC3252A1.m5761a(type22, url222);
                                c1300c22.f4447d = m5761a22 != null ? m5761a22.f12528m : "video/mp4";
                                List list422 = this.f33511x;
                                InterfaceC5122Z interfaceC5122Z322 = this.f33499I;
                                ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list422, 10));
                                int i922 = 0;
                                while (r1.hasNext()) {
                                }
                                c1300c22.f4452i = AbstractC8318Q.m13922p(arrayList22);
                                if (this.f33509v) {
                                }
                                C4662M m6269e22 = C3467y0.f12539a.m6269e(this.f33495E, ((StreamItem) this.f33498H.getValue()).getUrl(), c1300c22);
                                if (z12) {
                                }
                                c11122w42.mo5675O(m6269e22, j9);
                                c11122w42.mo5702c();
                                c11122w42.mo5728p(z15);
                                this.f33501K.setValue(sb2);
                                C3057n0.f11008a.m5415e("PlayerSurface prepare called playWhenReady=" + z15 + " autoAdvanced=" + this.f33508u);
                                return c0900b;
                            }
                        }
                        z9 = false;
                        if (!z8) {
                        }
                        long mo5670L02 = c11122w.mo5670L0();
                        boolean mo5653D2 = c11122w.mo5653D();
                        long m8391f2 = this.f33502L.m8391f();
                        boolean booleanValue2 = ((Boolean) ((C9528m0) C2880c2.f10252h.f40064m).getValue()).booleanValue();
                        boolean z172 = this.f33508u;
                        if (z8) {
                        }
                        if (z8) {
                        }
                        long j92 = c7983t5.f33403a;
                        z10 = this.f33509v;
                        if (z10) {
                        }
                        if (z10) {
                        }
                        z11 = true;
                        if (((String) this.f33499I.getValue()) == null) {
                        }
                        C11122w c11122w422 = c11122w2;
                        c11122w422.mo5729p0(c11122w2.mo5747y0().mo1404a().mo1393d(3).mo1403p(3, !z19).mo1391b());
                        C3057n0 c3057n032 = C3057n0.f11008a;
                        String m13838j022 = AbstractC8276x5.m13838j0((StreamItem) this.f33498H.getValue());
                        String m13824c022 = AbstractC8276x5.m13824c0((StreamItem) this.f33498H.getValue());
                        z12 = z18;
                        StreamItem streamItem22 = (StreamItem) this.f33498H.getValue();
                        height = streamItem22.getHeight();
                        if (height == null) {
                        }
                        if (height == null) {
                        }
                        int size22 = this.f33511x.size();
                        StringBuilder m519t22 = AbstractC0203L.m519t("PlayerSurface prepare stream type=", m13838j022, " host=", m13824c022, " height=");
                        m519t22.append(height);
                        m519t22.append(" subtitles=");
                        m519t22.append(size22);
                        m519t22.append(" subtitlesByDefault=");
                        m519t22.append(z19);
                        m519t22.append(" startMs=");
                        m519t22.append(j92);
                        c3057n032.m5415e(m519t22.toString());
                        C0431a c0431a22 = PlaybackService.f26556M;
                        String referer22 = ((StreamItem) this.f33498H.getValue()).getReferer();
                        String playlistKey22 = ((StreamItem) this.f33498H.getValue()).getPlaylistKey();
                        Map<String, String> headers22 = ((StreamItem) this.f33498H.getValue()).getHeaders();
                        boolean avoidCronet22 = ((StreamItem) this.f33498H.getValue()).getAvoidCronet();
                        boolean isProgressive22 = ((StreamItem) this.f33498H.getValue()).isProgressive();
                        z13 = this.f33509v;
                        if (AbstractC5444k.m9023c(this.f33506s, "models")) {
                        }
                        AbstractC5444k.m9028h(headers22, "extraHeaders");
                        PlaybackService.f26564U = playlistKey22;
                        PlaybackService.f26559P = avoidCronet22;
                        PlaybackService.f26560Q = isProgressive22;
                        PlaybackService.f26561R = z20;
                        PlaybackService.f26562S = z13;
                        PlaybackService.f26565V = (referer22 != null || AbstractC7049p.m12354c1(referer22)) ? null : referer22;
                        C1329g m5788S22 = AbstractC3265D2.m5788S(PlaybackService.f26565V, PlaybackService.f26563T, headers22, z13);
                        c3367c3 = PlaybackService.f26557N;
                        if (c3367c3 != null) {
                        }
                        c6491a = PlaybackService.f26558O;
                        if (c6491a != null) {
                        }
                        str = PlaybackService.f26565V;
                        if (str != null) {
                        }
                        String str422 = "none";
                        if (playlistKey22 == null) {
                        }
                        List m2323i122 = AbstractC1147p.m2323i1(headers22.keySet());
                        if (!z13) {
                        }
                        z14 = true;
                        boolean z22222 = z19;
                        boolean z23222 = z11;
                        c3057n032.m5415e("PlaybackService.configureRequestHeaders refererHost=" + str422 + " playlistKey=" + z21 + " extraHeaders=" + m2323i122 + " avoidCronet=" + avoidCronet22 + " progressive=" + isProgressive22 + " live=" + z13 + " cacheBypass=" + z14);
                        str2 = this.f33512y;
                        if (str2 == null) {
                        }
                        C4664O c4664o222 = new C4664O();
                        c4664o222.f18137a = this.f33493C;
                        c4664o222.f18138b = this.f33494D;
                        str3 = this.f33503M;
                        if (str3 != null) {
                        }
                        Bundle bundle3222 = new Bundle();
                        boolean z24222 = this.f33500J;
                        String str5222 = this.f33506s;
                        boolean z25222 = this.f33507t;
                        C5136g0 c5136g04222 = this.f33498H;
                        bundle3222.putBoolean("frogmode.offlineOnly", z24222);
                        bundle3222.putString("watch_route", str2);
                        bundle3222.putString("frog.audio.category", str5222);
                        bundle3222.putString("frog.audio.sourceLanguage", ((StreamItem) c5136g04222.getValue()).getAudio());
                        bundle3222.putBoolean("frog.audio.english", z25222);
                        c4664o222.f18135H = bundle3222;
                        C4665P c4665p2222 = new C4665P(c4664o222);
                        C1300c c1300c222 = new C1300c();
                        String url422 = ((StreamItem) this.f33498H.getValue()).getUrl();
                        url422.getClass();
                        c1300c222.f4445b = url422;
                        c1300c222.m2686g(((StreamItem) this.f33498H.getValue()).getUrl());
                        C5136g0 c5136g05222 = this.f33498H;
                        verifiedFile = ((StreamItem) c5136g05222.getValue()).getVerifiedFile();
                        if (verifiedFile != null) {
                        }
                        clipEndMs = ((StreamItem) c5136g05222.getValue()).getClipEndMs();
                        if (clipEndMs != null) {
                        }
                        c1300c222.f4454k = c4665p2222;
                        String type222 = ((StreamItem) this.f33498H.getValue()).getType();
                        String url2222 = ((StreamItem) this.f33498H.getValue()).getUrl();
                        AbstractC5444k.m9028h(type222, "type");
                        AbstractC5444k.m9028h(url2222, "url");
                        EnumC3464x1 m5761a222 = AbstractC3252A1.m5761a(type222, url2222);
                        c1300c222.f4447d = m5761a222 != null ? m5761a222.f12528m : "video/mp4";
                        List list4222 = this.f33511x;
                        InterfaceC5122Z interfaceC5122Z3222 = this.f33499I;
                        ArrayList arrayList222 = new ArrayList(AbstractC1149r.m2354q0(list4222, 10));
                        int i9222 = 0;
                        while (r1.hasNext()) {
                        }
                        c1300c222.f4452i = AbstractC8318Q.m13922p(arrayList222);
                        if (this.f33509v) {
                        }
                        C4662M m6269e222 = C3467y0.f12539a.m6269e(this.f33495E, ((StreamItem) this.f33498H.getValue()).getUrl(), c1300c222);
                        if (z12) {
                        }
                        c11122w422.mo5675O(m6269e222, j92);
                        c11122w422.mo5702c();
                        c11122w422.mo5728p(z15);
                        this.f33501K.setValue(sb2);
                        C3057n0.f11008a.m5415e("PlayerSurface prepare called playWhenReady=" + z15 + " autoAdvanced=" + this.f33508u);
                        return c0900b;
                    }
                }
            }
        }
        z8 = false;
        C4662M mo5676O032 = c11122w.mo5676O0();
        if (mo5676O032 != null) {
        }
        if (AbstractC5444k.m9023c(bundle == null ? bundle.getString("frog.audio.category") : null, this.f33506s)) {
        }
        z9 = false;
        if (!z8) {
        }
        long mo5670L022 = c11122w.mo5670L0();
        boolean mo5653D22 = c11122w.mo5653D();
        long m8391f22 = this.f33502L.m8391f();
        boolean booleanValue22 = ((Boolean) ((C9528m0) C2880c2.f10252h.f40064m).getValue()).booleanValue();
        boolean z1722 = this.f33508u;
        if (z8) {
        }
        if (z8) {
        }
        long j922 = c7983t5.f33403a;
        z10 = this.f33509v;
        if (z10) {
        }
        if (z10) {
        }
        z11 = true;
        if (((String) this.f33499I.getValue()) == null) {
        }
        C11122w c11122w4222 = c11122w2;
        c11122w4222.mo5729p0(c11122w2.mo5747y0().mo1404a().mo1393d(3).mo1403p(3, !z19).mo1391b());
        C3057n0 c3057n0322 = C3057n0.f11008a;
        String m13838j0222 = AbstractC8276x5.m13838j0((StreamItem) this.f33498H.getValue());
        String m13824c0222 = AbstractC8276x5.m13824c0((StreamItem) this.f33498H.getValue());
        z12 = z18;
        StreamItem streamItem222 = (StreamItem) this.f33498H.getValue();
        height = streamItem222.getHeight();
        if (height == null) {
        }
        if (height == null) {
        }
        int size222 = this.f33511x.size();
        StringBuilder m519t222 = AbstractC0203L.m519t("PlayerSurface prepare stream type=", m13838j0222, " host=", m13824c0222, " height=");
        m519t222.append(height);
        m519t222.append(" subtitles=");
        m519t222.append(size222);
        m519t222.append(" subtitlesByDefault=");
        m519t222.append(z19);
        m519t222.append(" startMs=");
        m519t222.append(j922);
        c3057n0322.m5415e(m519t222.toString());
        C0431a c0431a222 = PlaybackService.f26556M;
        String referer222 = ((StreamItem) this.f33498H.getValue()).getReferer();
        String playlistKey222 = ((StreamItem) this.f33498H.getValue()).getPlaylistKey();
        Map<String, String> headers222 = ((StreamItem) this.f33498H.getValue()).getHeaders();
        boolean avoidCronet222 = ((StreamItem) this.f33498H.getValue()).getAvoidCronet();
        boolean isProgressive222 = ((StreamItem) this.f33498H.getValue()).isProgressive();
        z13 = this.f33509v;
        if (AbstractC5444k.m9023c(this.f33506s, "models")) {
        }
        AbstractC5444k.m9028h(headers222, "extraHeaders");
        PlaybackService.f26564U = playlistKey222;
        PlaybackService.f26559P = avoidCronet222;
        PlaybackService.f26560Q = isProgressive222;
        PlaybackService.f26561R = z20;
        PlaybackService.f26562S = z13;
        PlaybackService.f26565V = (referer222 != null || AbstractC7049p.m12354c1(referer222)) ? null : referer222;
        C1329g m5788S222 = AbstractC3265D2.m5788S(PlaybackService.f26565V, PlaybackService.f26563T, headers222, z13);
        c3367c3 = PlaybackService.f26557N;
        if (c3367c3 != null) {
        }
        c6491a = PlaybackService.f26558O;
        if (c6491a != null) {
        }
        str = PlaybackService.f26565V;
        if (str != null) {
        }
        String str4222 = "none";
        if (playlistKey222 == null) {
        }
        List m2323i1222 = AbstractC1147p.m2323i1(headers222.keySet());
        if (!z13) {
        }
        z14 = true;
        boolean z222222 = z19;
        boolean z232222 = z11;
        c3057n0322.m5415e("PlaybackService.configureRequestHeaders refererHost=" + str4222 + " playlistKey=" + z21 + " extraHeaders=" + m2323i1222 + " avoidCronet=" + avoidCronet222 + " progressive=" + isProgressive222 + " live=" + z13 + " cacheBypass=" + z14);
        str2 = this.f33512y;
        if (str2 == null) {
        }
        C4664O c4664o2222 = new C4664O();
        c4664o2222.f18137a = this.f33493C;
        c4664o2222.f18138b = this.f33494D;
        str3 = this.f33503M;
        if (str3 != null) {
        }
        Bundle bundle32222 = new Bundle();
        boolean z242222 = this.f33500J;
        String str52222 = this.f33506s;
        boolean z252222 = this.f33507t;
        C5136g0 c5136g042222 = this.f33498H;
        bundle32222.putBoolean("frogmode.offlineOnly", z242222);
        bundle32222.putString("watch_route", str2);
        bundle32222.putString("frog.audio.category", str52222);
        bundle32222.putString("frog.audio.sourceLanguage", ((StreamItem) c5136g042222.getValue()).getAudio());
        bundle32222.putBoolean("frog.audio.english", z252222);
        c4664o2222.f18135H = bundle32222;
        C4665P c4665p22222 = new C4665P(c4664o2222);
        C1300c c1300c2222 = new C1300c();
        String url4222 = ((StreamItem) this.f33498H.getValue()).getUrl();
        url4222.getClass();
        c1300c2222.f4445b = url4222;
        c1300c2222.m2686g(((StreamItem) this.f33498H.getValue()).getUrl());
        C5136g0 c5136g052222 = this.f33498H;
        verifiedFile = ((StreamItem) c5136g052222.getValue()).getVerifiedFile();
        if (verifiedFile != null) {
        }
        clipEndMs = ((StreamItem) c5136g052222.getValue()).getClipEndMs();
        if (clipEndMs != null) {
        }
        c1300c2222.f4454k = c4665p22222;
        String type2222 = ((StreamItem) this.f33498H.getValue()).getType();
        String url22222 = ((StreamItem) this.f33498H.getValue()).getUrl();
        AbstractC5444k.m9028h(type2222, "type");
        AbstractC5444k.m9028h(url22222, "url");
        EnumC3464x1 m5761a2222 = AbstractC3252A1.m5761a(type2222, url22222);
        c1300c2222.f4447d = m5761a2222 != null ? m5761a2222.f12528m : "video/mp4";
        List list42222 = this.f33511x;
        InterfaceC5122Z interfaceC5122Z32222 = this.f33499I;
        ArrayList arrayList2222 = new ArrayList(AbstractC1149r.m2354q0(list42222, 10));
        int i92222 = 0;
        while (r1.hasNext()) {
        }
        c1300c2222.f4452i = AbstractC8318Q.m13922p(arrayList2222);
        if (this.f33509v) {
        }
        C4662M m6269e2222 = C3467y0.f12539a.m6269e(this.f33495E, ((StreamItem) this.f33498H.getValue()).getUrl(), c1300c2222);
        if (z12) {
        }
        c11122w4222.mo5675O(m6269e2222, j922);
        c11122w4222.mo5702c();
        c11122w4222.mo5728p(z15);
        this.f33501K.setValue(sb2);
        C3057n0.f11008a.m5415e("PlayerSurface prepare called playWhenReady=" + z15 + " autoAdvanced=" + this.f33508u);
        return c0900b;
    }
}
