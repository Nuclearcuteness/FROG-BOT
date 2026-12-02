package p091K4;

import com.anilili.playback.PlaybackService;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p100L4.C2880c2;
import p125O4.C3400j1;
import p125O4.C3404k0;
import p125O4.C3467y0;
import p141Q4.AbstractC3673N;
import p150R4.AbstractC3853Z;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p188W.C5173z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;

/* renamed from: K4.V9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2294V9 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8306m;

    public /* synthetic */ C2294V9(int i8) {
        this.f8306m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f8306m) {
            case 0:
                C2542na c2542na = C2542na.f9166a;
                return "(location.origin === 'https://animepahe.pw' && document.readyState === 'complete' && !/Just a moment/.test(document.title)) ? location.origin : ''";
            case 1:
                return "JSON.stringify({ o: location.origin, t: document.title.slice(0, 60), c: !!document.querySelector('script[src*=\"challenge-platform\"]') })";
            case 2:
                return "location.origin";
            case 3:
                return new C11588d(C2309Wb.INSTANCE, 0);
            case 4:
                return new C11588d(C2145Kb.INSTANCE, 0);
            case 5:
                return new C11588d(C2348Zb.INSTANCE, 0);
            case 6:
                return new C11588d(C2432fc.INSTANCE, 0);
            case 7:
                return new C11588d(C2656vc.INSTANCE, 0);
            case 8:
                return new C11588d(C2145Kb.INSTANCE, 0);
            case 9:
                C11589d0 c11589d0 = C11589d0.f49223a;
                return new C11563G(c11589d0, c11589d0);
            case 10:
                C11589d0 c11589d02 = C11589d0.f49223a;
                return new C11563G(c11589d02, c11589d02);
            case 11:
                String[] iSOLanguages = Locale.getISOLanguages();
                AbstractC5444k.m9027g(iSOLanguages, "getISOLanguages(...)");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (String str : iSOLanguages) {
                    linkedHashSet.add(Locale.forLanguageTag(str).getDisplayLanguage(Locale.US));
                }
                return linkedHashSet;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C11589d0 c11589d03 = C11589d0.f49223a;
                return new C11563G(c11589d03, c11589d03);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C11588d(C3404k0.INSTANCE, 0);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C11588d(C11589d0.f49223a, 0);
            case AbstractC12295c.f51960e /* 15 */:
                C11589d0 c11589d04 = C11589d0.f49223a;
                return new C11563G(c11589d04, c11589d04);
            case 16:
                C3467y0 c3467y0 = C3467y0.f12539a;
                return C3467y0.m6257d();
            case 17:
                C3467y0 c3467y02 = C3467y0.f12539a;
                return C3467y0.m6257d();
            case 18:
                return new C11588d(C3400j1.INSTANCE, 0);
            case 19:
                C12470D c12470d = AbstractC10102f.f43270b;
                if (c12470d == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a = c12470d.m19709a();
                m19709a.f52525k = null;
                m19709a.m19705a(0L, TimeUnit.MILLISECONDS);
                m19709a.m19708d(60L, TimeUnit.SECONDS);
                return new C12470D(m19709a);
            case 20:
                return PlaybackService.f26564U;
            case 21:
                return PlaybackService.f26564U;
            case 22:
                C12470D c12470d2 = AbstractC10102f.f43270b;
                if (c12470d2 == null) {
                    AbstractC5444k.m9032l("httpClient");
                    throw null;
                }
                C12469C m19709a2 = c12470d2.m19709a();
                m19709a2.m19705a(3L, TimeUnit.SECONDS);
                return new C12470D(m19709a2);
            case 23:
                Set set = AbstractC3673N.f13348a;
                return C0900B.f3255a;
            case 24:
                return C0900B.f3255a;
            case 25:
                C5173z c5173z = AbstractC3853Z.f14014a;
                return C0900B.f3255a;
            case 26:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5167i();
                return C0900B.f3255a;
            case 27:
                C2880c2 c2880c22 = C2880c2.f10210a;
                C2880c2.m5167i();
                return C0900B.f3255a;
            case 28:
                return C0900B.f3255a;
            default:
                C5173z c5173z2 = AbstractC4554b0.f17667a;
                return null;
        }
    }
}
