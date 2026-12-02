package p199X1;

import android.util.Pair;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.UrlRequest;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4711s;
import p442z0.AbstractC12295c;

/* renamed from: X1.f */
/* loaded from: classes3.dex */
public abstract class AbstractC5623f {

    /* renamed from: a */
    public static final byte[] f22470a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final String[] f22471b = {"", "A", "B", "C"};

    /* renamed from: c */
    public static final Pattern f22472c = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: a */
    public static String m9366a(int i8, int i9, int i10) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
    }

    /* renamed from: b */
    public static String m9367b(int i8, int i9, int i10, int i11, boolean z8, int[] iArr) {
        Object[] objArr = {f22471b[i8], Integer.valueOf(i9), Integer.valueOf(i10), Character.valueOf(z8 ? 'H' : 'L'), Integer.valueOf(i11)};
        String str = AbstractC5617G.f22445a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i12 = 0; i12 < length; i12++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i12])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x020f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m9368c(C4711s c4711s) {
        char c6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int parseInt;
        int parseInt2;
        int i15;
        int i16;
        char c8;
        int i17;
        int i18;
        int i19;
        char c9;
        Integer num;
        char c10;
        Integer num2;
        String str = c4711s.f18561k;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        boolean equals = "video/dolby-vision".equals(c4711s.f18564n);
        String str2 = c4711s.f18561k;
        if (!equals) {
            String str3 = split[0];
            str3.getClass();
            switch (str3.hashCode()) {
                case 2986313:
                    if (str3.equals("ac-4")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3004662:
                    if (str3.equals("av01")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3006243:
                    if (str3.equals("avc1")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3006244:
                    if (str3.equals("avc2")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3199032:
                    if (str3.equals("hev1")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3214780:
                    if (str3.equals("hvc1")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3224753:
                    if (str3.equals("iamf")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3356560:
                    if (str3.equals("mp4a")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3475740:
                    if (str3.equals("s263")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3624515:
                    if (str3.equals("vp09")) {
                        c6 = '\t';
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    if (split.length != 4) {
                        AbstractC4069E1.m7236v("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt3 = Integer.parseInt(split[1]);
                            int parseInt4 = Integer.parseInt(split[2]);
                            int parseInt5 = Integer.parseInt(split[3]);
                            if (parseInt3 == 0) {
                                if (parseInt4 == 0) {
                                    i8 = Secp256k1CFunctions.SECP256K1_CONTEXT_VERIFY;
                                }
                                i8 = -1;
                            } else if (parseInt3 != 1) {
                                if (parseInt3 == 2) {
                                    if (parseInt4 == 1) {
                                        i8 = 1026;
                                    } else if (parseInt4 == 2) {
                                        i8 = 1028;
                                    }
                                }
                                i8 = -1;
                            } else if (parseInt4 == 0) {
                                i8 = Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN;
                            } else {
                                if (parseInt4 == 1) {
                                    i8 = 514;
                                }
                                i8 = -1;
                            }
                            if (i8 != -1) {
                                if (parseInt5 == 0) {
                                    i9 = 1;
                                    i10 = -1;
                                } else if (parseInt5 == 1) {
                                    i10 = -1;
                                    i9 = 2;
                                } else if (parseInt5 == 2) {
                                    i10 = -1;
                                    i9 = 4;
                                } else if (parseInt5 == 3) {
                                    i10 = -1;
                                    i9 = 8;
                                } else if (parseInt5 != 4) {
                                    i10 = -1;
                                    i9 = -1;
                                } else {
                                    i10 = -1;
                                    i9 = 16;
                                }
                                if (i9 != i10) {
                                    break;
                                } else {
                                    AbstractC4069E1.m7235u("Unknown AC-4 level: ", parseInt5, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                AbstractC5622e.m9364k("CodecSpecificDataUtil", "Unknown AC-4 profile: " + parseInt3 + "." + parseInt4);
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            AbstractC4069E1.m7236v("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                case 1:
                    if (split.length < 4) {
                        AbstractC4069E1.m7236v("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt6 = Integer.parseInt(split[1]);
                            int parseInt7 = Integer.parseInt(split[2].substring(0, 2));
                            int parseInt8 = Integer.parseInt(split[3]);
                            if (parseInt6 == 0) {
                                if (parseInt8 != 8 && parseInt8 != 10) {
                                    AbstractC4069E1.m7235u("Unknown AV1 bit depth: ", parseInt8, "CodecSpecificDataUtil");
                                    break;
                                } else {
                                    if (parseInt8 == 8) {
                                        i11 = 1;
                                    } else {
                                        C4689h c4689h = c4711s.f18538D;
                                        i11 = (c4689h == null || !(c4689h.f18350d != null || (i12 = c4689h.f18349c) == 7 || i12 == 6)) ? 2 : 4096;
                                    }
                                    switch (parseInt7) {
                                        case 0:
                                            i13 = -1;
                                            i14 = 1;
                                            break;
                                        case 1:
                                            i13 = -1;
                                            i14 = 2;
                                            break;
                                        case 2:
                                            i13 = -1;
                                            i14 = 4;
                                            break;
                                        case 3:
                                            i13 = -1;
                                            i14 = 8;
                                            break;
                                        case 4:
                                            i13 = -1;
                                            i14 = 16;
                                            break;
                                        case 5:
                                            i13 = -1;
                                            i14 = 32;
                                            break;
                                        case 6:
                                            i13 = -1;
                                            i14 = 64;
                                            break;
                                        case 7:
                                            i13 = -1;
                                            i14 = 128;
                                            break;
                                        case 8:
                                            i13 = -1;
                                            i14 = 256;
                                            break;
                                        case 9:
                                            i13 = -1;
                                            i14 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                            break;
                                        case 10:
                                            i13 = -1;
                                            i14 = 1024;
                                            break;
                                        case 11:
                                            i13 = -1;
                                            i14 = 2048;
                                            break;
                                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                            i13 = -1;
                                            i14 = 4096;
                                            break;
                                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                            i13 = -1;
                                            i14 = 8192;
                                            break;
                                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                                            i14 = 16384;
                                            i13 = -1;
                                            break;
                                        case AbstractC12295c.f51960e /* 15 */:
                                            i14 = 32768;
                                            i13 = -1;
                                            break;
                                        case 16:
                                            i14 = 65536;
                                            i13 = -1;
                                            break;
                                        case 17:
                                            i14 = 131072;
                                            i13 = -1;
                                            break;
                                        case 18:
                                            i14 = 262144;
                                            i13 = -1;
                                            break;
                                        case 19:
                                            i14 = 524288;
                                            i13 = -1;
                                            break;
                                        case 20:
                                            i14 = 1048576;
                                            i13 = -1;
                                            break;
                                        case 21:
                                            i14 = 2097152;
                                            i13 = -1;
                                            break;
                                        case 22:
                                            i14 = 4194304;
                                            i13 = -1;
                                            break;
                                        case 23:
                                            i14 = 8388608;
                                            i13 = -1;
                                            break;
                                        default:
                                            i13 = -1;
                                            i14 = -1;
                                            break;
                                    }
                                    if (i14 != i13) {
                                        break;
                                    } else {
                                        AbstractC4069E1.m7235u("Unknown AV1 level: ", parseInt7, "CodecSpecificDataUtil");
                                        break;
                                    }
                                }
                            } else {
                                AbstractC4069E1.m7235u("Unknown AV1 profile: ", parseInt6, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused2) {
                            AbstractC4069E1.m7236v("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                    break;
                case 2:
                case 3:
                    if (split.length < 2) {
                        AbstractC4069E1.m7236v("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            if (split[1].length() != 6) {
                                if (split.length < 3) {
                                    AbstractC5622e.m9364k("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                    break;
                                } else {
                                    parseInt = Integer.parseInt(split[1]);
                                    parseInt2 = Integer.parseInt(split[2]);
                                }
                            } else {
                                parseInt = Integer.parseInt(split[1].substring(0, 2), 16);
                                parseInt2 = Integer.parseInt(split[1].substring(4), 16);
                            }
                            int i20 = parseInt != 66 ? parseInt != 77 ? parseInt != 88 ? parseInt != 100 ? parseInt != 110 ? parseInt != 122 ? parseInt != 244 ? -1 : 64 : 32 : 16 : 8 : 4 : 2 : 1;
                            if (i20 != -1) {
                                switch (parseInt2) {
                                    case 10:
                                        i15 = -1;
                                        i16 = 1;
                                        break;
                                    case 11:
                                        i15 = -1;
                                        i16 = 4;
                                        break;
                                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                        i15 = -1;
                                        i16 = 8;
                                        break;
                                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                                        i15 = -1;
                                        i16 = 16;
                                        break;
                                    default:
                                        switch (parseInt2) {
                                            case 20:
                                                i15 = -1;
                                                i16 = 32;
                                                break;
                                            case 21:
                                                i15 = -1;
                                                i16 = 64;
                                                break;
                                            case 22:
                                                i15 = -1;
                                                i16 = 128;
                                                break;
                                            default:
                                                switch (parseInt2) {
                                                    case 30:
                                                        i15 = -1;
                                                        i16 = 256;
                                                        break;
                                                    case 31:
                                                        i15 = -1;
                                                        i16 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                                        break;
                                                    case 32:
                                                        i15 = -1;
                                                        i16 = 1024;
                                                        break;
                                                    default:
                                                        switch (parseInt2) {
                                                            case 40:
                                                                i15 = -1;
                                                                i16 = 2048;
                                                                break;
                                                            case 41:
                                                                i15 = -1;
                                                                i16 = 4096;
                                                                break;
                                                            case 42:
                                                                i15 = -1;
                                                                i16 = 8192;
                                                                break;
                                                            default:
                                                                switch (parseInt2) {
                                                                    case 50:
                                                                        i16 = 16384;
                                                                        i15 = -1;
                                                                        break;
                                                                    case 51:
                                                                        i16 = 32768;
                                                                        i15 = -1;
                                                                        break;
                                                                    case 52:
                                                                        i16 = 65536;
                                                                        i15 = -1;
                                                                        break;
                                                                    default:
                                                                        i15 = -1;
                                                                        i16 = -1;
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                if (i16 != i15) {
                                    break;
                                } else {
                                    AbstractC4069E1.m7235u("Unknown AVC level: ", parseInt2, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                AbstractC4069E1.m7235u("Unknown AVC profile: ", parseInt, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused3) {
                            AbstractC4069E1.m7236v("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                case 6:
                    if (split.length < 4) {
                        AbstractC4069E1.m7236v("Ignoring malformed IAMF codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt9 = 1 << (Integer.parseInt(split[1]) + 16);
                            String str4 = split[3];
                            str4.getClass();
                            switch (str4.hashCode()) {
                                case 2464863:
                                    if (str4.equals("Opus")) {
                                        c8 = 0;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case 3114792:
                                    if (str4.equals("fLaC")) {
                                        c8 = 1;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case 3238865:
                                    if (str4.equals("ipcm")) {
                                        c8 = 2;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case 3356560:
                                    if (str4.equals("mp4a")) {
                                        c8 = 3;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                default:
                                    c8 = 65535;
                                    break;
                            }
                            switch (c8) {
                                case 0:
                                    i17 = 1;
                                    break;
                                case 1:
                                    i17 = 4;
                                    break;
                                case 2:
                                    i17 = 8;
                                    break;
                                case 3:
                                    i17 = 2;
                                    break;
                                default:
                                    AbstractC5622e.m9364k("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + split[3]);
                                    break;
                            }
                            break;
                        } catch (NumberFormatException e3) {
                            AbstractC5622e.m9365l("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + split[1], e3);
                            return null;
                        }
                    }
                case 7:
                    if (split.length == 3) {
                        try {
                            if ("audio/mp4a-latm".equals(AbstractC4668T.m7731f(Integer.parseInt(split[1], 16)))) {
                                int parseInt10 = Integer.parseInt(split[2]);
                                int i21 = 17;
                                if (parseInt10 != 17) {
                                    i21 = 20;
                                    if (parseInt10 != 20) {
                                        i21 = 23;
                                        if (parseInt10 != 23) {
                                            i21 = 29;
                                            if (parseInt10 != 29) {
                                                i21 = 39;
                                                if (parseInt10 != 39) {
                                                    i21 = 42;
                                                    if (parseInt10 != 42) {
                                                        switch (parseInt10) {
                                                            case 1:
                                                                i21 = 1;
                                                                break;
                                                            case 2:
                                                                i21 = 2;
                                                                break;
                                                            case 3:
                                                                i21 = 3;
                                                                break;
                                                            case 4:
                                                                i21 = 4;
                                                                break;
                                                            case 5:
                                                                i21 = 5;
                                                                break;
                                                            case 6:
                                                                i21 = 6;
                                                                break;
                                                            default:
                                                                i21 = -1;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i21 != -1) {
                                    break;
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            AbstractC4069E1.m7236v("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                            break;
                        }
                    } else {
                        AbstractC4069E1.m7236v("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    }
                    break;
                case '\b':
                    Pair pair = new Pair(1, 1);
                    if (split.length < 3) {
                        AbstractC4069E1.m7236v("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            break;
                        } catch (NumberFormatException unused5) {
                            AbstractC4069E1.m7236v("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                            return pair;
                        }
                    }
                case '\t':
                    if (split.length < 3) {
                        AbstractC4069E1.m7236v("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt11 = Integer.parseInt(split[1]);
                            int parseInt12 = Integer.parseInt(split[2]);
                            int i22 = parseInt11 != 0 ? parseInt11 != 1 ? parseInt11 != 2 ? parseInt11 != 3 ? -1 : 8 : 4 : 2 : 1;
                            if (i22 != -1) {
                                if (parseInt12 == 10) {
                                    i18 = -1;
                                    i19 = 1;
                                } else if (parseInt12 == 11) {
                                    i18 = -1;
                                    i19 = 2;
                                } else if (parseInt12 == 20) {
                                    i18 = -1;
                                    i19 = 4;
                                } else if (parseInt12 == 21) {
                                    i18 = -1;
                                    i19 = 8;
                                } else if (parseInt12 == 30) {
                                    i18 = -1;
                                    i19 = 16;
                                } else if (parseInt12 == 31) {
                                    i18 = -1;
                                    i19 = 32;
                                } else if (parseInt12 == 40) {
                                    i18 = -1;
                                    i19 = 64;
                                } else if (parseInt12 == 41) {
                                    i18 = -1;
                                    i19 = 128;
                                } else if (parseInt12 == 50) {
                                    i18 = -1;
                                    i19 = 256;
                                } else if (parseInt12 != 51) {
                                    switch (parseInt12) {
                                        case 60:
                                            i18 = -1;
                                            i19 = 2048;
                                            break;
                                        case 61:
                                            i18 = -1;
                                            i19 = 4096;
                                            break;
                                        case 62:
                                            i18 = -1;
                                            i19 = 8192;
                                            break;
                                        default:
                                            i18 = -1;
                                            i19 = -1;
                                            break;
                                    }
                                } else {
                                    i18 = -1;
                                    i19 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                }
                                if (i19 != i18) {
                                    break;
                                } else {
                                    AbstractC4069E1.m7235u("Unknown VP9 level: ", parseInt12, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                AbstractC4069E1.m7235u("Unknown VP9 profile: ", parseInt11, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused6) {
                            AbstractC4069E1.m7236v("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
            }
            return null;
        }
        if (split.length < 3) {
            AbstractC4069E1.m7236v("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = f22472c.matcher(split[1]);
        if (!matcher.matches()) {
            AbstractC4069E1.m7236v("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        String group = matcher.group(1);
        if (group != null) {
            switch (group.hashCode()) {
                case 1536:
                    if (group.equals("00")) {
                        c9 = 0;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1537:
                    if (group.equals("01")) {
                        c9 = 1;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1538:
                    if (group.equals("02")) {
                        c9 = 2;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1539:
                    if (group.equals("03")) {
                        c9 = 3;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1540:
                    if (group.equals("04")) {
                        c9 = 4;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1541:
                    if (group.equals("05")) {
                        c9 = 5;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1542:
                    if (group.equals("06")) {
                        c9 = 6;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1543:
                    if (group.equals("07")) {
                        c9 = 7;
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1544:
                    if (group.equals("08")) {
                        c9 = '\b';
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1545:
                    if (group.equals("09")) {
                        c9 = '\t';
                        break;
                    }
                    c9 = 65535;
                    break;
                case 1567:
                    if (group.equals("10")) {
                        c9 = '\n';
                        break;
                    }
                    c9 = 65535;
                    break;
                default:
                    c9 = 65535;
                    break;
            }
            switch (c9) {
                case 0:
                    num = 1;
                    break;
                case 1:
                    num = 2;
                    break;
                case 2:
                    num = 4;
                    break;
                case 3:
                    num = 8;
                    break;
                case 4:
                    num = 16;
                    break;
                case 5:
                    num = 32;
                    break;
                case 6:
                    num = 64;
                    break;
                case 7:
                    num = 128;
                    break;
                case '\b':
                    num = 256;
                    break;
                case '\t':
                    num = Integer.valueOf(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                    break;
                case '\n':
                    num = 1024;
                    break;
            }
            if (num != null) {
                AbstractC4069E1.m7236v("Unknown Dolby Vision profile string: ", group, "CodecSpecificDataUtil");
                return null;
            }
            String str5 = split[2];
            if (str5 != null) {
                switch (str5.hashCode()) {
                    case 1537:
                        if (str5.equals("01")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1538:
                        if (str5.equals("02")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1539:
                        if (str5.equals("03")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1540:
                        if (str5.equals("04")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1541:
                        if (str5.equals("05")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1542:
                        if (str5.equals("06")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1543:
                        if (str5.equals("07")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1544:
                        if (str5.equals("08")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1545:
                        if (str5.equals("09")) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1567:
                        if (str5.equals("10")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1568:
                        if (str5.equals("11")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1569:
                        if (str5.equals("12")) {
                            c10 = 11;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1570:
                        if (str5.equals("13")) {
                            c10 = '\f';
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                switch (c10) {
                    case 0:
                        num2 = 1;
                        break;
                    case 1:
                        num2 = 2;
                        break;
                    case 2:
                        num2 = 4;
                        break;
                    case 3:
                        num2 = 8;
                        break;
                    case 4:
                        num2 = 16;
                        break;
                    case 5:
                        num2 = 32;
                        break;
                    case 6:
                        num2 = 64;
                        break;
                    case 7:
                        num2 = 128;
                        break;
                    case '\b':
                        num2 = 256;
                        break;
                    case '\t':
                        num2 = Integer.valueOf(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                        break;
                    case '\n':
                        num2 = 1024;
                        break;
                    case 11:
                        num2 = 2048;
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        num2 = 4096;
                        break;
                }
                if (num2 == null) {
                    return new Pair(num, num2);
                }
                AbstractC4069E1.m7236v("Unknown Dolby Vision level string: ", str5, "CodecSpecificDataUtil");
                return null;
            }
            num2 = null;
            if (num2 == null) {
            }
        }
        num = null;
        if (num != null) {
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x018d, code lost:
    
        if (r13.equals("H90") == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0275  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m9369d(String str, String[] strArr, C4689h c4689h) {
        int i8;
        Integer num;
        char c6 = 3;
        if (strArr.length < 4) {
            AbstractC4069E1.m7236v("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = f22472c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC4069E1.m7236v("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i8 = 1;
        } else if ("2".equals(group)) {
            i8 = (c4689h == null || c4689h.f18349c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(group)) {
                AbstractC4069E1.m7236v("Unknown HEVC profile string: ", group, "CodecSpecificDataUtil");
                return null;
            }
            i8 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (str2.equals("H30")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 70914:
                    if (str2.equals("H60")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 70917:
                    if (str2.equals("H63")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 71007:
                    break;
                case 71010:
                    if (str2.equals("H93")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 74665:
                    if (str2.equals("L30")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 74758:
                    if (str2.equals("L60")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 74761:
                    if (str2.equals("L63")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 74851:
                    if (str2.equals("L90")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 74854:
                    if (str2.equals("L93")) {
                        c6 = '\t';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193639:
                    if (str2.equals("H120")) {
                        c6 = '\n';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193642:
                    if (str2.equals("H123")) {
                        c6 = 11;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193732:
                    if (str2.equals("H150")) {
                        c6 = '\f';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193735:
                    if (str2.equals("H153")) {
                        c6 = '\r';
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193738:
                    if (str2.equals("H156")) {
                        c6 = 14;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193825:
                    if (str2.equals("H180")) {
                        c6 = 15;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193828:
                    if (str2.equals("H183")) {
                        c6 = 16;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2193831:
                    if (str2.equals("H186")) {
                        c6 = 17;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312803:
                    if (str2.equals("L120")) {
                        c6 = 18;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312806:
                    if (str2.equals("L123")) {
                        c6 = 19;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312896:
                    if (str2.equals("L150")) {
                        c6 = 20;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312899:
                    if (str2.equals("L153")) {
                        c6 = 21;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312902:
                    if (str2.equals("L156")) {
                        c6 = 22;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312989:
                    if (str2.equals("L180")) {
                        c6 = 23;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312992:
                    if (str2.equals("L183")) {
                        c6 = 24;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2312995:
                    if (str2.equals("L186")) {
                        c6 = 25;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    num = 2;
                    break;
                case 1:
                    num = 8;
                    break;
                case 2:
                    num = 32;
                    break;
                case 3:
                    num = 128;
                    break;
                case 4:
                    num = Integer.valueOf(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                    break;
                case 5:
                    num = 1;
                    break;
                case 6:
                    num = 4;
                    break;
                case 7:
                    num = 16;
                    break;
                case '\b':
                    num = 64;
                    break;
                case '\t':
                    num = 256;
                    break;
                case '\n':
                    num = 2048;
                    break;
                case 11:
                    num = 8192;
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    num = 32768;
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    num = 131072;
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    num = 524288;
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                    num = 2097152;
                    break;
                case 16:
                    num = 8388608;
                    break;
                case 17:
                    num = 33554432;
                    break;
                case 18:
                    num = 1024;
                    break;
                case 19:
                    num = 4096;
                    break;
                case 20:
                    num = 16384;
                    break;
                case 21:
                    num = 65536;
                    break;
                case 22:
                    num = 262144;
                    break;
                case 23:
                    num = 1048576;
                    break;
                case 24:
                    num = 4194304;
                    break;
                case 25:
                    num = 16777216;
                    break;
            }
            if (num == null) {
                return new Pair(Integer.valueOf(i8), num);
            }
            AbstractC4069E1.m7236v("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        num = null;
        if (num == null) {
        }
    }
}
