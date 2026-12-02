package p125O4;

import android.content.Context;
import android.net.Uri;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.VerifiedProgressiveFile;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p091K4.C2492k2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p340m7.C10207e;
import p357o7.ExecutorC10362d;

/* renamed from: O4.w2 */
/* loaded from: classes3.dex */
public final class C3461w2 {

    /* renamed from: a */
    public static final C3461w2 f12496a = new C3461w2();

    /* renamed from: b */
    public static final C10207e f12497b = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: c */
    public static final LinkedHashSet f12498c = new LinkedHashSet();

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m6250a(Context context, StreamItem streamItem, AbstractC3097c abstractC3097c) {
        C3457v2 c3457v2;
        int i8;
        Object m7903z;
        String url;
        Uri uri;
        String str;
        Exception e3;
        long j8;
        String concat;
        LinkedHashSet linkedHashSet;
        try {
            if (abstractC3097c instanceof C3457v2) {
                c3457v2 = (C3457v2) abstractC3097c;
                int i9 = c3457v2.f12482u;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c3457v2.f12482u = i9 - Integer.MIN_VALUE;
                    Object obj = c3457v2.f12480s;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c3457v2.f12482u;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (!streamItem.isProgressive()) {
                            return C0900B.f3255a;
                        }
                        C3335V1 c3335v1 = C3335V1.f11987a;
                        if (!C3335V1.m5906d()) {
                            return C0900B.f3255a;
                        }
                        try {
                            m7903z = Uri.parse(streamItem.getUrl());
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        Uri uri2 = (Uri) m7903z;
                        if (uri2 == null) {
                            return C0900B.f3255a;
                        }
                        String scheme = uri2.getScheme();
                        if (scheme == null || !AbstractC7056w.m12391I0(scheme, "http", false)) {
                            return C0900B.f3255a;
                        }
                        VerifiedProgressiveFile verifiedFile = streamItem.getVerifiedFile();
                        if (verifiedFile == null || (url = verifiedFile.getCacheKey()) == null) {
                            url = streamItem.getUrl();
                        }
                        LinkedHashSet linkedHashSet2 = f12498c;
                        synchronized (linkedHashSet2) {
                            if (!linkedHashSet2.add(url)) {
                                return C0900B.f3255a;
                            }
                            long currentTimeMillis = System.currentTimeMillis();
                            try {
                                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                C2492k2 c2492k2 = new C2492k2(context, streamItem, uri2, 2);
                                c3457v2.f12477p = uri2;
                                c3457v2.f12478q = url;
                                c3457v2.f12479r = currentTimeMillis;
                                c3457v2.f12482u = 1;
                                Object m13210B = AbstractC7635F.m13210B(executorC10362d, c2492k2, c3457v2);
                                if (m13210B == obj2) {
                                    return obj2;
                                }
                                uri = uri2;
                                str = url;
                                obj = m13210B;
                                j8 = currentTimeMillis;
                            } catch (CancellationException e8) {
                                throw e8;
                            } catch (Exception e9) {
                                uri = uri2;
                                str = url;
                                e3 = e9;
                                j8 = currentTimeMillis;
                                concat = "failed:".concat(e3.getClass().getSimpleName());
                                linkedHashSet = f12498c;
                                synchronized (linkedHashSet) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = url;
                                LinkedHashSet linkedHashSet3 = f12498c;
                                synchronized (linkedHashSet3) {
                                    linkedHashSet3.remove(obj2);
                                }
                                throw th;
                            }
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j8 = c3457v2.f12479r;
                        str = c3457v2.f12478q;
                        uri = c3457v2.f12477p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Exception e11) {
                            e3 = e11;
                            concat = "failed:".concat(e3.getClass().getSimpleName());
                            linkedHashSet = f12498c;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(str);
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                String host = uri.getHost();
                                long currentTimeMillis2 = System.currentTimeMillis() - j8;
                                StringBuilder m519t = AbstractC0203L.m519t("ProgressiveIndexWarm ", concat, " host=", host, " tookMs=");
                                m519t.append(currentTimeMillis2);
                                c3057n0.m5415e(m519t.toString());
                                return C0900B.f3255a;
                            }
                        }
                    }
                    concat = (String) obj;
                    linkedHashSet = f12498c;
                    synchronized (linkedHashSet) {
                        linkedHashSet.remove(str);
                        C3057n0 c3057n02 = C3057n0.f11008a;
                        String host2 = uri.getHost();
                        long currentTimeMillis22 = System.currentTimeMillis() - j8;
                        StringBuilder m519t2 = AbstractC0203L.m519t("ProgressiveIndexWarm ", concat, " host=", host2, " tookMs=");
                        m519t2.append(currentTimeMillis22);
                        c3057n02.m5415e(m519t2.toString());
                        return C0900B.f3255a;
                    }
                }
            }
            if (i8 != 0) {
            }
            concat = (String) obj;
            linkedHashSet = f12498c;
            synchronized (linkedHashSet) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        c3457v2 = new C3457v2(this, abstractC3097c);
        Object obj3 = c3457v2.f12480s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c3457v2.f12482u;
    }
}
