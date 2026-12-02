package p125O4;

import p119N6.C3208b;
import p442z0.AbstractC12295c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.x1 */
/* loaded from: classes3.dex */
public final class EnumC3464x1 {

    /* renamed from: A */
    public static final EnumC3464x1 f12513A;

    /* renamed from: B */
    public static final /* synthetic */ EnumC3464x1[] f12514B;

    /* renamed from: C */
    public static final /* synthetic */ C3208b f12515C;

    /* renamed from: o */
    public static final EnumC3464x1 f12516o;

    /* renamed from: p */
    public static final EnumC3464x1 f12517p;

    /* renamed from: q */
    public static final EnumC3464x1 f12518q;

    /* renamed from: r */
    public static final EnumC3464x1 f12519r;

    /* renamed from: s */
    public static final EnumC3464x1 f12520s;

    /* renamed from: t */
    public static final EnumC3464x1 f12521t;

    /* renamed from: u */
    public static final EnumC3464x1 f12522u;

    /* renamed from: v */
    public static final EnumC3464x1 f12523v;

    /* renamed from: w */
    public static final EnumC3464x1 f12524w;

    /* renamed from: x */
    public static final EnumC3464x1 f12525x;

    /* renamed from: y */
    public static final EnumC3464x1 f12526y;

    /* renamed from: z */
    public static final EnumC3464x1 f12527z;

    /* renamed from: m */
    public final String f12528m;

    /* renamed from: n */
    public final String[] f12529n;

    static {
        EnumC3464x1 enumC3464x1 = new EnumC3464x1("HLS", 0, "application/x-mpegURL", "hls", "m3u8", "application/vnd.apple.mpegurl", "application/mpegurl");
        f12516o = enumC3464x1;
        EnumC3464x1 enumC3464x12 = new EnumC3464x1("DASH", 1, "application/dash+xml", "dash", "mpd");
        f12517p = enumC3464x12;
        EnumC3464x1 enumC3464x13 = new EnumC3464x1("SMOOTH", 2, "application/vnd.ms-sstr+xml", "ss", "smooth", "smoothstreaming", "ism", "isml");
        f12518q = enumC3464x13;
        EnumC3464x1 enumC3464x14 = new EnumC3464x1("RTSP", 3, "application/rtsp", "rtsp");
        f12519r = enumC3464x14;
        EnumC3464x1 enumC3464x15 = new EnumC3464x1("MP4", 4, "video/mp4", "mp4", "m4v", "fmp4", "mov", "video/quicktime");
        f12520s = enumC3464x15;
        EnumC3464x1 enumC3464x16 = new EnumC3464x1("MATROSKA", 5, "video/x-matroska", "mkv", "matroska");
        f12521t = enumC3464x16;
        EnumC3464x1 enumC3464x17 = new EnumC3464x1("WEBM", 6, "video/webm", "webm");
        f12522u = enumC3464x17;
        EnumC3464x1 enumC3464x18 = new EnumC3464x1("TS", 7, "video/mp2t", "ts", "mpegts", "m2ts", "mts");
        f12523v = enumC3464x18;
        EnumC3464x1 enumC3464x19 = new EnumC3464x1("MPEG", 8, "video/mpeg", "mpeg", "mpg", "vob", "ps");
        EnumC3464x1 enumC3464x110 = new EnumC3464x1("FLV", 9, "video/x-flv", "flv");
        f12524w = enumC3464x110;
        EnumC3464x1 enumC3464x111 = new EnumC3464x1("AVI", 10, "video/avi", "avi", "video/x-msvideo", "video/msvideo");
        f12525x = enumC3464x111;
        EnumC3464x1 enumC3464x112 = new EnumC3464x1("OGG", 11, "application/ogg", "ogg", "ogv", "opus", "video/ogg", "audio/ogg");
        f12526y = enumC3464x112;
        EnumC3464x1 enumC3464x113 = new EnumC3464x1("AAC", 12, "audio/mp4a-latm", "aac", "adts", "audio/aac");
        EnumC3464x1 enumC3464x114 = new EnumC3464x1("MP3", 13, "audio/mpeg", "mp3");
        EnumC3464x1 enumC3464x115 = new EnumC3464x1("WAV", 14, "audio/wav", "wav", "audio/x-wav");
        f12527z = enumC3464x115;
        EnumC3464x1 enumC3464x116 = new EnumC3464x1("FLAC", 15, "audio/flac", "flac");
        f12513A = enumC3464x116;
        EnumC3464x1[] enumC3464x1Arr = {enumC3464x1, enumC3464x12, enumC3464x13, enumC3464x14, enumC3464x15, enumC3464x16, enumC3464x17, enumC3464x18, enumC3464x19, enumC3464x110, enumC3464x111, enumC3464x112, enumC3464x113, enumC3464x114, enumC3464x115, enumC3464x116, new EnumC3464x1("M4A", 16, "audio/mp4", "m4a")};
        f12514B = enumC3464x1Arr;
        f12515C = AbstractC12295c.m19540q(enumC3464x1Arr);
    }

    public EnumC3464x1(String str, int i8, String str2, String... strArr) {
        this.f12528m = str2;
        this.f12529n = strArr;
    }

    public static EnumC3464x1 valueOf(String str) {
        return (EnumC3464x1) Enum.valueOf(EnumC3464x1.class, str);
    }

    public static EnumC3464x1[] values() {
        return (EnumC3464x1[]) f12514B.clone();
    }

    /* renamed from: a */
    public final boolean m6251a() {
        return this == f12516o || this == f12517p || this == f12518q || this == f12519r;
    }
}
