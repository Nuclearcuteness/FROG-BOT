package p369q1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p040E5.RunnableC0870F;
import p042E7.C0943p;
import p083J5.RunnableC1948t;
import p189W0.C5179E;
import p213Y6.AbstractC5779a;
import p304j$.util.Objects;
import p317k2.C8991t;
import p333m0.AbstractC10102f;
import p334m1.AbstractC10113e;
import p339m6.RunnableC10201z;
import p360p1.ExecutorC10553c;
import p384s.C10817H;
import p384s.C10835o;

/* renamed from: q1.h */
/* loaded from: classes3.dex */
public abstract class AbstractC10683h {

    /* renamed from: a */
    public static final C10835o f45507a = new C10835o(16);

    /* renamed from: b */
    public static final ThreadPoolExecutor f45508b;

    /* renamed from: c */
    public static final Object f45509c;

    /* renamed from: d */
    public static final C10817H f45510d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC10686k());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f45508b = threadPoolExecutor;
        f45509c = new Object();
        f45510d = new C10817H(0);
    }

    /* renamed from: a */
    public static String m17172a(int i8, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < list.size(); i9++) {
            sb.append(((C10679d) list.get(i9)).f45497e);
            sb.append("-");
            sb.append(i8);
            if (i9 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: all -> 0x00c2, TRY_ENTER, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa A[Catch: all -> 0x00c2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, NameNotFoundException -> 0x00b8, all -> 0x00b3, all -> 0x007d, blocks: (B:3:0x000c, B:5:0x0014, B:10:0x001d, B:11:0x0021, B:17:0x0053, B:20:0x005c, B:22:0x0062, B:24:0x0068, B:27:0x0079, B:29:0x009e, B:32:0x00aa, B:37:0x007e, B:38:0x0081, B:39:0x0082, B:42:0x0099, B:45:0x00b4, B:46:0x00b7, B:48:0x0031, B:50:0x0039, B:53:0x003d, B:55:0x0041, B:57:0x004c, B:66:0x00b8, B:41:0x0093, B:26:0x0073), top: B:2:0x000c }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10682g m17173b(String str, Context context, List list, int i8) {
        Typeface typeface;
        int i9;
        Typeface mo16081R;
        Trace.beginSection(AbstractC5779a.m9581Y("getFontSync"));
        C10835o c10835o = f45507a;
        try {
            typeface = (Typeface) c10835o.m17402b(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C10682g(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
        }
        if (typeface != null) {
            return new C10682g(typeface);
        }
        C0943p m17169a = AbstractC10678c.m17169a(context, list);
        int i10 = m17169a.f3375n;
        List list2 = (List) m17169a.f3376o;
        if (i10 != 0) {
            if (i10 == 1) {
                i9 = -2;
                if (i9 == 0) {
                    return new C10682g(i9);
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    C10684i[] c10684iArr = (C10684i[]) list2.get(0);
                    AbstractC10102f abstractC10102f = AbstractC10113e.f43297a;
                    Trace.beginSection(AbstractC5779a.m9581Y("TypefaceCompat.createFromFontInfo"));
                    mo16081R = AbstractC10113e.f43297a.mo16081R(context, c10684iArr, i8);
                    Trace.endSection();
                    if (mo16081R != null) {
                        return new C10682g(-3);
                    }
                    c10835o.m17403c(str, mo16081R);
                    return new C10682g(mo16081R);
                }
                AbstractC10102f abstractC10102f2 = AbstractC10113e.f43297a;
                Trace.beginSection(AbstractC5779a.m9581Y("TypefaceCompat.createFromFontInfoWithFallback"));
                mo16081R = AbstractC10113e.f43297a.mo16082S(context, list2, i8);
                Trace.endSection();
                if (mo16081R != null) {
                }
            }
            i9 = -3;
            if (i9 == 0) {
            }
        } else {
            C10684i[] c10684iArr2 = (C10684i[]) list2.get(0);
            if (c10684iArr2 != null && c10684iArr2.length != 0) {
                int length = c10684iArr2.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i9 = 0;
                        break;
                    }
                    int i12 = c10684iArr2[i11].f45515e;
                    if (i12 == 0) {
                        i11++;
                    } else if (i12 >= 0) {
                        i9 = i12;
                    }
                }
                if (i9 == 0) {
                }
            }
            i9 = 1;
            if (i9 == 0) {
            }
        }
        Trace.endSection();
    }

    /* renamed from: c */
    public static Typeface m17174c(Context context, List list, int i8, C8991t c8991t) {
        String m17172a = m17172a(i8, list);
        Typeface typeface = (Typeface) f45507a.m17402b(m17172a);
        if (typeface != null) {
            ((ExecutorC10553c) c8991t.f37639o).execute(new RunnableC10201z((C5179E) c8991t.f37638n, 18, typeface));
            return typeface;
        }
        C10681f c10681f = new C10681f(0, c8991t);
        synchronized (f45509c) {
            try {
                C10817H c10817h = f45510d;
                ArrayList arrayList = (ArrayList) c10817h.get(m17172a);
                if (arrayList != null) {
                    arrayList.add(c10681f);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(c10681f);
                c10817h.put(m17172a, arrayList2);
                CallableC10680e callableC10680e = new CallableC10680e(m17172a, context, list, i8, 1);
                ThreadPoolExecutor threadPoolExecutor = f45508b;
                C10681f c10681f2 = new C10681f(1, m17172a);
                Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                RunnableC0870F runnableC0870F = new RunnableC0870F();
                runnableC0870F.f3075p = callableC10680e;
                runnableC0870F.f3073n = c10681f2;
                runnableC0870F.f3074o = handler;
                threadPoolExecutor.execute(runnableC0870F);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public static Typeface m17175d(Context context, C10679d c10679d, C8991t c8991t, int i8, int i9) {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{c10679d}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String m17172a = m17172a(i8, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) f45507a.m17402b(m17172a);
        ExecutorC10553c executorC10553c = (ExecutorC10553c) c8991t.f37639o;
        C5179E c5179e = (C5179E) c8991t.f37638n;
        if (typeface != null) {
            executorC10553c.execute(new RunnableC10201z(c5179e, 18, typeface));
            return typeface;
        }
        if (i9 == -1) {
            Object[] objArr = {c10679d};
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = objArr[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            C10682g m17173b = m17173b(m17172a, context, Collections.unmodifiableList(arrayList2), i8);
            c8991t.m15091F(m17173b);
            return m17173b.f45505a;
        }
        try {
            try {
                try {
                    try {
                        C10682g c10682g = (C10682g) f45508b.submit(new CallableC10680e(m17172a, context, c10679d, i8, 0)).get(i9, TimeUnit.MILLISECONDS);
                        c8991t.m15091F(c10682g);
                        return c10682g.f45505a;
                    } catch (ExecutionException e3) {
                        throw new RuntimeException(e3);
                    }
                } catch (TimeoutException unused) {
                    throw new InterruptedException("timeout");
                }
            } catch (InterruptedException e8) {
                throw e8;
            }
        } catch (InterruptedException unused2) {
            executorC10553c.execute(new RunnableC1948t(c5179e, -3, 2));
            return null;
        }
    }
}
