package p109M4;

import android.content.Context;
import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import p005A4.C0158f;
import p005A4.C0163k;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5457x;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC7972S3;
import p349o.AbstractC10303E;
import p423w7.C11862s;

/* renamed from: M4.r0 */
/* loaded from: classes3.dex */
public final class C3065r0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f11046q;

    /* renamed from: r */
    public final /* synthetic */ C3024U f11047r;

    /* renamed from: s */
    public final /* synthetic */ EnumC3025V f11048s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f11049t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3065r0(Context context, C3024U c3024u, EnumC3025V enumC3025V, C5457x c5457x, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11046q = context;
        this.f11047r = c3024u;
        this.f11048s = enumC3025V;
        this.f11049t = c5457x;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3065r0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3065r0(this.f11046q, this.f11047r, this.f11048s, this.f11049t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x00f9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x00fa, code lost:
    
        p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0102, code lost:
    
        p109M4.C3069t0.m5424a("Choose a JPEG, PNG or WebP screenshot.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0107, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0108, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0110, code lost:
    
        p109M4.C3069t0.m5424a("The chosen file is empty.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0115, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009f, code lost:
    
        p109M4.C3069t0.m5424a("The screenshot is larger than 5 MB.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        r18 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a8, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b0, code lost:
    
        if (r14 <= 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b2, code lost:
    
        r2 = new java.io.BufferedInputStream(new java.io.FileInputStream(r13), 8192);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00be, code lost:
    
        r0 = new byte[12];
        r0 = java.util.Arrays.copyOf(r0, java.lang.Math.max(0, r2.read(r0)));
        p195W6.AbstractC5444k.m9027g(r0, "copyOf(...)");
        r0 = p058G5.AbstractC1302e.m2716Z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d5, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d8, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (r13.renameTo(r12) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e0, code lost:
    
        p152R6.AbstractC4000l.m7144u0(r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e7, code lost:
    
        if (r13.delete() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ea, code lost:
    
        p109M4.C3069t0.m5424a("The copied screenshot could not be finalised.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f0, code lost:
    
        r2 = new p109M4.C3002A(r12, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
    
        r13.delete();
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        long j8;
        char c6;
        C3002A c3002a;
        char c8;
        char c9;
        File m7149z0;
        File file;
        ArrayList m9573Q;
        C5455v c5455v;
        ArrayDeque arrayDeque;
        LinkedHashMap m2229h0;
        String m5414w;
        String format;
        String packageName;
        C5457x c5457x;
        InputStream openInputStream;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3069t0 c3069t0 = C3069t0.f11055a;
        Context context = this.f11046q;
        AbstractC5444k.m9025e(context);
        C3069t0.m5425b(context);
        Uri uri = this.f11047r.f10902b;
        if (uri != null) {
            Context context2 = this.f11046q;
            c5457x = this.f11049t;
            File file2 = new File(context2.getCacheDir(), "diagnostic-submission");
            file2.mkdirs();
            File m7149z02 = AbstractC4000l.m7149z0(file2, "selected-screenshot-" + UUID.randomUUID());
            str = null;
            File file3 = new File(m7149z02.getParentFile(), AbstractC5147m.m8442m(m7149z02.getName(), ".tmp"));
            try {
                openInputStream = context2.getContentResolver().openInputStream(uri);
            } catch (Throwable th) {
                try {
                    file3.delete();
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4759u.m7903z(th2);
                    throw th;
                }
            }
            if (openInputStream == null) {
                C3069t0.m5424a("Nothing could be read from the chosen file.");
                throw null;
            }
            BufferedInputStream bufferedInputStream = openInputStream instanceof BufferedInputStream ? (BufferedInputStream) openInputStream : new BufferedInputStream(openInputStream, 8192);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), 8192);
                try {
                    byte[] bArr = new byte[16384];
                    long j9 = 0;
                    j8 = 0;
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read < 0) {
                            break;
                        }
                        j9 += read;
                        if (j9 > 5000000) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, read);
                        file3.delete();
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC3488b.m6408s(bufferedOutputStream, th3);
                        throw th4;
                    }
                }
            } finally {
            }
        } else {
            str = null;
            j8 = 0;
            c6 = 5;
            c3002a = null;
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        C3057n0.m5402f(c3057n0, "share", "report.requested", AbstractC10303E.m16471y("trigger", this.f11048s.f10908m), 8);
        Context context3 = this.f11046q;
        AbstractC5444k.m9025e(context3);
        String str2 = this.f11047r.f10901a;
        synchronized (c3057n0) {
            AbstractC5444k.m9028h(str2, "description");
            c3057n0.m5418r(context3, "report-generation");
            C3072v c3072v = C3057n0.f11013f;
            if (c3072v != null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ArrayBlockingQueue arrayBlockingQueue = c3072v.f11061c;
                C3062q c3062q = new C3062q(countDownLatch);
                c8 = 1;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c9 = 2;
                if (arrayBlockingQueue.offer(c3062q, 2000L, timeUnit)) {
                    countDownLatch.await(2000L, timeUnit);
                }
            } else {
                c8 = 1;
                c9 = 2;
            }
            File m5401d = C3057n0.m5401d(context3);
            File file4 = new File(context3.getCacheDir(), "diagnostics");
            file4.mkdirs();
            C3057n0.m5398a(file4);
            String format2 = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
            AbstractC5444k.m9027g(format2, "format(...)");
            String uuid = UUID.randomUUID().toString();
            AbstractC5444k.m9027g(uuid, "toString(...)");
            String str3 = "Frog Anime-diagnostics-" + format2 + "-" + AbstractC7049p.m12332D1(8, uuid) + ".zip";
            m7149z0 = AbstractC4000l.m7149z0(file4, str3);
            File m7149z03 = AbstractC4000l.m7149z0(file4, str3.concat(".tmp"));
            File m7149z04 = AbstractC4000l.m7149z0(file4, "event-snapshot-" + UUID.randomUUID());
            try {
                m9573Q = AbstractC5779a.m9573Q(m5401d, m7149z04);
                c5455v = new C5455v();
                arrayDeque = new ArrayDeque(160);
                AbstractC5779a.m9599r(m9573Q, new C0163k(c5455v, 9, arrayDeque));
                m2229h0 = AbstractC1125G.m2229h0(AbstractC1125G.m2229h0(C3057n0.m5412s(context3), C3057n0.m5400c(context3)), C3057n0.m5407l(context3));
                m5414w = C3057n0.m5414w(context3);
                Object obj2 = C3057n0.f11022o.get();
                AbstractC5444k.m9025e(obj2);
                format = ((SimpleDateFormat) obj2).format(new Date());
                AbstractC5444k.m9027g(format, "format(...)");
                packageName = context3.getPackageName();
                AbstractC5444k.m9027g(packageName, "getPackageName(...)");
                file = m7149z04;
            } catch (Throwable th5) {
                th = th5;
                file = m7149z04;
            }
            try {
                C0911j c0911j = new C0911j("eventCount", String.valueOf(c5455v.f22111m));
                C3072v c3072v2 = C3057n0.f11013f;
                if (c3072v2 != null) {
                    j8 = c3072v2.f11062d.get();
                }
                C0911j c0911j2 = new C0911j("droppedEventsThisProcess", String.valueOf(j8));
                C0911j c0911j3 = new C0911j("sessionId", C3057n0.f11019l);
                C0911j c0911j4 = new C0911j("process", C3057n0.f11014g);
                C0911j c0911j5 = new C0911j("format", "zip/jsonl");
                C0911j c0911j6 = new C0911j("privacy", "central-redaction-enabled");
                C0911j c0911j7 = new C0911j("nativeTracePrivacy", "raw-system-trace-may-contain-device-or-process-details");
                C0911j[] c0911jArr = new C0911j[7];
                c0911jArr[0] = c0911j;
                c0911jArr[c8] = c0911j2;
                c0911jArr[c9] = c0911j3;
                c0911jArr[3] = c0911j4;
                c0911jArr[4] = c0911j5;
                c0911jArr[c6] = c0911j6;
                c0911jArr[6] = c0911j7;
                C3078y c3078y = new C3078y(format, packageName, m2229h0, AbstractC1125G.m2226e0(c0911jArr));
                ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(m7149z03), 8192));
                try {
                    C11862s c11862s = AbstractC3054m.f11005a;
                    c11862s.getClass();
                    C3057n0.m5410o(zipOutputStream, "manifest.json", c11862s.m19039c(C3078y.Companion.serializer(), c3078y));
                    C3057n0.m5410o(zipOutputStream, "summary.txt", C3057n0.m5404h(c3078y, AbstractC1147p.m2332r1(arrayDeque), c5455v.f22111m, m5414w));
                    zipOutputStream.putNextEntry(new ZipEntry("events.jsonl"));
                    AbstractC5779a.m9599r(m9573Q, new C0158f(11, zipOutputStream));
                    zipOutputStream.closeEntry();
                    AbstractC7972S3.m13580K(zipOutputStream, str2, c3002a);
                    String m5397e = AbstractC3046i.m5397e();
                    if (m5397e != null) {
                        String str4 = !AbstractC7049p.m12354c1(m5397e) ? m5397e : str;
                        if (str4 != null) {
                            C3057n0.m5410o(zipOutputStream, "crash.txt", AbstractC3080z.m5458b(str4));
                        }
                    }
                    C3057n0.m5410o(zipOutputStream, "workmanager.txt", m5414w);
                    File[] listFiles = m5401d.listFiles();
                    if (listFiles == null) {
                        listFiles = new File[0];
                    }
                    ArrayList arrayList = new ArrayList();
                    for (File file5 : listFiles) {
                        if (file5.isFile()) {
                            String name = file5.getName();
                            AbstractC5444k.m9027g(name, "getName(...)");
                            if (AbstractC7056w.m12391I0(name, "exit-", false)) {
                                arrayList.add(file5);
                            }
                        }
                    }
                    for (File file6 : AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C3070u(5)), 5)) {
                        zipOutputStream.putNextEntry(new ZipEntry("exit-traces/" + file6.getName()));
                        FileInputStream fileInputStream = new FileInputStream(file6);
                        try {
                            AbstractC5852a.m9683v(fileInputStream, zipOutputStream);
                            fileInputStream.close();
                            zipOutputStream.closeEntry();
                        } finally {
                        }
                    }
                    zipOutputStream.close();
                    if (m7149z0.exists()) {
                        m7149z0.delete();
                    }
                    if (!m7149z03.renameTo(m7149z0)) {
                        AbstractC4000l.m7144u0(m7149z03, m7149z0);
                        m7149z03.delete();
                    }
                    C0911j c0911j8 = new C0911j("bytes", Long.valueOf(m7149z0.length()));
                    C0911j c0911j9 = new C0911j("events", Integer.valueOf(c5455v.f22111m));
                    C0911j[] c0911jArr2 = new C0911j[2];
                    c0911jArr2[0] = c0911j8;
                    c0911jArr2[c8] = c0911j9;
                    C3057n0.m5402f(c3057n0, "share", "report.created", AbstractC1125G.m2226e0(c0911jArr2), 8);
                    try {
                        m7149z03.delete();
                    } catch (Throwable th6) {
                        AbstractC4759u.m7903z(th6);
                    }
                    try {
                        AbstractC4000l.m7145v0(file);
                    } catch (Throwable th7) {
                        AbstractC4759u.m7903z(th7);
                    }
                } catch (Throwable th8) {
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        AbstractC3488b.m6408s(zipOutputStream, th8);
                        throw th9;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                Throwable th11 = th;
                try {
                    m7149z03.delete();
                } catch (Throwable th12) {
                    AbstractC4759u.m7903z(th12);
                }
                try {
                    AbstractC4000l.m7145v0(file);
                    throw th11;
                } catch (Throwable th13) {
                    AbstractC4759u.m7903z(th13);
                    throw th11;
                }
            }
        }
        return m7149z0;
        c5457x.f22113m = c3002a.f10834a;
        C3057n0 c3057n02 = C3057n0.f11008a;
        C3057n0.m5402f(c3057n02, "share", "report.requested", AbstractC10303E.m16471y("trigger", this.f11048s.f10908m), 8);
        Context context32 = this.f11046q;
        AbstractC5444k.m9025e(context32);
        String str22 = this.f11047r.f10901a;
        synchronized (c3057n02) {
        }
    }
}
