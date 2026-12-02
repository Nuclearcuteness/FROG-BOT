package p109M4;

import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
import p028D1.RunnableC0550v;
import p041E6.C0907f;
import p129P.AbstractC3487a;
import p152R6.AbstractC4000l;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p423w7.C11862s;

/* renamed from: M4.v */
/* loaded from: classes.dex */
public final class C3072v {

    /* renamed from: e */
    public static final Object f11058e = new Object();

    /* renamed from: a */
    public final File f11059a;

    /* renamed from: b */
    public final String f11060b;

    /* renamed from: c */
    public final ArrayBlockingQueue f11061c;

    /* renamed from: d */
    public final AtomicLong f11062d;

    public C3072v(File file, String str) {
        AbstractC5444k.m9028h(str, "fileStem");
        this.f11059a = file;
        this.f11060b = str;
        this.f11061c = new ArrayBlockingQueue(1024);
        this.f11062d = new AtomicLong(0L);
        Thread thread = new Thread(new RunnableC0550v(4, this), "anilili-diagnostics-log");
        thread.setDaemon(true);
        thread.start();
    }

    /* renamed from: b */
    public static String m5428b(C3052l c3052l) {
        C3060p c3060p;
        C11862s c11862s = AbstractC3054m.f11005a;
        C7047n c7047n = AbstractC3080z.f11087a;
        String str = c3052l.f10999n;
        String m5458b = str != null ? AbstractC3080z.m5458b(str) : null;
        LinkedHashMap m5457a = AbstractC3080z.m5457a(c3052l.f11000o);
        C3060p c3060p2 = c3052l.f11001p;
        if (c3060p2 != null) {
            String str2 = c3060p2.f11031b;
            String m5458b2 = str2 != null ? AbstractC3080z.m5458b(str2) : null;
            String m5458b3 = AbstractC3080z.m5458b(c3060p2.f11032c);
            String str3 = c3060p2.f11030a;
            AbstractC5444k.m9028h(str3, "type");
            AbstractC5444k.m9028h(m5458b3, "stackTrace");
            c3060p = new C3060p(str3, m5458b2, m5458b3);
        } else {
            c3060p = null;
        }
        String str4 = c3052l.f10987b;
        AbstractC5444k.m9028h(str4, "timestampUtc");
        String str5 = c3052l.f10990e;
        AbstractC5444k.m9028h(str5, "sessionId");
        String str6 = c3052l.f10992g;
        AbstractC5444k.m9028h(str6, "process");
        String str7 = c3052l.f10994i;
        AbstractC5444k.m9028h(str7, "thread");
        String str8 = c3052l.f10996k;
        AbstractC5444k.m9028h(str8, "level");
        String str9 = c3052l.f10997l;
        AbstractC5444k.m9028h(str9, "category");
        String str10 = c3052l.f10998m;
        AbstractC5444k.m9028h(str10, "name");
        C3052l c3052l2 = new C3052l(c3052l.f10986a, str4, c3052l.f10988c, c3052l.f10989d, str5, c3052l.f10991f, str6, c3052l.f10993h, str7, c3052l.f10995j, str8, str9, str10, m5458b, m5457a, c3060p);
        C11862s c11862s2 = AbstractC3054m.f11005a;
        c11862s2.getClass();
        return c11862s2.m19039c(C3052l.Companion.serializer(), c3052l2);
    }

    /* renamed from: a */
    public final void m5429a(C3052l c3052l) {
        if (this.f11061c.offer(new C3064r(c3052l))) {
            return;
        }
        this.f11062d.incrementAndGet();
    }

    /* renamed from: c */
    public final File m5430c() {
        return AbstractC4000l.m7149z0(this.f11059a, this.f11060b + ".jsonl");
    }

    /* renamed from: d */
    public final File m5431d() {
        return AbstractC4000l.m7149z0(this.f11059a, this.f11060b + ".previous.jsonl");
    }

    /* renamed from: e */
    public final void m5432e(int i8) {
        File m5430c = m5430c();
        if (!m5430c.exists() || m5430c.length() + i8 <= 1000000) {
            return;
        }
        m5431d().delete();
        if (m5430c.renameTo(m5431d())) {
            return;
        }
        AbstractC4000l.m7144u0(m5430c, m5431d());
        m5430c.delete();
    }

    /* renamed from: f */
    public final void m5433f(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            InterfaceC3066s interfaceC3066s = (InterfaceC3066s) obj;
            if (interfaceC3066s instanceof C3064r) {
                sb.append(m5428b(((C3064r) interfaceC3066s).f11045a));
                sb.append('\n');
            } else if (!(interfaceC3066s instanceof C3062q)) {
                throw new C0907f();
            }
        }
        String sb2 = sb.toString();
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = sb2.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int length = bytes.length;
        synchronized (f11058e) {
            this.f11059a.mkdirs();
            FileChannel channel = new RandomAccessFile(AbstractC4000l.m7149z0(this.f11059a, "events.lock"), "rw").getChannel();
            try {
                FileLock lock = channel.lock();
                try {
                    this.f11059a.mkdirs();
                    m5432e(length);
                    AbstractC4000l.m7143t0(m5430c(), sb2);
                    AbstractC3487a.m6359z(lock, null);
                    channel.close();
                } finally {
                }
            } finally {
            }
        }
    }
}
