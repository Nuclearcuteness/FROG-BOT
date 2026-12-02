package p085J7;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRelationConnection;
import com.anilili.data.model.MediaTitle;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.StudioConnection;
import com.anilili.data.model.Trailer;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p026D.C0482E;
import p031D4.C0610Y;
import p041E6.C0907f;
import p041E6.C0913l;
import p044F0.AbstractC1022e0;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1127I;
import p057G4.AbstractC1258P;
import p059G6.C1326d;
import p062H0.AbstractC1365V;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p062H0.InterfaceC1396n;
import p064H2.C1426f;
import p069I.AbstractC1523g;
import p070I0.AbstractC1577W;
import p070I0.C1554K;
import p070I0.C1594d;
import p074I4.C1764b;
import p091K4.AbstractC2209P5;
import p091K4.C2394d2;
import p091K4.C2550o4;
import p091K4.C2564p4;
import p091K4.C2578q4;
import p109M4.C3057n0;
import p113N0.C3162j;
import p113N0.C3164l;
import p121O0.AbstractC3222j;
import p121O0.C3221i;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3616L;
import p150R4.C3888g0;
import p150R4.C3938q0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p172U1.AbstractC4668T;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p184V4.EnumC4915F0;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5176B;
import p193W4.C5280L;
import p193W4.C5283M;
import p193W4.C5292P;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p219Z4.C5820d;
import p219Z4.C5821e;
import p222a.AbstractC5852a;
import p244c1.AbstractC6456k;
import p244c1.C6455j;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p295i0.AbstractC7737p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: J7.d */
/* loaded from: classes3.dex */
public abstract class AbstractC1957d {

    /* renamed from: a */
    public static C11428g f7066a;

    /* renamed from: b */
    public static C11428g f7067b;

    /* renamed from: c */
    public static C11428g f7068c;

    /* renamed from: d */
    public static C11428g f7069d;

    /* renamed from: e */
    public static C11428g f7070e;

    /* renamed from: f */
    public static C11428g f7071f;

    /* renamed from: g */
    public static C11428g f7072g;

    /* renamed from: h */
    public static C11428g f7073h;

    /* renamed from: i */
    public static C11428g f7074i;

    /* renamed from: j */
    public static C11428g f7075j;

    /* renamed from: k */
    public static C11428g f7076k;

    /* renamed from: A */
    public static int m4040A(String str) {
        int i8;
        char c6;
        if (str == null) {
            return -1;
        }
        String m7742q = AbstractC4668T.m7742q(str);
        m7742q.getClass();
        switch (m7742q.hashCode()) {
            case -2123537834:
                i8 = 20;
                if (m7742q.equals("audio/eac3-joc")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1662384011:
                i8 = 20;
                if (m7742q.equals("video/mp2p")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1662384007:
                i8 = 20;
                if (m7742q.equals("video/mp2t")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -1662095187:
                i8 = 20;
                if (m7742q.equals("video/webm")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -1606874997:
                i8 = 20;
                if (m7742q.equals("audio/amr-wb")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -1487656890:
                i8 = 20;
                if (m7742q.equals("image/avif")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case -1487464693:
                i8 = 20;
                if (m7742q.equals("image/heic")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case -1487464690:
                i8 = 20;
                if (m7742q.equals("image/heif")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case -1487394660:
                i8 = 20;
                if (m7742q.equals("image/jpeg")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case -1487018032:
                i8 = 20;
                if (m7742q.equals("image/webp")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case -1248337486:
                i8 = 20;
                if (m7742q.equals("application/mp4")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case -1079884372:
                i8 = 20;
                if (m7742q.equals("video/x-msvideo")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case -1004728940:
                i8 = 20;
                if (m7742q.equals("text/vtt")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case -879272239:
                i8 = 20;
                if (m7742q.equals("image/bmp")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            case -879258763:
                i8 = 20;
                if (m7742q.equals("image/png")) {
                    c6 = 14;
                    break;
                }
                c6 = 65535;
                break;
            case -387023398:
                i8 = 20;
                if (m7742q.equals("audio/x-matroska")) {
                    c6 = 15;
                    break;
                }
                c6 = 65535;
                break;
            case -43467528:
                i8 = 20;
                if (m7742q.equals("application/webm")) {
                    c6 = 16;
                    break;
                }
                c6 = 65535;
                break;
            case 13915911:
                i8 = 20;
                if (m7742q.equals("video/x-flv")) {
                    c6 = 17;
                    break;
                }
                c6 = 65535;
                break;
            case 187078296:
                i8 = 20;
                if (m7742q.equals("audio/ac3")) {
                    c6 = 18;
                    break;
                }
                c6 = 65535;
                break;
            case 187078297:
                i8 = 20;
                if (m7742q.equals("audio/ac4")) {
                    c6 = 19;
                    break;
                }
                c6 = 65535;
                break;
            case 187078669:
                i8 = 20;
                if (m7742q.equals("audio/amr")) {
                    c6 = 20;
                    break;
                }
                c6 = 65535;
                break;
            case 187090232:
                i8 = 20;
                if (m7742q.equals("audio/mp4")) {
                    c6 = 21;
                    break;
                }
                c6 = 65535;
                break;
            case 187091926:
                i8 = 20;
                if (m7742q.equals("audio/ogg")) {
                    c6 = 22;
                    break;
                }
                c6 = 65535;
                break;
            case 187099443:
                i8 = 20;
                if (m7742q.equals("audio/wav")) {
                    c6 = 23;
                    break;
                }
                c6 = 65535;
                break;
            case 1331848029:
                i8 = 20;
                if (m7742q.equals("video/mp4")) {
                    c6 = 24;
                    break;
                }
                c6 = 65535;
                break;
            case 1503095341:
                i8 = 20;
                if (m7742q.equals("audio/3gpp")) {
                    c6 = 25;
                    break;
                }
                c6 = 65535;
                break;
            case 1504578661:
                i8 = 20;
                if (m7742q.equals("audio/eac3")) {
                    c6 = 26;
                    break;
                }
                c6 = 65535;
                break;
            case 1504619009:
                i8 = 20;
                if (m7742q.equals("audio/flac")) {
                    c6 = 27;
                    break;
                }
                c6 = 65535;
                break;
            case 1504824762:
                i8 = 20;
                if (m7742q.equals("audio/midi")) {
                    c6 = 28;
                    break;
                }
                c6 = 65535;
                break;
            case 1504831518:
                i8 = 20;
                if (m7742q.equals("audio/mpeg")) {
                    c6 = 29;
                    break;
                }
                c6 = 65535;
                break;
            case 1505118770:
                i8 = 20;
                if (m7742q.equals("audio/webm")) {
                    c6 = 30;
                    break;
                }
                c6 = 65535;
                break;
            case 2039520277:
                i8 = 20;
                if (m7742q.equals("video/x-matroska")) {
                    c6 = 31;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                i8 = 20;
                break;
        }
        switch (c6) {
        }
        return -1;
    }

    /* renamed from: B */
    public static int m4041B(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    /* renamed from: C */
    public static String m4042C(Context context, File file, String str) {
        Uri uri;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "application/zip");
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Frog Anime");
        contentValues.put("is_pending", (Integer) 1);
        uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
        Uri insert = contentResolver.insert(uri, contentValues);
        if (insert == null) {
            return null;
        }
        OutputStream openOutputStream = contentResolver.openOutputStream(insert);
        if (openOutputStream == null) {
            contentResolver.delete(insert, null, null);
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
            try {
                AbstractC5852a.m9683v(bufferedInputStream, openOutputStream);
                bufferedInputStream.close();
                openOutputStream.close();
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("is_pending", (Integer) 0);
                contentResolver.update(insert, contentValues2, null, null);
                return "Downloads/Frog Anime/".concat(str);
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: D */
    public static final boolean m4043D(int i8) {
        return i8 == -1000000000;
    }

    /* renamed from: E */
    public static boolean m4044E() {
        return C1958e.f7077d;
    }

    /* renamed from: F */
    public static final boolean m4045F(String str) {
        AbstractC5444k.m9028h(str, "query");
        String m12388F0 = AbstractC7056w.m12388F0(AbstractC2209P5.m4368j(str), " ", "", false);
        if (m12388F0.length() >= 4) {
            List<String> m2345h0 = AbstractC1148q.m2345h0("onepace", "onepiece");
            if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                for (String str2 : m2345h0) {
                    if (AbstractC7056w.m12391I0(str2, m12388F0, false) || AbstractC7049p.m12340O0(m12388F0, str2, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: G */
    public static final Media m4046G(Integer num) {
        return new Media(-1000000000, (Integer) null, new MediaTitle("One Pace", "One Pace", (String) null, "One Pace", 4, (AbstractC5439f) null), "One Pace is a fan project that recuts the One Piece anime to bring it more in line with the pacing of Eiichiro Oda's manga: filler scenes not in the source material are removed, animation errors fixed and subtitles corrected.<br><br>Episodes are listed in watch order, arc by arc. From onepace.net.", new CoverImage("https://s4.anilist.co/file/anilistcdn/media/anime/cover/large/bx21-ELSYx3yMPcKM.jpg", "https://s4.anilist.co/file/anilistcdn/media/anime/cover/large/bx21-ELSYx3yMPcKM.jpg", "#e49335"), "https://s4.anilist.co/file/anilistcdn/media/anime/banner/21-wf37VakJmZqs.jpg", "TV", (String) null, (Integer) 2013, (num == null || num.intValue() <= 0) ? null : num, (Integer) null, "RELEASING", (Integer) null, (Integer) null, (Integer) null, (Integer) null, false, "JP", AbstractC1148q.m2345h0("Action", "Adventure", "Comedy", "Drama", "Fantasy"), (List) null, (StudioConnection) null, (NextAiringEpisode) null, (FuzzyDate) null, (FuzzyDate) null, (Trailer) null, (MediaRelationConnection) null, (List) null, 133821570, (AbstractC5439f) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0123, code lost:
    
        r24 = r0;
        r22 = r1;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1764b m4047H(GZIPInputStream gZIPInputStream) {
        int i8;
        byte[] bArr;
        byte b8;
        int i9;
        Integer num;
        int i10;
        Integer m1224B;
        byte b9;
        int i11 = 1;
        C0482E c0482e = new C0482E(AbstractC5852a.m9651N(gZIPInputStream));
        int i12 = c0482e.f1710n;
        while (true) {
            i8 = c0482e.f1710n;
            bArr = (byte[]) c0482e.f1711o;
            b8 = 10;
            if (i8 >= bArr.length || bArr[i8] == 10) {
                break;
            }
            c0482e.f1710n = i8 + 1;
        }
        String str = new String(bArr, i12, i8 - i12, AbstractC7034a.f28352a);
        byte b10 = 13;
        String m12336H1 = AbstractC7049p.m12336H1(str, '\r');
        int i13 = c0482e.f1710n;
        if (i13 < bArr.length) {
            c0482e.f1710n = i13 + 1;
        }
        char c6 = '\t';
        List m12369r1 = AbstractC7049p.m12369r1(m12336H1, new char[]{'\t'}, 0, 6);
        if (!AbstractC5444k.m9023c(AbstractC1147p.m2301M0(m12369r1), "#anilili-neighbours")) {
            throw new IllegalArgumentException("Not a neighbour file");
        }
        String str2 = (String) AbstractC1147p.m2302N0(1, m12369r1);
        Integer m12394L0 = str2 != null ? AbstractC7056w.m12394L0(str2) : null;
        if (m12394L0 == null || m12394L0.intValue() != 1) {
            throw new IllegalArgumentException(("Unsupported neighbour file version " + m12394L0).toString());
        }
        String str3 = (String) AbstractC1147p.m2302N0(2, m12369r1);
        int[] iArr = new int[32768];
        int[] iArr2 = new int[32768];
        byte[] bArr2 = new byte[32768];
        int[] iArr3 = new int[32769];
        int[] iArr4 = new int[524288];
        byte[] bArr3 = new byte[524288];
        int i14 = 0;
        int i15 = 0;
        boolean z8 = true;
        while (true) {
            while (true) {
                i9 = c0482e.f1710n;
                if (i9 >= bArr.length || !((b9 = bArr[i9]) == b8 || b9 == b10)) {
                    break;
                }
                c0482e.f1710n = i9 + i11;
            }
            if (i9 >= bArr.length) {
                break;
            }
            Integer m1224B2 = c0482e.m1224B();
            if (m1224B2 == null || !c0482e.m1231L(c6)) {
                c0482e.m1232M();
            } else {
                Integer m1224B3 = c0482e.m1224B();
                int intValue = m1224B3 != null ? m1224B3.intValue() : m1224B2.intValue();
                c0482e.m1231L(c6);
                Integer m1224B4 = c0482e.m1224B();
                int intValue2 = m1224B4 != null ? m1224B4.intValue() : 0;
                c0482e.m1231L(c6);
                int i16 = i14;
                while (true) {
                    Integer m1224B5 = c0482e.m1224B();
                    if (m1224B5 == null) {
                        break;
                    }
                    int intValue3 = m1224B5.intValue();
                    if (!c0482e.m1231L(':') || (m1224B = c0482e.m1224B()) == null) {
                        break;
                    }
                    int intValue4 = m1224B.intValue();
                    num = m1224B2;
                    if (i16 == iArr4.length) {
                        int i17 = i16 * 2;
                        iArr4 = Arrays.copyOf(iArr4, i17);
                        AbstractC5444k.m9027g(iArr4, "copyOf(...)");
                        byte[] copyOf = Arrays.copyOf(bArr3, i17);
                        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                        bArr3 = copyOf;
                    }
                    iArr4[i16] = intValue3;
                    i10 = intValue;
                    bArr3[i16] = (byte) AbstractC3487a.m6301E(intValue4, 1, 100);
                    i16++;
                    if (!c0482e.m1231L(',')) {
                        break;
                    }
                    intValue = i10;
                    m1224B2 = num;
                }
                c0482e.m1232M();
                if (i15 == iArr.length) {
                    int i18 = i15 * 2;
                    int[] copyOf2 = Arrays.copyOf(iArr, i18);
                    AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
                    int[] copyOf3 = Arrays.copyOf(iArr2, i18);
                    AbstractC5444k.m9027g(copyOf3, "copyOf(...)");
                    bArr2 = Arrays.copyOf(bArr2, i18);
                    AbstractC5444k.m9027g(bArr2, "copyOf(...)");
                    int[] copyOf4 = Arrays.copyOf(iArr3, i18 + 1);
                    AbstractC5444k.m9027g(copyOf4, "copyOf(...)");
                    iArr = copyOf2;
                    iArr3 = copyOf4;
                    iArr2 = copyOf3;
                }
                if (i15 > 0 && iArr[i15 - 1] >= num.intValue()) {
                    z8 = false;
                }
                iArr[i15] = num.intValue();
                iArr2[i15] = i10;
                bArr2[i15] = (byte) intValue2;
                iArr3[i15] = i14;
                i15++;
                i14 = i16;
            }
            i11 = 1;
            b10 = 13;
            c6 = '\t';
            b8 = 10;
        }
        iArr3[i15] = i14;
        if (z8) {
            int[] copyOf5 = Arrays.copyOf(iArr, i15);
            AbstractC5444k.m9027g(copyOf5, "copyOf(...)");
            int[] copyOf6 = Arrays.copyOf(iArr2, i15);
            AbstractC5444k.m9027g(copyOf6, "copyOf(...)");
            byte[] copyOf7 = Arrays.copyOf(bArr2, i15);
            AbstractC5444k.m9027g(copyOf7, "copyOf(...)");
            int[] copyOf8 = Arrays.copyOf(iArr3, i15 + 1);
            AbstractC5444k.m9027g(copyOf8, "copyOf(...)");
            int[] copyOf9 = Arrays.copyOf(iArr4, i14);
            AbstractC5444k.m9027g(copyOf9, "copyOf(...)");
            byte[] copyOf10 = Arrays.copyOf(bArr3, i14);
            AbstractC5444k.m9027g(copyOf10, "copyOf(...)");
            return new C1764b(copyOf5, copyOf6, copyOf7, copyOf8, copyOf9, copyOf10, str3);
        }
        int i19 = 0;
        List m2324j1 = AbstractC1147p.m2324j1(AbstractC3487a.m6345m0(0, i15), new C1554K(2, iArr));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2324j1) {
            if (hashSet.add(Integer.valueOf(iArr[((Number) obj).intValue()]))) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i20 = 0;
        int i21 = 0;
        while (i21 < size) {
            Object obj2 = arrayList.get(i21);
            i21++;
            int intValue5 = ((Number) obj2).intValue();
            i20 += iArr3[intValue5 + 1] - iArr3[intValue5];
        }
        int[] iArr5 = new int[arrayList.size()];
        int[] iArr6 = new int[arrayList.size()];
        byte[] bArr4 = new byte[arrayList.size()];
        int[] iArr7 = new int[arrayList.size() + 1];
        int[] iArr8 = new int[i20];
        byte[] bArr5 = new byte[i20];
        int size2 = arrayList.size();
        int i22 = 0;
        int i23 = 0;
        while (i19 < size2) {
            Object obj3 = arrayList.get(i19);
            int i24 = i19 + 1;
            int i25 = i22 + 1;
            if (i22 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            int intValue6 = ((Number) obj3).intValue();
            iArr5[i22] = iArr[intValue6];
            iArr6[i22] = iArr2[intValue6];
            bArr4[i22] = bArr2[intValue6];
            iArr7[i22] = i23;
            int i26 = iArr3[intValue6 + 1];
            for (int i27 = iArr3[intValue6]; i27 < i26; i27++) {
                iArr8[i23] = iArr4[i27];
                bArr5[i23] = bArr3[i27];
                i23++;
            }
            i22 = i25;
            i19 = i24;
        }
        iArr7[arrayList.size()] = i23;
        return new C1764b(iArr5, iArr6, bArr4, iArr7, iArr8, bArr5, str3);
    }

    /* renamed from: I */
    public static final JSONObject m4048I(long j8, String str) {
        AbstractC5444k.m9028h(str, "status");
        JSONObject put = new JSONObject().put("status", str).put("afk", false).put("since", str.equals("idle") ? Long.valueOf(j8) : JSONObject.NULL);
        AbstractC5444k.m9027g(put, "put(...)");
        return put;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [V6.a, W6.l] */
    /* renamed from: J */
    public static final void m4049J(C3228p c3228p, int i8, C3162j c3162j) {
        C5707d c5707d = new C5707d(new C3228p[16]);
        List m5621g = c3228p.m5621g(false, false);
        while (true) {
            c5707d.m9504d(c5707d.f22632o, m5621g);
            while (c5707d.m9512l()) {
                C3228p c3228p2 = (C3228p) c5707d.m9514n(c5707d.f22632o - 1);
                if (AbstractC1577W.m3493x(c3228p2)) {
                    C3235w c3235w = C3231s.f11664i;
                    C3223k c3223k = c3228p2.f11631d;
                    LinkedHashMap linkedHashMap = c3223k.f11622m;
                    if (linkedHashMap.containsKey(c3235w)) {
                        continue;
                    } else {
                        AbstractC1383g0 m5617c = c3228p2.m5617c();
                        if (m5617c == null) {
                            AbstractC5779a.m9578V("Expected semantics node to have a coordinator.");
                            throw null;
                        }
                        C6455j m11137u = AbstractC6456k.m11137u(AbstractC1022e0.m2127e(m5617c));
                        if (m11137u.f25994a < m11137u.f25996c && m11137u.f25995b < m11137u.f25997d) {
                            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) AbstractC4759u.m7869K(c3223k, AbstractC3222j.f11600e);
                            Object obj = linkedHashMap.get(C3231s.f11671p);
                            C3221i c3221i = (C3221i) (obj != null ? obj : null);
                            if (interfaceC5044e == null || c3221i == null || ((Number) c3221i.f11593b.mo15a()).floatValue() <= 0.0f) {
                                m5621g = c3228p2.m5621g(false, false);
                            } else {
                                int i9 = i8 + 1;
                                c3162j.mo350c(new C3164l(c3228p2, i9, m11137u, m5617c));
                                m4049J(c3228p2, i9, c3162j);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    /* renamed from: L */
    public static void m4051L(Parcel parcel, int i8, Boolean bool) {
        if (bool == null) {
            return;
        }
        m4065Z(parcel, i8, 4);
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    /* renamed from: M */
    public static void m4052M(Parcel parcel, int i8, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeBundle(bundle);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: N */
    public static String m4053N(Context context, File file, String str) {
        File externalFilesDir;
        boolean z8 = Build.VERSION.SDK_INT < 23 || AbstractC8970b.m15025j(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (z8) {
            externalFilesDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Frog Anime");
        } else {
            C3057n0.f11008a.m5415e("Diagnostics copy has no storage permission; using app storage");
            externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDir == null) {
                return null;
            }
        }
        if (!externalFilesDir.exists() && !externalFilesDir.mkdirs()) {
            return null;
        }
        File file2 = new File(externalFilesDir, str);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2), 8192);
            try {
                AbstractC5852a.m9683v(bufferedInputStream, bufferedOutputStream);
                bufferedOutputStream.close();
                bufferedInputStream.close();
                return z8 ? "Downloads/Frog Anime/".concat(str) : file2.getAbsolutePath();
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    /* renamed from: O */
    public static void m4054O(Parcel parcel, int i8, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeStrongBinder(iBinder);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: P */
    public static void m4055P(Parcel parcel, int i8, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeIntArray(iArr);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: Q */
    public static void m4056Q(Parcel parcel, int i8, long[] jArr) {
        if (jArr == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeLongArray(jArr);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: R */
    public static void m4057R(Parcel parcel, int i8, Parcelable parcelable, int i9) {
        if (parcelable == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcelable.writeToParcel(parcel, i9);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: S */
    public static void m4058S(Parcel parcel, int i8, String str) {
        if (str == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeString(str);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: T */
    public static void m4059T(Parcel parcel, int i8, List list) {
        if (list == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeStringList(list);
        m4064Y(parcel, m4063X);
    }

    /* renamed from: U */
    public static void m4060U(Parcel parcel, int i8, Parcelable[] parcelableArr, int i9) {
        if (parcelableArr == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i9);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        m4064Y(parcel, m4063X);
    }

    /* renamed from: V */
    public static void m4061V(Parcel parcel, int i8, List list) {
        if (list == null) {
            return;
        }
        int m4063X = m4063X(parcel, i8);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            Parcelable parcelable = (Parcelable) list.get(i9);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        m4064Y(parcel, m4063X);
    }

    /* renamed from: W */
    public static void m4062W(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 1);
        }
    }

    /* renamed from: X */
    public static int m4063X(Parcel parcel, int i8) {
        parcel.writeInt(i8 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: Y */
    public static void m4064Y(Parcel parcel, int i8) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i8 - 4);
        parcel.writeInt(dataPosition - i8);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: Z */
    public static void m4065Z(Parcel parcel, int i8, int i9) {
        parcel.writeInt(i8 | (i9 << 16));
    }

    /* renamed from: a */
    public static final void m4066a(int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i10) {
        AbstractC5444k.m9028h(interfaceC5042c, "onJump");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-1476554726);
        int i11 = i10 | (c5155q.m8516e(i8) ? 4 : 2) | (c5155q.m8516e(i9) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            AbstractC4283O0.m7419a(interfaceC5040a, AbstractC6929b.m12224b(1369229010, new C5280L(0, interfaceC5040a), c5155q), null, null, AbstractC6929b.m12224b(509912398, new C5283M(j8), c5155q), AbstractC6929b.m12224b(295083245, new C5292P(i9, i8, j8, interfaceC5042c, interfaceC5040a), c5155q), AbstractC5852a.m9662a(18), 0L, 0L, 0L, 0L, 0.0f, null, c5155q, ((i11 >> 9) & 14) | 1769520, 16156);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3938q0(i8, i9, interfaceC5042c, interfaceC5040a, i10);
        }
    }

    /* renamed from: b */
    public static final void m4067b(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        boolean z9;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1452734344);
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 = i8 | 48;
            z9 = z8;
        } else if ((i8 & 48) == 0) {
            z9 = z8;
            i10 = i8 | (c5155q2.m8522h(z9) ? 32 : 16);
        } else {
            z9 = z8;
            i10 = i8;
        }
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            z12 = z9;
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (i11 != 0) {
                z9 = false;
            }
            InterfaceC5122Z m4118n = AbstractC1965l.m4118n(AbstractC1258P.f4356b, c5155q2);
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q2);
            Integer valueOf = Integer.valueOf(((List) m4118n.getValue()).size());
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(m4118n) | c5155q2.m8520g(m974a);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = new C5821e(m974a, m4118n, null);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q2, valueOf);
            float f8 = 10;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), AbstractC1523g.m3266b(f8));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, C10548x.m17061c(0.35f, ((C4370i0) c5155q2.m8530l(c5115v0)).f16785r), AbstractC10513V.f44630a), 1, ((C4370i0) c5155q2.m8530l(c5115v0)).f16745A, AbstractC1523g.m3266b(f8)), f8);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(-622923331);
            boolean z13 = z9;
            AbstractC4237E3.m7395b("Connection details", null, ((C4370i0) c5155q2.m8530l(c5115v0)).f16786s, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 196614, 0, 65498);
            c5155q.m8506Y(-989919729);
            if (((List) m4118n.getValue()).isEmpty()) {
                AbstractC4237E3.m7395b("Nothing yet.", AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, z13 ? AbstractC3488b.m6368I(10) : AbstractC3488b.m6368I(13), null, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 54, 0, 130992);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
                c5155q2.m8536q(false);
                z10 = z13;
                z11 = true;
            } else {
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
                z10 = z13;
                z11 = true;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, z10 ? 120 : 240, 1), 0.0f, 4, 0.0f, 0.0f, 13);
                c5155q2.m8506Y(-1633490746);
                boolean m8520g2 = c5155q2.m8520g(m4118n) | ((i10 & 112) == 32);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g2 || m8497O2 == c5112u) {
                    m8497O2 = new C5820d(m4118n, z10);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                AbstractC12295c.m19526c(m10201l, m974a, null, null, null, null, false, (InterfaceC5042c) m8497O2, c5155q2, 0, 252);
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(z11);
            z12 = z10;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3888g0(interfaceC7738q, z12, i8, i9, 3);
        }
    }

    /* renamed from: c */
    public static Object m4068c(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* renamed from: d */
    public static final String m4069d(int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        C1326d m7859A = AbstractC4759u.m7859A();
        if (i8 > 0) {
            m7859A.add(i8 + " setting" + (i8 == 1 ? "" : "s"));
        }
        if (i9 > 0) {
            m7859A.add(i9 + " saved");
        }
        if (i13 > 0) {
            m7859A.add(i13 + " list" + (i13 == 1 ? "" : "s"));
        }
        if (i14 > 0) {
            m7859A.add(i14 + " watched");
        }
        if (i10 > 0) {
            m7859A.add(i10 + " continue watching");
        }
        if (i11 > 0) {
            m7859A.add(i11 + " search" + (i11 == 1 ? "" : "es"));
        }
        if (i12 > 0) {
            m7859A.add(i12 + " login" + (i12 == 1 ? "" : "s"));
        }
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), " · ", null, null, 0, null, null, 62);
        return m2306R0.length() == 0 ? "nothing" : m2306R0;
    }

    /* renamed from: e */
    public static final AbstractC7737p m4070e(InterfaceC1396n interfaceC1396n, int i8) {
        AbstractC7737p abstractC7737p = ((AbstractC7737p) interfaceC1396n).f31625m.f31630r;
        if (abstractC7737p == null || (abstractC7737p.f31628p & i8) == 0) {
            return null;
        }
        while (abstractC7737p != null) {
            int i9 = abstractC7737p.f31627o;
            if ((i9 & 2) != 0) {
                return null;
            }
            if ((i9 & i8) != 0) {
                return abstractC7737p;
            }
            abstractC7737p = abstractC7737p.f31630r;
        }
        return null;
    }

    /* renamed from: f */
    public static final ExtractedText m4071f(C5176B c5176b) {
        ExtractedText extractedText = new ExtractedText();
        String str = c5176b.f20867a.f13147m;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j8 = c5176b.f20868b;
        extractedText.selectionStart = C3616L.m6720e(j8);
        extractedText.selectionEnd = C3616L.m6719d(j8);
        extractedText.flags = !AbstractC7049p.m12341P0(c5176b.f20867a.f13147m, '\n') ? 1 : 0;
        return extractedText;
    }

    /* renamed from: g */
    public static final C2550o4 m4072g(String str, C11862s c11862s) {
        C2550o4 c2550o4;
        Object obj;
        String m19048e;
        AbstractC5444k.m9028h(str, "html");
        C6901l c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14907a("\\b(?:var|let|const)\\s+\\w+\\s*=\\s*(\\{[^;]+\\})\\s*;"), str));
        do {
            c2550o4 = null;
            r1 = null;
            r1 = null;
            String str2 = null;
            c2550o4 = null;
            c2550o4 = null;
            c2550o4 = null;
            c2550o4 = null;
            if (!c6901l.hasNext()) {
                break;
            }
            try {
                Object m19040d = c11862s.m19040d((String) ((C1127I) ((C7045l) c6901l.next()).m12317a()).get(1));
                obj = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            } catch (Throwable th) {
                obj = AbstractC4759u.m7903z(th);
            }
            boolean z8 = obj instanceof C0913l;
            Object obj2 = obj;
            if (z8) {
                obj2 = null;
            }
            C11869z c11869z = (C11869z) obj2;
            AbstractC11857n abstractC11857n = c11869z != null ? (AbstractC11857n) c11869z.get("sid") : null;
            AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
            String m19048e2 = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
            AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("pk") : null;
            AbstractC11841E abstractC11841E2 = abstractC11857n2 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n2 : null;
            String m19048e3 = abstractC11841E2 != null ? AbstractC11858o.m19048e(abstractC11841E2) : null;
            if (m19048e2 != null && !AbstractC7049p.m12354c1(m19048e2) && m19048e3 != null && !AbstractC7049p.m12354c1(m19048e3)) {
                Object obj3 = c11869z.get("cap");
                AbstractC11841E abstractC11841E3 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
                if (abstractC11841E3 != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E3)) != null && !AbstractC7049p.m12354c1(m19048e)) {
                    str2 = m19048e;
                }
                c2550o4 = new C2550o4(m19048e2, m19048e3, str2);
            }
        } while (c2550o4 == null);
        return c2550o4;
    }

    /* renamed from: h */
    public static final C2564p4 m4073h(String str) {
        String str2;
        Integer m12394L0;
        String str3;
        Integer m12394L02;
        Pattern compile = Pattern.compile("name\\s*:\\s*[\"'](AES-[A-Z]+)[\"']");
        AbstractC5444k.m9027g(compile, "compile(...)");
        Matcher matcher = compile.matcher(str);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
        if (AbstractC7056w.m12384B0(m6403k != null ? (String) ((C1127I) m6403k.m12317a()).get(1) : null, "AES-GCM", true)) {
            Pattern compile2 = Pattern.compile("getRandomValues\\(new Uint8Array\\((\\d+)\\)\\)");
            AbstractC5444k.m9027g(compile2, "compile(...)");
            Matcher matcher2 = compile2.matcher(str);
            AbstractC5444k.m9027g(matcher2, "matcher(...)");
            C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, str);
            if (m6403k2 != null && (str2 = (String) ((C1127I) m6403k2.m12317a()).get(1)) != null && (m12394L0 = AbstractC7056w.m12394L0(str2)) != null) {
                int intValue = m12394L0.intValue();
                if (1 > intValue || intValue >= 17) {
                    m12394L0 = null;
                }
                if (m12394L0 != null) {
                    int intValue2 = m12394L0.intValue();
                    Pattern compile3 = Pattern.compile("tagLength\\s*:\\s*(\\d+)");
                    AbstractC5444k.m9027g(compile3, "compile(...)");
                    Matcher matcher3 = compile3.matcher(str);
                    AbstractC5444k.m9027g(matcher3, "matcher(...)");
                    C7045l m6403k3 = AbstractC3488b.m6403k(matcher3, 0, str);
                    return new C2564p4(intValue2, (m6403k3 == null || (str3 = (String) ((C1127I) m6403k3.m12317a()).get(1)) == null || (m12394L02 = AbstractC7056w.m12394L0(str3)) == null) ? 128 : m12394L02.intValue());
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public static final String m4074i(String str, String str2) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        return AbstractC8939a.m14909c("\\.m3u8(?:$|[?&])").m12322a(str) ? "hls" : AbstractC7056w.m12384B0(str2, "embed", true) ? "embed" : "mp4";
    }

    /* renamed from: j */
    public static final C2578q4 m4075j(String str) {
        Object obj;
        Object obj2;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(new C7047n("fetch\\(\\s*[\"']([^\"']+)[\"']"), str), new C2394d2(13)));
        Iterator it = m12199B0.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC7049p.m12340O0((String) obj2, "resolve", true)) {
                break;
            }
        }
        String str2 = (String) obj2;
        Iterator it2 = m12199B0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (AbstractC7049p.m12340O0((String) next, "verify", true)) {
                obj = next;
                break;
            }
        }
        return new C2578q4(str2, (String) obj);
    }

    /* renamed from: k */
    public static C1958e m4076k() {
        if (C1958e.f7077d) {
            return new C1958e();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject m4077l(C0610Y c0610y, String str, String str2, String str3, String str4, long j8) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z8;
        JSONObject jSONObject;
        JSONObject put;
        String obj;
        String obj2;
        AbstractC5444k.m9028h(c0610y, "watching");
        AbstractC5444k.m9028h(str4, "status");
        JSONObject put2 = new JSONObject().put("name", AbstractC7049p.m12332D1(128, str)).put("type", 3).put("application_id", Long.parseLong("1545324837306634250")).put("platform", "android");
        String str11 = c0610y.f2163a;
        if (str11 != null && (obj2 = AbstractC7049p.m12333E1(str11).toString()) != null) {
            if (obj2.length() < 2) {
                obj2 = null;
            }
            if (obj2 != null) {
                str5 = AbstractC7049p.m12332D1(128, obj2);
                if (str5 != null) {
                    put2.put("details", str5);
                    put2.put("status_display_type", 2);
                }
                str6 = c0610y.f2164b;
                if (str6 != null) {
                    if (AbstractC7049p.m12354c1(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        Integer num = c0610y.f2166d;
                        if (num == null || num.intValue() <= 0) {
                            num = null;
                        }
                        if (num != null) {
                            str7 = "Ep: " + str6 + "/" + num;
                        } else {
                            str7 = "Ep: ".concat(str6);
                        }
                        str8 = c0610y.f2165c;
                        if (str8 != null || (str9 = AbstractC7049p.m12333E1(str8).toString()) == null || str9.length() <= 0) {
                            str9 = null;
                        }
                        if (str7 == null && str9 != null) {
                            str7 = AbstractC5147m.m8428G(str7, " - ", str9);
                        } else if (str7 == null) {
                            str7 = str9;
                        }
                        if (str7 != null && (obj = AbstractC7049p.m12333E1(str7).toString()) != null) {
                            if (obj.length() < 2) {
                                obj = null;
                            }
                            if (obj != null) {
                                str10 = AbstractC7049p.m12332D1(128, obj);
                                if (str10 != null) {
                                    put2.put("state", str10);
                                }
                                z8 = c0610y.f2171i;
                                if (!z8) {
                                    long j9 = c0610y.f2170h;
                                    if (j9 <= 0) {
                                        put = null;
                                    } else {
                                        long m6303G = j8 - AbstractC3487a.m6303G(c0610y.f2169g, 0L, j9);
                                        put = new JSONObject().put("start", m6303G).put("end", m6303G + c0610y.f2170h);
                                    }
                                    if (put != null) {
                                        put2.put("timestamps", put);
                                    }
                                }
                                jSONObject = new JSONObject();
                                if (str2 != null) {
                                    String str12 = AbstractC7049p.m12354c1(str2) ? null : str2;
                                    if (str12 != null) {
                                        jSONObject.put("large_image", str12);
                                    }
                                }
                                if (str3 != null) {
                                    jSONObject.put("small_image", str3);
                                    if (z8) {
                                        jSONObject.put("small_text", "Paused");
                                    }
                                }
                                if (jSONObject.length() > 0) {
                                    put2.put("assets", jSONObject);
                                }
                                put2.put("buttons", new JSONArray().put(AbstractC7049p.m12332D1(32, "Get Frog Anime")));
                                put2.put("metadata", new JSONObject().put("button_urls", new JSONArray().put(AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, "https://frog-anime.finalant8.chatgpt.site"))));
                                JSONObject put3 = m4048I(j8, str4).put("activities", new JSONArray().put(put2));
                                AbstractC5444k.m9027g(put3, "put(...)");
                                return put3;
                            }
                        }
                        str10 = null;
                        if (str10 != null) {
                        }
                        z8 = c0610y.f2171i;
                        if (!z8) {
                        }
                        jSONObject = new JSONObject();
                        if (str2 != null) {
                        }
                        if (str3 != null) {
                        }
                        if (jSONObject.length() > 0) {
                        }
                        put2.put("buttons", new JSONArray().put(AbstractC7049p.m12332D1(32, "Get Frog Anime")));
                        put2.put("metadata", new JSONObject().put("button_urls", new JSONArray().put(AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, "https://frog-anime.finalant8.chatgpt.site"))));
                        JSONObject put32 = m4048I(j8, str4).put("activities", new JSONArray().put(put2));
                        AbstractC5444k.m9027g(put32, "put(...)");
                        return put32;
                    }
                }
                str7 = null;
                str8 = c0610y.f2165c;
                if (str8 != null) {
                }
                str9 = null;
                if (str7 == null) {
                }
                if (str7 == null) {
                }
                if (str7 != null) {
                    if (obj.length() < 2) {
                    }
                    if (obj != null) {
                    }
                }
                str10 = null;
                if (str10 != null) {
                }
                z8 = c0610y.f2171i;
                if (!z8) {
                }
                jSONObject = new JSONObject();
                if (str2 != null) {
                }
                if (str3 != null) {
                }
                if (jSONObject.length() > 0) {
                }
                put2.put("buttons", new JSONArray().put(AbstractC7049p.m12332D1(32, "Get Frog Anime")));
                put2.put("metadata", new JSONObject().put("button_urls", new JSONArray().put(AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, "https://frog-anime.finalant8.chatgpt.site"))));
                JSONObject put322 = m4048I(j8, str4).put("activities", new JSONArray().put(put2));
                AbstractC5444k.m9027g(put322, "put(...)");
                return put322;
            }
        }
        str5 = null;
        if (str5 != null) {
        }
        str6 = c0610y.f2164b;
        if (str6 != null) {
        }
        str7 = null;
        str8 = c0610y.f2165c;
        if (str8 != null) {
        }
        str9 = null;
        if (str7 == null) {
        }
        if (str7 == null) {
        }
        if (str7 != null) {
        }
        str10 = null;
        if (str10 != null) {
        }
        z8 = c0610y.f2171i;
        if (!z8) {
        }
        jSONObject = new JSONObject();
        if (str2 != null) {
        }
        if (str3 != null) {
        }
        if (jSONObject.length() > 0) {
        }
        put2.put("buttons", new JSONArray().put(AbstractC7049p.m12332D1(32, "Get Frog Anime")));
        put2.put("metadata", new JSONObject().put("button_urls", new JSONArray().put(AbstractC7049p.m12332D1(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, "https://frog-anime.finalant8.chatgpt.site"))));
        JSONObject put3222 = m4048I(j8, str4).put("activities", new JSONArray().put(put2));
        AbstractC5444k.m9027g(put3222, "put(...)");
        return put3222;
    }

    /* renamed from: m */
    public static final JSONObject m4078m(long j8, String str) {
        AbstractC5444k.m9028h(str, "status");
        JSONObject put = m4048I(j8, str).put("activities", new JSONArray());
        AbstractC5444k.m9027g(put, "put(...)");
        return put;
    }

    /* renamed from: n */
    public static final EnumC4915F0 m4079n(EnumC5007q enumC5007q) {
        AbstractC5444k.m9028h(enumC5007q, "<this>");
        switch (enumC5007q.ordinal()) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                return EnumC4915F0.f19690m;
            case 4:
                return EnumC4915F0.f19692o;
            case 5:
                return EnumC4915F0.f19691n;
            case 6:
                return EnumC4915F0.f19693p;
            case 7:
                return EnumC4915F0.f19694q;
            case 8:
                return EnumC4915F0.f19695r;
            default:
                throw new C0907f();
        }
    }

    /* renamed from: o */
    public static final C11428g m4080o() {
        C11428g c11428g = f7068c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.CheckCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(16.59f, 7.58f);
        c5144k0.m8411o(10.0f, 14.17f);
        c5144k0.m8412p(-3.59f, -3.58f);
        c5144k0.m8411o(5.0f, 12.0f);
        c5144k0.m8412p(5.0f, 5.0f);
        c5144k0.m8412p(8.0f, -8.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 2.0f);
        c5144k0.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        c5144k0.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        c5144k0.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        c5144k0.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 20.0f);
        c5144k0.m8407k(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        c5144k0.m8415s(3.58f, -8.0f, 8.0f, -8.0f);
        c5144k0.m8415s(8.0f, 3.58f, 8.0f, 8.0f);
        c5144k0.m8415s(-3.58f, 8.0f, -8.0f, 8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7068c = m18651b;
        return m18651b;
    }

    /* renamed from: p */
    public static final C11428g m4081p() {
        C11428g c11428g = f7075j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.ClosedCaption", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 4.0f);
        c5144k0.m8411o(5.0f, 4.0f);
        c5144k0.m8407k(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(21.0f, 6.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 18.0f);
        c5144k0.m8411o(5.0f, 18.0f);
        c5144k0.m8411o(5.0f, 6.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 15.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8411o(9.5f, 13.0f);
        c5144k0.m8421y(0.5f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(-3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(0.5f);
        c5144k0.m8411o(11.0f, 11.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c5144k0.m8411o(7.0f, 9.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 15.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8410n(-1.5f);
        c5144k0.m8421y(0.5f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(-3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(0.5f);
        c5144k0.m8411o(18.0f, 11.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8407k(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8407k(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7075j = m18651b;
        return m18651b;
    }

    /* renamed from: q */
    public static final C11428g m4082q() {
        C11428g c11428g = f7070e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.FullscreenExit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(5.0f, 16.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-5.0f);
        c5144k0.m8411o(5.0f, 14.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(8.0f, 8.0f);
        c5144k0.m8411o(5.0f, 8.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8411o(10.0f, 5.0f);
        AbstractC0165m.m380C(c5144k0, 8.0f, 5.0f, 3.0f);
        AbstractC0203L.m522w(c5144k0, 14.0f, 19.0f, 2.0f, -3.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-5.0f);
        c5144k0.m8421y(5.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(16.0f, 8.0f);
        c5144k0.m8411o(16.0f, 5.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(5.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8411o(19.0f, 8.0f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7070e = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static C1594d m4083r() {
        if (C1594d.f5622e == null) {
            C1594d c1594d = new C1594d();
            new Rect();
            C1594d.f5622e = c1594d;
        }
        C1594d c1594d2 = C1594d.f5622e;
        AbstractC5444k.m9026f(c1594d2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
        return c1594d2;
    }

    /* renamed from: s */
    public static final C11428g m4084s() {
        C11428g c11428g = f7071f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.LibraryMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(20.0f, 2.0f);
        c5144k0.m8411o(8.0f, 2.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(12.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(22.0f, 4.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(18.0f, 7.0f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8421y(5.5f);
        c5144k0.m8407k(0.0f, 1.38f, -1.12f, 2.5f, -2.5f, 2.5f);
        c5144k0.m8414r(10.0f, 13.88f, 10.0f, 12.5f);
        c5144k0.m8415s(1.12f, -2.5f, 2.5f, -2.5f);
        c5144k0.m8407k(0.57f, 0.0f, 1.08f, 0.19f, 1.5f, 0.51f);
        c5144k0.m8411o(14.0f, 5.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(4.0f, 6.0f);
        c5144k0.m8411o(2.0f, 6.0f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(4.0f, 20.0f);
        c5144k0.m8411o(4.0f, 6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7071f = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static final C11428g m4085t() {
        C11428g c11428g = f7066a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(14.0f, 10.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(11.0f);
        c5144k0.m8420x(10.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 6.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(11.0f);
        c5144k0.m8420x(6.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(18.0f, 14.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(18.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 16.0f);
        c5144k0.m8410n(7.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(3.0f);
        c5144k0.m8420x(16.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7066a = m18651b;
        return m18651b;
    }

    /* renamed from: u */
    public static final AbstractC1365V m4086u(AbstractC1365V abstractC1365V) {
        C1351G c1351g = abstractC1365V.f4776x.f4874x;
        while (true) {
            C1351G m2879s = c1351g.m2879s();
            C1351G c1351g2 = null;
            if ((m2879s != null ? m2879s.f4667p : null) == null) {
                AbstractC1365V mo2824I0 = ((AbstractC1383g0) c1351g.f4651J.f4809d).mo2824I0();
                AbstractC5444k.m9025e(mo2824I0);
                return mo2824I0;
            }
            C1351G m2879s2 = c1351g.m2879s();
            if (m2879s2 != null) {
                c1351g2 = m2879s2.f4667p;
            }
            AbstractC5444k.m9025e(c1351g2);
            C1351G m2879s3 = c1351g.m2879s();
            AbstractC5444k.m9025e(m2879s3);
            c1351g = m2879s3.f4667p;
            AbstractC5444k.m9025e(c1351g);
        }
    }

    /* renamed from: v */
    public static final C11428g m4087v() {
        C11428g c11428g = f7073h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SaveAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 12.0f);
        c5144k0.m8421y(7.0f);
        c5144k0.m8411o(5.0f, 19.0f);
        c5144k0.m8421y(-7.0f);
        c5144k0.m8411o(3.0f, 12.0f);
        c5144k0.m8421y(7.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8421y(-7.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 12.67f);
        c5144k0.m8412p(2.59f, -2.58f);
        c5144k0.m8411o(17.0f, 11.5f);
        c5144k0.m8412p(-5.0f, 5.0f);
        c5144k0.m8412p(-5.0f, -5.0f);
        c5144k0.m8412p(1.41f, -1.41f);
        c5144k0.m8411o(11.0f, 12.67f);
        c5144k0.m8411o(11.0f, 3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7073h = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static final C11428g m4088w() {
        C11428g c11428g = f7076k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Storage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(2.0f, 20.0f);
        c5144k0.m8410n(20.0f);
        c5144k0.m8421y(-4.0f);
        AbstractC0165m.m380C(c5144k0, 2.0f, 16.0f, 4.0f);
        AbstractC0203L.m522w(c5144k0, 4.0f, 17.0f, 2.0f, 2.0f);
        AbstractC0165m.m380C(c5144k0, 4.0f, 19.0f, -2.0f);
        c5144k0.m8413q(2.0f, 4.0f);
        c5144k0.m8421y(4.0f);
        c5144k0.m8410n(20.0f);
        c5144k0.m8411o(22.0f, 4.0f);
        c5144k0.m8411o(2.0f, 4.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(6.0f, 7.0f);
        c5144k0.m8411o(4.0f, 7.0f);
        c5144k0.m8411o(4.0f, 5.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 2.0f, 14.0f, 20.0f, -4.0f);
        AbstractC0165m.m380C(c5144k0, 2.0f, 10.0f, 4.0f);
        AbstractC0203L.m522w(c5144k0, 4.0f, 11.0f, 2.0f, 2.0f);
        AbstractC0165m.m380C(c5144k0, 4.0f, 13.0f, -2.0f);
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7076k = m18651b;
        return m18651b;
    }

    /* renamed from: x */
    public static final C11428g m4089x() {
        C11428g c11428g = f7074i;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 17.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(6.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(3.0f, 17.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(3.0f, 5.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8411o(13.0f, 5.0f);
        c5144k0.m8411o(3.0f, 5.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 21.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.0f, 9.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8411o(3.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(9.0f, 9.0f);
        c5144k0.m8411o(7.0f, 9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(21.0f, 13.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8411o(11.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(15.0f, 9.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(17.0f, 7.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8411o(21.0f, 5.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8411o(17.0f, 3.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f7074i = m18651b;
        return m18651b;
    }

    /* renamed from: y */
    public static final int m4090y(C1426f c1426f, int i8) {
        int i9;
        int following;
        c1426f.m3113e(i8);
        BreakIterator breakIterator = (BreakIterator) c1426f.f4958e;
        if (c1426f.m3118k(breakIterator.following(i8))) {
            c1426f.m3113e(i8);
            i9 = i8;
            while (i9 != -1 && (c1426f.m3120m(i9) || !c1426f.m3118k(i9))) {
                c1426f.m3113e(i9);
                i9 = breakIterator.following(i9);
            }
        } else {
            c1426f.m3113e(i8);
            if (c1426f.m3117j(i8)) {
                if (!breakIterator.isBoundary(i8) || c1426f.m3119l(i8)) {
                    following = breakIterator.following(i8);
                    i9 = following;
                } else {
                    i9 = i8;
                }
            } else if (c1426f.m3119l(i8)) {
                following = breakIterator.following(i8);
                i9 = following;
            } else {
                i9 = -1;
            }
        }
        return i9 == -1 ? i8 : i9;
    }

    /* renamed from: z */
    public static final int m4091z(C1426f c1426f, int i8) {
        int i9;
        int preceding;
        c1426f.m3113e(i8);
        BreakIterator breakIterator = (BreakIterator) c1426f.f4958e;
        if (c1426f.m3120m(breakIterator.preceding(i8))) {
            c1426f.m3113e(i8);
            i9 = i8;
            while (i9 != -1 && (!c1426f.m3120m(i9) || c1426f.m3118k(i9))) {
                c1426f.m3113e(i9);
                i9 = breakIterator.preceding(i9);
            }
        } else {
            c1426f.m3113e(i8);
            if (c1426f.m3119l(i8)) {
                if (!breakIterator.isBoundary(i8) || c1426f.m3117j(i8)) {
                    preceding = breakIterator.preceding(i8);
                    i9 = preceding;
                } else {
                    i9 = i8;
                }
            } else if (c1426f.m3117j(i8)) {
                preceding = breakIterator.preceding(i8);
                i9 = preceding;
            } else {
                i9 = -1;
            }
        }
        return i9 == -1 ? i8 : i9;
    }
}
