package p359p0;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import org.chromium.net.UrlRequest;
import p442z0.AbstractC12295c;

/* renamed from: p0.p */
/* loaded from: classes.dex */
public final class C10540p {

    /* renamed from: a */
    public static final C10540p f44706a = new C10540p();

    /* renamed from: a */
    public final BlendModeColorFilter m17056a(long j8, int i8) {
        AbstractC10518a.m16946d();
        return AbstractC10518a.m16945c(AbstractC10513V.m16884E(j8), AbstractC10513V.m16882C(i8));
    }

    /* renamed from: b */
    public final C10539o m17057b(BlendModeColorFilter blendModeColorFilter) {
        int color;
        BlendMode mode;
        int ordinal;
        int i8;
        color = blendModeColorFilter.getColor();
        long m16893c = AbstractC10513V.m16893c(color);
        mode = blendModeColorFilter.getMode();
        int[] iArr = AbstractC10522c.f44664a;
        ordinal = mode.ordinal();
        switch (iArr[ordinal]) {
            case 1:
                i8 = 0;
                break;
            case 2:
                i8 = 1;
                break;
            case 3:
                i8 = 2;
                break;
            case 4:
            default:
                i8 = 3;
                break;
            case 5:
                i8 = 4;
                break;
            case 6:
                i8 = 5;
                break;
            case 7:
                i8 = 6;
                break;
            case 8:
                i8 = 7;
                break;
            case 9:
                i8 = 8;
                break;
            case 10:
                i8 = 9;
                break;
            case 11:
                i8 = 10;
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                i8 = 11;
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                i8 = 12;
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                i8 = 13;
                break;
            case AbstractC12295c.f51960e /* 15 */:
                i8 = 14;
                break;
            case 16:
                i8 = 15;
                break;
            case 17:
                i8 = 16;
                break;
            case 18:
                i8 = 17;
                break;
            case 19:
                i8 = 18;
                break;
            case 20:
                i8 = 19;
                break;
            case 21:
                i8 = 20;
                break;
            case 22:
                i8 = 21;
                break;
            case 23:
                i8 = 22;
                break;
            case 24:
                i8 = 23;
                break;
            case 25:
                i8 = 24;
                break;
            case 26:
                i8 = 25;
                break;
            case 27:
                i8 = 26;
                break;
            case 28:
                i8 = 27;
                break;
            case 29:
                i8 = 28;
                break;
        }
        return new C10539o(m16893c, i8, blendModeColorFilter);
    }
}
