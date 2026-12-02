package p162T;

import org.chromium.net.UrlRequest;
import p041E6.C0907f;
import p137Q0.C3617M;
import p188W.C5115V0;
import p188W.C5155q;
import p407v.AbstractC11375i;

/* renamed from: T.M3 */
/* loaded from: classes.dex */
public abstract class AbstractC4277M3 {

    /* renamed from: a */
    public static final C5115V0 f16205a = new C5115V0(C4375j0.f16828z);

    /* renamed from: a */
    public static final C3617M m7418a(int i8, C5155q c5155q) {
        C4272L3 c4272l3 = (C4272L3) c5155q.m8530l(f16205a);
        switch (AbstractC11375i.m18602c(i8)) {
            case 0:
                return c4272l3.f16149j;
            case 1:
                return c4272l3.f16150k;
            case 2:
                return c4272l3.f16151l;
            case 3:
                return c4272l3.f16140a;
            case 4:
                return c4272l3.f16141b;
            case 5:
                return c4272l3.f16142c;
            case 6:
                return c4272l3.f16143d;
            case 7:
                return c4272l3.f16144e;
            case 8:
                return c4272l3.f16145f;
            case 9:
                return c4272l3.f16152m;
            case 10:
                return c4272l3.f16153n;
            case 11:
                return c4272l3.f16154o;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return c4272l3.f16146g;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return c4272l3.f16147h;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return c4272l3.f16148i;
            default:
                throw new C0907f();
        }
    }
}
