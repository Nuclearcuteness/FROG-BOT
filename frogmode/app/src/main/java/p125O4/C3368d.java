package p125O4;

import java.util.Locale;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: O4.d */
/* loaded from: classes3.dex */
public final class C3368d {

    /* renamed from: a */
    public final String f12140a;

    /* renamed from: b */
    public final String f12141b;

    /* renamed from: c */
    public final int f12142c;

    /* renamed from: d */
    public final EnumC3383g f12143d;

    public C3368d(String str, String str2, int i8, EnumC3383g enumC3383g) {
        this.f12140a = str;
        this.f12141b = str2;
        this.f12142c = i8;
        this.f12143d = enumC3383g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final String m6017a() {
        String str;
        String str2;
        String str3 = this.f12140a;
        if (str3 != null) {
            switch (str3.hashCode()) {
                case -2123537834:
                    if (str3.equals("audio/eac3-joc")) {
                        str = "Dolby Digital Plus with Atmos";
                        break;
                    }
                    String m12373v1 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1, m12373v1).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case -1365340241:
                    if (str3.equals("audio/vnd.dts.hd;profile=lbr")) {
                        str = "DTS Express";
                        break;
                    }
                    String m12373v12 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v12, m12373v12).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case -1095064472:
                    if (str3.equals("audio/vnd.dts")) {
                        str = "DTS";
                        break;
                    }
                    String m12373v122 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v122, m12373v122).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case -1003765268:
                    if (str3.equals("audio/vorbis")) {
                        str = "Vorbis";
                        break;
                    }
                    String m12373v1222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1222, m12373v1222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case -53558318:
                    if (str3.equals("audio/mp4a-latm")) {
                        String str4 = this.f12141b;
                        if (str4 != null) {
                            str2 = str4.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(str2, "toLowerCase(...)");
                        } else {
                            str2 = null;
                        }
                        if (!AbstractC5444k.m9023c(str2, "mp4a.40.5")) {
                            if (!AbstractC5444k.m9023c(str2, "mp4a.40.29")) {
                                str = "AAC";
                                break;
                            } else {
                                str = "HE-AAC v2";
                                break;
                            }
                        } else {
                            str = "HE-AAC";
                            break;
                        }
                    }
                    String m12373v12222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v12222, m12373v12222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 187078296:
                    if (str3.equals("audio/ac3")) {
                        str = "Dolby Digital";
                        break;
                    }
                    String m12373v122222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v122222, m12373v122222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 187078297:
                    if (str3.equals("audio/ac4")) {
                        str = "Dolby AC-4";
                        break;
                    }
                    String m12373v1222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1222222, m12373v1222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 187094639:
                    if (str3.equals("audio/raw")) {
                        str = "PCM";
                        break;
                    }
                    String m12373v12222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v12222222, m12373v12222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 550520934:
                    if (str3.equals("audio/vnd.dts.uhd;profile=p2")) {
                        str = "DTS:X";
                        break;
                    }
                    String m12373v122222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v122222222, m12373v122222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1504578661:
                    if (str3.equals("audio/eac3")) {
                        str = "Dolby Digital Plus";
                        break;
                    }
                    String m12373v1222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1222222222, m12373v1222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1504619009:
                    if (str3.equals("audio/flac")) {
                        str = "FLAC";
                        break;
                    }
                    String m12373v12222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v12222222222, m12373v12222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1504831518:
                    if (str3.equals("audio/mpeg")) {
                        str = "MP3";
                        break;
                    }
                    String m12373v122222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v122222222222, m12373v122222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1504891608:
                    if (str3.equals("audio/opus")) {
                        str = "Opus";
                        break;
                    }
                    String m12373v1222222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1222222222222, m12373v1222222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1505942594:
                    if (str3.equals("audio/vnd.dts.hd")) {
                        str = "DTS-HD";
                        break;
                    }
                    String m12373v12222222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v12222222222222, m12373v12222222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                case 1556697186:
                    if (str3.equals("audio/true-hd")) {
                        str = "Dolby TrueHD";
                        break;
                    }
                    String m12373v122222222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v122222222222222, m12373v122222222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
                default:
                    String m12373v1222222222222222 = AbstractC7049p.m12373v1('/', str3, str3);
                    str = AbstractC7049p.m12376y1(';', m12373v1222222222222222, m12373v1222222222222222).toUpperCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toUpperCase(...)");
                    break;
            }
        } else {
            str = null;
        }
        int i8 = this.f12142c;
        String m511l = i8 <= 0 ? null : i8 == 1 ? "Mono" : i8 == 2 ? "Stereo" : i8 == 6 ? "5.1" : i8 == 8 ? "7.1" : AbstractC0203L.m511l(i8, " channels");
        EnumC3383g enumC3383g = this.f12143d;
        return AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str, m511l, enumC3383g != null ? enumC3383g.f12220m : null}), " · ", null, null, 0, null, null, 62);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3368d)) {
            return false;
        }
        C3368d c3368d = (C3368d) obj;
        return AbstractC5444k.m9023c(this.f12140a, c3368d.f12140a) && AbstractC5444k.m9023c(this.f12141b, c3368d.f12141b) && this.f12142c == c3368d.f12142c && this.f12143d == c3368d.f12143d;
    }

    public final int hashCode() {
        String str = this.f12140a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f12141b;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f12142c) * 31;
        EnumC3383g enumC3383g = this.f12143d;
        return hashCode2 + (enumC3383g != null ? enumC3383g.hashCode() : 0);
    }

    public final String toString() {
        return "AudioOutputFormat(sampleMimeType=" + this.f12140a + ", codecs=" + this.f12141b + ", channelCount=" + this.f12142c + ", route=" + this.f12143d + ")";
    }
}
