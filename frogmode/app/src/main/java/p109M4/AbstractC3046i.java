package p109M4;

import android.os.Build;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p008B.AbstractC0203L;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: M4.i */
/* loaded from: classes.dex */
public abstract class AbstractC3046i {

    /* renamed from: a */
    public static volatile File f10974a;

    /* renamed from: b */
    public static final AtomicBoolean f10975b = new AtomicBoolean(false);

    /* renamed from: c */
    public static final AtomicLong f10976c = new AtomicLong(0);

    /* renamed from: d */
    public static final Object f10977d = new Object();

    /* renamed from: e */
    public static final ExecutorService f10978e = Executors.newSingleThreadExecutor(new ThreadFactoryC3040f(0));

    /* renamed from: a */
    public static void m5393a(File file, String str, boolean z8, Long l8) {
        FileOutputStream fileOutputStream;
        Object m7903z;
        List list;
        synchronized (f10977d) {
            if (l8 != null) {
                try {
                    if (l8.longValue() == f10976c.get()) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            if (z8 || file.length() + bytes.length <= 200000) {
                if (z8) {
                    if (file.length() + bytes.length > 200000) {
                        try {
                            m7903z = AbstractC4000l.m7147x0(file);
                        } catch (Throwable th2) {
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        Object obj = new byte[0];
                        if (m7903z instanceof C0913l) {
                            m7903z = obj;
                        }
                        byte[] bArr = (byte[]) m7903z;
                        int length = bArr.length;
                        if (100000 >= length) {
                            list = AbstractC1145n.m2287u0(bArr);
                        } else {
                            ArrayList arrayList = new ArrayList(100000);
                            for (int i8 = length - 100000; i8 < length; i8++) {
                                arrayList.add(Byte.valueOf(bArr[i8]));
                            }
                            list = arrayList;
                        }
                        byte[] m2328n1 = AbstractC1147p.m2328n1(list);
                        fileOutputStream = new FileOutputStream(file, false);
                        try {
                            fileOutputStream.write(m2328n1);
                            fileOutputStream.write(bytes);
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                        } finally {
                        }
                    }
                }
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    fileOutputStream.write(bytes);
                    if (z8) {
                        fileOutputStream.getFD().sync();
                    }
                    fileOutputStream.close();
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static void m5394b() {
        synchronized (f10977d) {
            f10976c.incrementAndGet();
            try {
                File file = f10974a;
                if (file != null) {
                    file.delete();
                }
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
    }

    /* renamed from: c */
    public static String m5395c(String str, Throwable th) {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        AbstractC5444k.m9027g(stringWriter2, "toString(...)");
        StringBuilder sb = new StringBuilder();
        sb.append("== " + str + " ==");
        sb.append('\n');
        sb.append("time: " + format);
        sb.append("\napp: 1.0.30 (85) release\nbuild: unknown\n");
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String str4 = Build.VERSION.RELEASE;
        int i8 = Build.VERSION.SDK_INT;
        StringBuilder m519t = AbstractC0203L.m519t("device: ", str2, " ", str3, " — Android ");
        m519t.append(str4);
        m519t.append(" (SDK ");
        m519t.append(i8);
        m519t.append(")");
        sb.append(m519t.toString());
        sb.append('\n');
        sb.append(stringWriter2);
        sb.append("\n\n");
        return sb.toString();
    }

    /* renamed from: d */
    public static void m5396d(final String str, final Throwable th) {
        AbstractC5444k.m9028h(th, "throwable");
        final File file = f10974a;
        if (file == null) {
            return;
        }
        C3057n0.f11008a.m5419t("NON-FATAL: ".concat(str), th);
        final long j8 = f10976c.get();
        f10978e.execute(new Runnable() { // from class: M4.g
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                Throwable th2 = th;
                File file2 = file;
                long j9 = j8;
                File file3 = AbstractC3046i.f10974a;
                try {
                    AbstractC3046i.m5393a(file2, AbstractC3046i.m5395c("NON-FATAL: ".concat(str2), th2), false, Long.valueOf(j9));
                } catch (Throwable th3) {
                    AbstractC4759u.m7903z(th3);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [E6.l] */
    /* renamed from: e */
    public static String m5397e() {
        String str;
        String str2;
        synchronized (f10977d) {
            File file = f10974a;
            str = null;
            if (file != null) {
                if (!file.exists() || file.length() <= 0) {
                    file = null;
                }
                if (file != null) {
                    try {
                        str2 = AbstractC4000l.m7148y0(file);
                    } catch (Throwable th) {
                        str2 = AbstractC4759u.m7903z(th);
                    }
                    if (!(str2 instanceof C0913l)) {
                        str = str2;
                    }
                    str = str;
                }
            }
        }
        return str;
    }
}
