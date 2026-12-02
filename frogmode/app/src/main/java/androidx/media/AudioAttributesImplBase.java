package androidx.media;

import java.util.Arrays;
import org.chromium.net.UrlRequest;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f24903a = 0;

    /* renamed from: b */
    public int f24904b = 0;

    /* renamed from: c */
    public int f24905c = 0;

    /* renamed from: d */
    public int f24906d = -1;

    public final boolean equals(Object obj) {
        int i8;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f24904b == audioAttributesImplBase.f24904b) {
            int i9 = this.f24905c;
            int i10 = audioAttributesImplBase.f24905c;
            int i11 = audioAttributesImplBase.f24906d;
            if (i11 == -1) {
                int i12 = audioAttributesImplBase.f24903a;
                int i13 = AudioAttributesCompat.f24899b;
                if ((i10 & 1) != 1) {
                    if ((i10 & 4) != 4) {
                        switch (i12) {
                            case 2:
                                i8 = 0;
                                break;
                            case 3:
                                i8 = 8;
                                break;
                            case 4:
                                i8 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i8 = 5;
                                break;
                            case 6:
                                i8 = 2;
                                break;
                            case 11:
                                i8 = 10;
                                break;
                            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            default:
                                i8 = 3;
                                break;
                            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                i8 = 1;
                                break;
                        }
                    } else {
                        i8 = 6;
                    }
                } else {
                    i8 = 7;
                }
            } else {
                i8 = i11;
            }
            if (i8 == 6) {
                i10 |= 4;
            } else if (i8 == 7) {
                i10 |= 1;
            }
            if (i9 == (i10 & 273) && this.f24903a == audioAttributesImplBase.f24903a && this.f24906d == i11) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f24904b), Integer.valueOf(this.f24905c), Integer.valueOf(this.f24903a), Integer.valueOf(this.f24906d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f24906d != -1) {
            sb.append(" stream=");
            sb.append(this.f24906d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i8 = this.f24903a;
        int i9 = AudioAttributesCompat.f24899b;
        switch (i8) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                str = "USAGE_GAME";
                break;
            case AbstractC12295c.f51960e /* 15 */:
            default:
                str = AbstractC10303E.m16467u(i8, "unknown usage ");
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f24904b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f24905c).toUpperCase());
        return sb.toString();
    }
}
