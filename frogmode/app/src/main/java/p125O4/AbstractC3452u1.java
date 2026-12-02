package p125O4;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p311j5.AbstractC8939a;

/* renamed from: O4.u1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3452u1 {

    /* renamed from: a */
    public static final Set f12464a = AbstractC1130L.m2244W("srt", "vtt", "ass", "ssa", "ttml", "xml");

    /* renamed from: b */
    public static final Set f12465b = AbstractC1130L.m2244W("application/x-subrip", "application/srt", "text/srt");

    /* renamed from: c */
    public static final Set f12466c = AbstractC1130L.m2244W("text/x-ssa", "application/x-ssa", "text/ass", "application/ass");

    /* renamed from: d */
    public static final Set f12467d = AbstractC1130L.m2244W("application/ttml+xml", "text/xml", "application/xml");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (r7.equals("ur") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01d2, code lost:
    
        r7 = "windows-1256";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        if (r7.equals("uk") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01c4, code lost:
    
        r7 = "windows-1251";
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010d, code lost:
    
        if (r7.equals("sr") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0117, code lost:
    
        if (r7.equals("sl") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01af, code lost:
    
        r7 = "windows-1250";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0121, code lost:
    
        if (r7.equals("sk") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012b, code lost:
    
        if (r7.equals("ru") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0135, code lost:
    
        if (r7.equals("ro") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013f, code lost:
    
        if (r7.equals("pl") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
    
        if (r7.equals("mk") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016f, code lost:
    
        if (r7.equals("hu") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0179, code lost:
    
        if (r7.equals("hr") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018e, code lost:
    
        if (r7.equals("fa") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a3, code lost:
    
        if (r7.equals("cs") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ac, code lost:
    
        if (r7.equals("bs") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b8, code lost:
    
        if (r7.equals("bg") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c1, code lost:
    
        if (r7.equals("be") == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01cd, code lost:
    
        if (r7.equals("ar") == false) goto L129;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m6242a(String str, byte[] bArr) {
        C0911j c0911j;
        C0911j c0911j2;
        Object m7903z;
        String str2;
        Object m7903z2;
        if (bArr.length >= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            c0911j = new C0911j(StandardCharsets.UTF_8, 3);
        } else {
            if (bArr.length >= 2 && bArr[0] == -1 && bArr[1] == -2) {
                c0911j2 = new C0911j(StandardCharsets.UTF_16LE, 2);
            } else if (bArr.length >= 2 && bArr[0] == -2 && bArr[1] == -1) {
                c0911j2 = new C0911j(StandardCharsets.UTF_16BE, 2);
            } else {
                c0911j = null;
            }
            c0911j = c0911j2;
        }
        if (c0911j != null) {
            Charset charset = (Charset) c0911j.f3268m;
            int intValue = ((Number) c0911j.f3269n).intValue();
            return new String(bArr, intValue, bArr.length - intValue, charset);
        }
        CharsetDecoder newDecoder = StandardCharsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            m7903z = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            String str3 = (String) m7903z;
            AbstractC5444k.m9025e(str3);
            return str3;
        }
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m12376y1 = AbstractC7049p.m12376y1('-', lowerCase, lowerCase);
        String m12376y12 = AbstractC7049p.m12376y1('_', m12376y1, m12376y1);
        switch (m12376y12.hashCode()) {
            case 3121:
                break;
            case 3139:
                break;
            case 3141:
                break;
            case 3153:
                break;
            case 3184:
                break;
            case 3239:
                if (m12376y12.equals("el")) {
                    str2 = "windows-1253";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3259:
                break;
            case 3325:
                if (m12376y12.equals("he")) {
                    str2 = "windows-1255";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3338:
                break;
            case 3341:
                break;
            case 3383:
                if (m12376y12.equals("ja")) {
                    str2 = "Shift_JIS";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3428:
                if (m12376y12.equals("ko")) {
                    str2 = "EUC-KR";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3486:
                break;
            case 3580:
                break;
            case 3645:
                break;
            case 3651:
                break;
            case 3672:
                break;
            case 3673:
                break;
            case 3679:
                break;
            case 3700:
                if (m12376y12.equals("th")) {
                    str2 = "windows-874";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3710:
                if (m12376y12.equals("tr")) {
                    str2 = "windows-1254";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3734:
                break;
            case 3741:
                break;
            case 3763:
                if (m12376y12.equals("vi")) {
                    str2 = "windows-1258";
                    break;
                }
                str2 = "windows-1252";
                break;
            case 3886:
                if (m12376y12.equals("zh")) {
                    str2 = "GBK";
                    break;
                }
                str2 = "windows-1252";
                break;
            default:
                str2 = "windows-1252";
                break;
        }
        try {
            m7903z2 = Charset.forName(str2);
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (m7903z2 instanceof C0913l) {
            m7903z2 = charset2;
        }
        AbstractC5444k.m9027g(m7903z2, "getOrDefault(...)");
        return new String(bArr, (Charset) m7903z2);
    }

    /* renamed from: b */
    public static final String m6243b(Context context, Uri uri) {
        String m6244c = m6244c(context, uri, "_display_name");
        String m12327g = m6244c != null ? AbstractC8939a.m14907a("[\\r\\n\\t]").m12327g(AbstractC7049p.m12332D1(160, m6244c), " ") : null;
        return m12327g == null ? "" : m12327g;
    }

    /* renamed from: c */
    public static final String m6244c(Context context, Uri uri, String str) {
        Object m7903z;
        int columnIndex;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex(str)) >= 0 && !query.isNull(columnIndex)) {
                        m7903z = query.getString(columnIndex);
                        query.close();
                    }
                    m7903z = null;
                    query.close();
                } finally {
                }
            } else {
                m7903z = null;
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (String) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: d */
    public static final byte[] m6245d(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        do {
            int read = inputStream.read(bArr);
            if (read < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        } while (byteArrayOutputStream.size() <= 8388608);
        throw new IOException("Subtitle files must be smaller than 8 MB.");
    }

    /* renamed from: e */
    public static final File m6246e(Context context, String str, String str2) {
        AbstractC5444k.m9028h(context, "<this>");
        File file = new File(context.getCacheDir(), "external-subtitles");
        file.mkdirs();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                }
            }
            Iterator it = AbstractC1147p.m2296H0(AbstractC1147p.m2324j1(arrayList, new C3364c0(3)), 20).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        String lowerCase = AbstractC7049p.m12375x1('.', str, "").toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (!f12464a.contains(lowerCase)) {
            lowerCase = null;
        }
        if (lowerCase == null) {
            int hashCode = str2.hashCode();
            if (hashCode == -1004728940) {
                if (str2.equals("text/vtt")) {
                    lowerCase = "vtt";
                }
                lowerCase = "srt";
            } else if (hashCode != 822864842) {
                if (hashCode == 1693976202 && str2.equals("application/ttml+xml")) {
                    lowerCase = "ttml";
                }
                lowerCase = "srt";
            } else {
                if (str2.equals("text/x-ssa")) {
                    lowerCase = "ass";
                }
                lowerCase = "srt";
            }
        }
        return new File(file, UUID.randomUUID() + "." + lowerCase);
    }

    /* renamed from: f */
    public static final String m6247f(String str) {
        String str2;
        if (str != null) {
            str2 = str.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(str2, "toLowerCase(...)");
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        if (str2.equals("text/vtt")) {
            return "vtt";
        }
        if (AbstractC1147p.m2294F0(f12465b, str2)) {
            return "srt";
        }
        if (AbstractC1147p.m2294F0(f12466c, str2)) {
            return "ass";
        }
        if (AbstractC1147p.m2294F0(f12467d, str2)) {
            return "ttml";
        }
        return null;
    }

    /* renamed from: g */
    public static final String m6248g(String str, String str2) {
        AbstractC5444k.m9028h(str, "fileName");
        String m12376y1 = AbstractC7049p.m12376y1('?', str, str);
        String lowerCase = AbstractC7049p.m12376y1('#', m12376y1, m12376y1).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (AbstractC7056w.m12383A0(lowerCase, ".vtt", false) || AbstractC5444k.m9023c(str2, "text/vtt")) {
            return "text/vtt";
        }
        if (AbstractC7056w.m12383A0(lowerCase, ".srt", false) || AbstractC1147p.m2294F0(f12465b, str2)) {
            return "application/x-subrip";
        }
        if (AbstractC7056w.m12383A0(lowerCase, ".ass", false) || AbstractC7056w.m12383A0(lowerCase, ".ssa", false) || AbstractC1147p.m2294F0(f12466c, str2)) {
            return "text/x-ssa";
        }
        if (AbstractC7056w.m12383A0(lowerCase, ".ttml", false) || AbstractC7056w.m12383A0(lowerCase, ".xml", false) || AbstractC1147p.m2294F0(f12467d, str2)) {
            return "application/ttml+xml";
        }
        return null;
    }
}
