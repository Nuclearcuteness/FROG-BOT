package p125O4;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.anilili.playback.LocalStreamProxyService;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p011B2.C0320d;
import p041E6.C0911j;
import p041E6.C0914m;
import p041E6.C0916o;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p055G2.RunnableC1218c;
import p059G6.C1326d;
import p091K4.C2081G3;
import p091K4.C2294V9;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p307j1.AbstractC8901m;
import p311j5.AbstractC8939a;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: O4.S1 */
/* loaded from: classes3.dex */
public final class C3323S1 {

    /* renamed from: f */
    public static volatile ServerSocket f11952f;

    /* renamed from: g */
    public static volatile int f11953g;

    /* renamed from: h */
    public static volatile Context f11954h;

    /* renamed from: i */
    public static final ExecutorService f11955i;

    /* renamed from: j */
    public static final ScheduledExecutorService f11956j;

    /* renamed from: a */
    public static final C3323S1 f11947a = new C3323S1();

    /* renamed from: b */
    public static final ConcurrentHashMap f11948b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f11949c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final SecureRandom f11950d = new SecureRandom();

    /* renamed from: e */
    public static final AtomicLong f11951e = new AtomicLong(0);

    /* renamed from: k */
    public static final C0916o f11957k = AbstractC12295c.m19507B(new C2294V9(19));

    /* renamed from: l */
    public static final List f11958l = AbstractC1148q.m2345h0("Accept-Ranges", "Content-Range", "Content-Length");

    static {
        final int i8 = 0;
        f11955i = Executors.newCachedThreadPool(new ThreadFactory() { // from class: O4.O1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                switch (i8) {
                    case 0:
                        Thread thread = new Thread(runnable, "anilili-stream-proxy");
                        thread.setDaemon(true);
                        return thread;
                    default:
                        Thread thread2 = new Thread(runnable, "anilili-stream-proxy-watchdog");
                        thread2.setDaemon(true);
                        return thread2;
                }
            }
        });
        final int i9 = 1;
        f11956j = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: O4.O1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                switch (i9) {
                    case 0:
                        Thread thread = new Thread(runnable, "anilili-stream-proxy");
                        thread.setDaemon(true);
                        return thread;
                    default:
                        Thread thread2 = new Thread(runnable, "anilili-stream-proxy-watchdog");
                        thread2.setDaemon(true);
                        return thread2;
                }
            }
        });
    }

    /* renamed from: a */
    public static String m5889a(C3312P1 c3312p1, Object obj) {
        return (String) c3312p1.mo350c(obj);
    }

    /* renamed from: d */
    public static String m5890d(String str, LinkedHashMap linkedHashMap, int i8) {
        C3319R1 c3319r1 = new C3319R1(str, linkedHashMap);
        Object computeIfAbsent = ConcurrentMap$EL.computeIfAbsent(f11949c, c3319r1, new C2081G3(3, new C3312P1(c3319r1, 1)));
        AbstractC5444k.m9027g(computeIfAbsent, "computeIfAbsent(...)");
        return "http://127.0.0.1:" + i8 + "/" + ((String) computeIfAbsent);
    }

    /* renamed from: e */
    public static void m5891e(C3449t2 c3449t2, int i8, String str) {
        byte[] bytes = ("HTTP/1.1 " + i8 + " " + str + "\r\nContent-Length: 0\r\nConnection: close\r\n\r\n").getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        c3449t2.write(bytes);
        c3449t2.flush();
    }

    /* renamed from: f */
    public static void m5892f(C3449t2 c3449t2, int i8, String str, Long l8, List list) {
        StringBuilder sb = new StringBuilder("HTTP/1.1 ");
        sb.append(i8);
        sb.append(' ');
        sb.append(i8 != 200 ? i8 != 206 ? i8 != 304 ? AbstractC10303E.m16467u(i8, "Status ") : "Not Modified" : "Partial Content" : "OK");
        sb.append("\r\n");
        if (str != null) {
            sb.append("Content-Type: ");
            sb.append(str);
            sb.append("\r\n");
        }
        if (l8 != null) {
            long longValue = l8.longValue();
            sb.append("Content-Length: ");
            sb.append(longValue);
            sb.append("\r\n");
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C0911j c0911j = (C0911j) obj;
            if (l8 == null || !AbstractC5444k.m9023c(c0911j.f3268m, "Content-Length")) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C0911j c0911j2 = (C0911j) obj2;
            AbstractC0203L.m525z(sb, (String) c0911j2.f3268m, ": ", (String) c0911j2.f3269n, "\r\n");
        }
        sb.append("Connection: close\r\n\r\n");
        byte[] bytes = sb.toString().getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        c3449t2.write(bytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a1  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5893g(Socket socket, C3449t2 c3449t2) {
        C3465x2 c3465x2;
        C0320d c0320d;
        f11951e.set(System.currentTimeMillis());
        InputStream inputStream = socket.getInputStream();
        AbstractC5444k.m9027g(inputStream, "getInputStream(...)");
        BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
        String m5898b = AbstractC3327T1.m5898b(bufferedInputStream);
        C12505z c12505z = null;
        if (m5898b != null) {
            List m12369r1 = AbstractC7049p.m12369r1(m5898b, new char[]{' '}, 0, 6);
            if (m12369r1.size() >= 2) {
                String upperCase = ((String) m12369r1.get(0)).toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                if (upperCase.equals("GET") || upperCase.equals("HEAD")) {
                    String str = (String) m12369r1.get(1);
                    String m12373v1 = AbstractC7049p.m12373v1('/', str, str);
                    String m12376y1 = AbstractC7049p.m12376y1('?', m12373v1, m12373v1);
                    String m12376y12 = AbstractC7049p.m12376y1('#', m12376y1, m12376y1);
                    if (m12376y12.length() != 0) {
                        C1326d m7859A = AbstractC4759u.m7859A();
                        while (true) {
                            String m5898b2 = AbstractC3327T1.m5898b(bufferedInputStream);
                            if (m5898b2 != null && m5898b2.length() != 0) {
                                String m12376y13 = AbstractC7049p.m12376y1(':', m5898b2, "");
                                String lowerCase = m12376y13.toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                if (AbstractC3327T1.f11965a.contains(lowerCase)) {
                                    m7859A.add(new C0911j(m12376y13, AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', m5898b2, m5898b2)).toString()));
                                }
                            }
                        }
                        c3465x2 = new C3465x2(upperCase, m12376y12, AbstractC4759u.m7898t(m7859A));
                        if (c3465x2 != null) {
                            m5891e(c3449t2, 400, "Bad Request");
                            return;
                        }
                        C3319R1 c3319r1 = (C3319R1) f11948b.get(c3465x2.f12531b);
                        if (c3319r1 == null) {
                            m5891e(c3449t2, 404, "Not Found");
                            return;
                        }
                        C12472F c12472f = new C12472F();
                        c12472f.m19719i(c3319r1.f11934a);
                        for (Map.Entry entry : c3319r1.f11935b.entrySet()) {
                            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
                        }
                        for (C0911j c0911j : c3465x2.f12532c) {
                            c12472f.m19715e((String) c0911j.f3268m, (String) c0911j.f3269n);
                        }
                        String str2 = c3465x2.f12530a;
                        if (str2.equals("HEAD")) {
                            c12472f.m19717g("HEAD", null);
                        }
                        C12476J m2010f = ((C12470D) f11957k.getValue()).m19710b(c12472f.m19712b()).m2010f();
                        try {
                            String m19737c = C12476J.m19737c("Content-Type", m2010f);
                            C12503x c12503x = m2010f.f52605r;
                            List<String> list = f11958l;
                            ArrayList arrayList = new ArrayList();
                            for (String str3 : list) {
                                String m19768a = c12503x.m19768a(str3);
                                C0911j c0911j2 = m19768a != null ? new C0911j(str3, m19768a) : null;
                                if (c0911j2 != null) {
                                    arrayList.add(c0911j2);
                                }
                            }
                            boolean equals = str2.equals("HEAD");
                            int i8 = m2010f.f52603p;
                            if (equals) {
                                m5892f(c3449t2, i8, m19737c, null, arrayList);
                                m2010f.close();
                            } else {
                                AbstractC12477K abstractC12477K = m2010f.f52606s;
                                if (abstractC12477K == null) {
                                    m5892f(c3449t2, i8, m19737c, 0L, arrayList);
                                    m2010f.close();
                                } else {
                                    InputStream m19742b = abstractC12477K.m19742b();
                                    Set set = AbstractC3327T1.f11965a;
                                    byte[] bArr = new byte[Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN];
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= 512) {
                                            c0320d = new C0320d(bArr, false, 3);
                                            break;
                                        }
                                        int read = m19742b.read(bArr, i9, 512 - i9);
                                        if (read == -1) {
                                            byte[] copyOf = Arrays.copyOf(bArr, i9);
                                            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                                            c0320d = new C0320d(copyOf, true, 3);
                                            break;
                                        } else if (read != 0) {
                                            i9 += read;
                                        }
                                    }
                                    byte[] bArr2 = (byte[]) c0320d.f1023o;
                                    boolean m5840a = AbstractC3272F1.m5840a(m19737c, bArr2);
                                    if (m5840a && !c0320d.f1022n) {
                                        c0320d = AbstractC3327T1.m5897a(m19742b, bArr2);
                                    }
                                    byte[] bArr3 = (byte[]) c0320d.f1023o;
                                    boolean z8 = c0320d.f1022n;
                                    if (m5840a && z8) {
                                        String m12397z0 = AbstractC7056w.m12397z0(bArr3);
                                        String str4 = ((C12505z) m2010f.f52600m.f5254b).f52740i;
                                        C3312P1 c3312p1 = new C3312P1(c3319r1, 0);
                                        try {
                                            C12504y c12504y = new C12504y();
                                            c12504y.m19782i(null, str4);
                                            c12505z = c12504y.m19777d();
                                        } catch (IllegalArgumentException unused) {
                                        }
                                        String m2306R0 = AbstractC1147p.m2306R0(AbstractC8939a.m14907a("\r\n|\n").m12328h(m12397z0, 0), AbstractC7049p.m12340O0(m12397z0, "\r\n", false) ? "\r\n" : "\n", null, null, 0, null, new C0163k(c12505z, 11, c3312p1), 30);
                                        AbstractC5444k.m9028h(m2306R0, "<this>");
                                        byte[] bytes = m2306R0.getBytes(AbstractC7034a.f28352a);
                                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                                        m5892f(c3449t2, i8, m19737c, Long.valueOf(bytes.length), C1157z.f3959m);
                                        c3449t2.write(bytes);
                                        m2010f.close();
                                    } else {
                                        m5892f(c3449t2, i8, m19737c, z8 ? Long.valueOf(bArr3.length) : null, arrayList);
                                        c3449t2.write(bArr3);
                                        if (!z8) {
                                            AbstractC5852a.m9683v(m19742b, c3449t2);
                                        }
                                        m2010f.close();
                                    }
                                }
                            }
                            c3449t2.flush();
                            return;
                        } finally {
                        }
                    }
                }
            }
        }
        c3465x2 = null;
        if (c3465x2 != null) {
        }
    }

    /* renamed from: b */
    public final synchronized int m5894b() {
        final int i8 = 0;
        final int i9 = 1;
        synchronized (this) {
            ServerSocket serverSocket = f11952f;
            if (serverSocket != null) {
                if (serverSocket.isClosed()) {
                    serverSocket = null;
                }
                if (serverSocket != null) {
                    return f11953g;
                }
            }
            final ServerSocket serverSocket2 = new ServerSocket();
            serverSocket2.setReuseAddress(true);
            serverSocket2.bind(new InetSocketAddress(InetAddress.getByAddress(new byte[]{Byte.MAX_VALUE, 0, 0, 1}), 0));
            f11952f = serverSocket2;
            f11953g = serverSocket2.getLocalPort();
            f11951e.set(System.currentTimeMillis());
            ExecutorService executorService = f11955i;
            executorService.execute(new Runnable() { // from class: O4.Q1
                @Override // java.lang.Runnable
                public final void run() {
                    Object m7903z;
                    switch (i8) {
                        case 0:
                            break;
                        default:
                            ServerSocket serverSocket3 = serverSocket2;
                            C3323S1 c3323s1 = C3323S1.f11947a;
                            while (!serverSocket3.isClosed()) {
                                try {
                                    Thread.sleep(30000L);
                                    if (System.currentTimeMillis() - C3323S1.f11951e.get() >= 21600000) {
                                        synchronized (c3323s1) {
                                            if (C3323S1.f11952f != serverSocket3) {
                                                return;
                                            }
                                            C3323S1.f11948b.clear();
                                            C3323S1.f11949c.clear();
                                            C3323S1.f11952f = null;
                                            try {
                                                serverSocket3.close();
                                            } catch (Throwable th) {
                                                AbstractC4759u.m7903z(th);
                                            }
                                            Context context = C3323S1.f11954h;
                                            if (context != null) {
                                                int i10 = LocalStreamProxyService.f26555m;
                                                context.stopService(new Intent(context, (Class<?>) LocalStreamProxyService.class));
                                            }
                                            C3057n0.f11008a.m5415e("LocalStreamProxy closed after 21600000 ms idle");
                                            return;
                                        }
                                    }
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return;
                                }
                            }
                            return;
                    }
                    while (true) {
                        ServerSocket serverSocket4 = serverSocket2;
                        if (serverSocket4.isClosed()) {
                            return;
                        }
                        try {
                            m7903z = serverSocket4.accept();
                        } catch (Throwable th2) {
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        if (C0914m.m1988a(m7903z) != null) {
                            return;
                        }
                        C3323S1.f11955i.execute(new RunnableC1218c(7, (Socket) m7903z));
                    }
                }
            });
            executorService.execute(new Runnable() { // from class: O4.Q1
                @Override // java.lang.Runnable
                public final void run() {
                    Object m7903z;
                    switch (i9) {
                        case 0:
                            break;
                        default:
                            ServerSocket serverSocket3 = serverSocket2;
                            C3323S1 c3323s1 = C3323S1.f11947a;
                            while (!serverSocket3.isClosed()) {
                                try {
                                    Thread.sleep(30000L);
                                    if (System.currentTimeMillis() - C3323S1.f11951e.get() >= 21600000) {
                                        synchronized (c3323s1) {
                                            if (C3323S1.f11952f != serverSocket3) {
                                                return;
                                            }
                                            C3323S1.f11948b.clear();
                                            C3323S1.f11949c.clear();
                                            C3323S1.f11952f = null;
                                            try {
                                                serverSocket3.close();
                                            } catch (Throwable th) {
                                                AbstractC4759u.m7903z(th);
                                            }
                                            Context context = C3323S1.f11954h;
                                            if (context != null) {
                                                int i10 = LocalStreamProxyService.f26555m;
                                                context.stopService(new Intent(context, (Class<?>) LocalStreamProxyService.class));
                                            }
                                            C3057n0.f11008a.m5415e("LocalStreamProxy closed after 21600000 ms idle");
                                            return;
                                        }
                                    }
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return;
                                }
                            }
                            return;
                    }
                    while (true) {
                        ServerSocket serverSocket4 = serverSocket2;
                        if (serverSocket4.isClosed()) {
                            return;
                        }
                        try {
                            m7903z = serverSocket4.accept();
                        } catch (Throwable th2) {
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        if (C0914m.m1988a(m7903z) != null) {
                            return;
                        }
                        C3323S1.f11955i.execute(new RunnableC1218c(7, (Socket) m7903z));
                    }
                }
            });
            C3057n0.f11008a.m5415e("LocalStreamProxy listening on 127.0.0.1:" + f11953g);
            return f11953g;
        }
    }

    /* renamed from: c */
    public final String m5895c(Context context, String str, LinkedHashMap linkedHashMap) {
        Object m7903z;
        Object m7903z2;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "url");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!AbstractC7049p.m12354c1(str2) && !AbstractC7049p.m12354c1(str3)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set set = AbstractC3327T1.f11965a;
        if (!linkedHashMap2.isEmpty()) {
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                String str4 = (String) entry2.getKey();
                String str5 = (String) entry2.getValue();
                if (!AbstractC7049p.m12354c1(str4) && !AbstractC7049p.m12354c1(str5) && !str4.equalsIgnoreCase("User-Agent")) {
                    if (AbstractC7056w.m12391I0(str, "http", true)) {
                        try {
                            m7903z = Integer.valueOf(m5894b());
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a == null) {
                            int intValue = ((Number) m7903z).intValue();
                            f11951e.set(System.currentTimeMillis());
                            String m5890d = m5890d(str, linkedHashMap2, intValue);
                            f11954h = context.getApplicationContext();
                            int i8 = LocalStreamProxyService.f26555m;
                            try {
                                Intent intent = new Intent(context, (Class<?>) LocalStreamProxyService.class);
                                if (Build.VERSION.SDK_INT >= 26) {
                                    AbstractC8901m.m14833q(context, intent);
                                } else {
                                    context.startService(intent);
                                }
                                m7903z2 = Boolean.TRUE;
                            } catch (Throwable th2) {
                                m7903z2 = AbstractC4759u.m7903z(th2);
                            }
                            Throwable m1988a2 = C0914m.m1988a(m7903z2);
                            if (m1988a2 != null) {
                                C3057n0.f11008a.m5419t("LocalStreamProxy foreground service failed to start", m1988a2);
                                m7903z2 = Boolean.FALSE;
                            }
                            if (((Boolean) m7903z2).booleanValue()) {
                                return m5890d;
                            }
                            C3057n0.f11008a.m5415e("LocalStreamProxy foreground lifetime could not start; using direct URL");
                            return str;
                        }
                        C3057n0.f11008a.m5419t("LocalStreamProxy could not bind, handing over the direct URL", m1988a);
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: h */
    public final synchronized void m5896h() {
        try {
            f11948b.clear();
            f11949c.clear();
            ServerSocket serverSocket = f11952f;
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
            }
            f11952f = null;
            f11953g = 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
