package p013B4;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p054G1.C1187c;
import p054G1.C1191g;
import p090K3.C1992i;
import p091K4.C2166M4;
import p091K4.C2180N4;
import p091K4.C2461i;
import p091K4.C2475j;
import p091K4.C2503l;
import p091K4.C2679x7;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p136P7.AbstractC3580b;
import p136P7.C3568D;
import p136P7.C3569E;
import p145R.C3719g;
import p150R4.C3757A2;
import p174U3.AbstractC4748j;
import p174U3.C4754p;
import p174U3.C4757s;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p201X3.AbstractC5649b;
import p201X3.C5651d;
import p213Y6.AbstractC5779a;
import p247c4.C6501j;
import p247c4.C6516y;
import p248c5.C6532O;
import p256d4.AbstractC6836c;
import p290h4.C7583n;
import p293h7.C7703r;
import p299i4.AbstractC7788k;
import p299i4.AbstractC7789l;
import p299i4.AbstractC7791n;
import p299i4.C7779b;
import p299i4.C7782e;
import p299i4.C7784g;
import p299i4.C7785h;
import p299i4.C7786i;
import p299i4.C7792o;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p380r4.C10781h;
import p380r4.C10786m;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p398t7.C11142f;
import p398t7.C11145i;
import p412v4.AbstractC11539e;
import p414v7.AbstractC11572P;
import p414v7.C11571O;
import p420w4.C11826u;
import p445z3.C12363D;

/* renamed from: B4.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0339a implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f1135m;

    /* renamed from: n */
    public final /* synthetic */ Object f1136n;

    public /* synthetic */ C0339a(int i8, Object obj) {
        this.f1135m = i8;
        this.f1136n = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x009d, code lost:
    
        if (p299i4.AbstractC7789l.f31914a.contains(r11) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025f  */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        C0911j c0911j;
        C2166M4 c2166m4;
        C7785h c7785h;
        Exception exc;
        boolean z8;
        boolean z9;
        int i8;
        int i9;
        int min;
        double max;
        Exception exc2;
        Bitmap createBitmap;
        Bitmap.Config config;
        Bitmap.Config config2;
        Bitmap.Config config3;
        ColorSpace colorSpace;
        int m2398e;
        C1187c m2406c;
        int m2398e2;
        int i10;
        switch (this.f1135m) {
            case 0:
                return new File(((C0358t) this.f1136n).f1221b.getFilesDir(), "metadata-cache-v2");
            case 1:
                return AbstractC5444k.m9030j((Object[]) this.f1136n);
            case 2:
                C2461i c2461i = (C2461i) this.f1136n;
                C2503l c2503l = C2503l.f9042a;
                long j8 = c2461i.f8916a;
                C2475j c2475j = C2503l.f9047f;
                if (c2475j != null && c2475j.m4691a().f8916a == j8) {
                    C3057n0.f11008a.m5415e("AllAnime CAPTCHA cancelled");
                    ((C7703r) c2475j.m4692b()).m13344c0(null);
                }
                return C0900B.f3255a;
            case 3:
                C2166M4 c2166m42 = (C2166M4) this.f1136n;
                C2180N4 c2180n4 = C2180N4.f7940a;
                long j9 = c2166m42.f7885a;
                synchronized (c2180n4) {
                    c0911j = C2180N4.f7945f;
                }
                if (c0911j != null) {
                    if (((C2166M4) c0911j.f3268m).f7885a != j9) {
                        c0911j = null;
                    }
                    if (c0911j != null && (c2166m4 = (C2166M4) c0911j.f3268m) != null) {
                        C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.challenge.cancelled", AbstractC10303E.m16471y("host", c2166m4.f7886b), 8);
                        c2180n4.m4337a(j9, null);
                    }
                }
                return C0900B.f3255a;
            case 4:
                C3719g c3719g = (C3719g) this.f1136n;
                return Float.valueOf(c3719g.m6879a() / c3719g.f13495g.m8386f());
            case 5:
                C3757A2 c3757a2 = (C3757A2) this.f1136n;
                float f8 = c3757a2.f13580a;
                return Float.valueOf(f8 <= 0.0f ? 0.0f : AbstractC3487a.m6300D(c3757a2.f13581b.m8386f() / f8, 0.0f, 1.0f));
            case 6:
                C4754p c4754p = (C4754p) this.f1136n;
                c4754p.getClass();
                AbstractC6836c.m12154a(c4754p);
                return C0900B.f3255a;
            case 7:
                int i11 = 0;
                int i12 = Build.VERSION.SDK_INT;
                C4757s c4757s = (C4757s) this.f1136n;
                if (i12 >= 23) {
                    c4757s.getClass();
                    String str = C5651d.f22561r;
                    Context context = c4757s.f18818a;
                    if (i12 >= 34) {
                        AbstractC5649b.m9438b(context).cancelAll();
                    }
                    JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                    ArrayList m9441f = C5651d.m9441f(context, jobScheduler);
                    if (m9441f != null && !m9441f.isEmpty()) {
                        int size = m9441f.size();
                        while (i11 < size) {
                            Object obj = m9441f.get(i11);
                            i11++;
                            C5651d.m9439a(jobScheduler, ((JobInfo) obj).getId());
                        }
                    }
                }
                WorkDatabase workDatabase = c4757s.f18820c;
                C6516y mo10831v = workDatabase.mo10831v();
                WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
                workDatabase_Impl.m10812b();
                C6501j c6501j = mo10831v.f26320n;
                C1992i m2170a = c6501j.m2170a();
                try {
                    workDatabase_Impl.m10813c();
                    try {
                        m2170a.m4152b();
                        workDatabase_Impl.m10827q();
                        c6501j.m2173d(m2170a);
                        AbstractC4748j.m7845b(c4757s.f18819b, workDatabase, c4757s.f18822e);
                        return C0900B.f3255a;
                    } finally {
                        workDatabase_Impl.m10821k();
                    }
                } catch (Throwable th) {
                    c6501j.m2173d(m2170a);
                    throw th;
                }
            case 8:
                ((InterfaceC5042c) this.f1136n).mo350c(null);
                return C0900B.f3255a;
            case 9:
                return this.f1136n;
            case 10:
                return (C10781h) ((C7583n) this.f1136n).f31310D.getValue();
            case 11:
                BitmapFactory.Options options = new BitmapFactory.Options();
                C7782e c7782e = (C7782e) this.f1136n;
                AbstractC7791n abstractC7791n = c7782e.f31895a;
                C7779b c7779b = new C7779b(abstractC7791n.mo13450c());
                C3569E m6625c = AbstractC3580b.m6625c(c7779b);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new C3568D(m6625c.mo6566G()), null, options);
                Exception exc3 = c7779b.f31887n;
                if (exc3 != null) {
                    throw exc3;
                }
                options.inJustDecodeBounds = false;
                Paint paint = AbstractC7788k.f31913a;
                String str2 = options.outMimeType;
                Set set = AbstractC7789l.f31914a;
                int ordinal = c7782e.f31898d.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        if (str2 != null) {
                            break;
                        }
                    } else if (ordinal != 2) {
                        throw new C0907f();
                    }
                    C1191g c1191g = new C1191g(new C7786i(new C3568D(m6625c.mo6566G())));
                    C1187c m2406c2 = c1191g.m2406c("Orientation");
                    if (m2406c2 != null) {
                        try {
                            m2398e = m2406c2.m2398e(c1191g.f4070f);
                        } catch (NumberFormatException unused) {
                        }
                        boolean z10 = m2398e != 2 || m2398e == 7 || m2398e == 4 || m2398e == 5;
                        m2406c = c1191g.m2406c("Orientation");
                        if (m2406c != null) {
                            try {
                                m2398e2 = m2406c.m2398e(c1191g.f4070f);
                            } catch (NumberFormatException unused2) {
                            }
                            switch (m2398e2) {
                                case 3:
                                case 4:
                                    i10 = 180;
                                    break;
                                case 5:
                                case 8:
                                    i10 = 270;
                                    break;
                                case 6:
                                case 7:
                                    i10 = 90;
                                    break;
                                default:
                                    i10 = 0;
                                    break;
                            }
                            c7785h = new C7785h(i10, z10);
                            exc = c7779b.f31887n;
                            if (exc == null) {
                                throw exc;
                            }
                            options.inMutable = false;
                            int i13 = Build.VERSION.SDK_INT;
                            C10786m c10786m = c7782e.f31896b;
                            if (i13 >= 26 && (colorSpace = c10786m.f45935c) != null) {
                                options.inPreferredColorSpace = colorSpace;
                            }
                            options.inPremultiplied = c10786m.f45940h;
                            int i14 = c7785h.f31908b;
                            Bitmap.Config config4 = c10786m.f45934b;
                            boolean z11 = c7785h.f31907a;
                            if ((z11 || i14 > 0) && (config4 == null || AbstractC8970b.m15007H(config4))) {
                                config4 = Bitmap.Config.ARGB_8888;
                            }
                            if (c10786m.f45939g && config4 == Bitmap.Config.ARGB_8888 && AbstractC5444k.m9023c(options.outMimeType, "image/jpeg")) {
                                config4 = Bitmap.Config.RGB_565;
                            }
                            if (i13 >= 26) {
                                config = options.outConfig;
                                config2 = Bitmap.Config.RGBA_F16;
                                if (config == config2) {
                                    config3 = Bitmap.Config.HARDWARE;
                                    if (config4 != config3) {
                                        config4 = Bitmap.Config.RGBA_F16;
                                    }
                                }
                            }
                            options.inPreferredConfig = config4;
                            AbstractC3489c mo13449b = abstractC7791n.mo13449b();
                            boolean z12 = mo13449b instanceof C7792o;
                            Context context2 = c10786m.f45933a;
                            C10886h c10886h = c10786m.f45936d;
                            try {
                                if (z12 && AbstractC5444k.m9023c(c10886h, C10886h.f46292c)) {
                                    options.inSampleSize = 1;
                                    options.inScaled = true;
                                    options.inDensity = ((C7792o) mo13449b).f31921e;
                                    options.inTargetDensity = context2.getResources().getDisplayMetrics().densityDpi;
                                    z8 = z11;
                                } else {
                                    int i15 = options.outWidth;
                                    if (i15 <= 0 || (i8 = options.outHeight) <= 0) {
                                        z8 = z11;
                                        options.inSampleSize = 1;
                                        z9 = false;
                                        options.inScaled = false;
                                        Bitmap decodeStream = BitmapFactory.decodeStream(new C3568D(m6625c), null, options);
                                        m6625c.close();
                                        exc2 = c7779b.f31887n;
                                        if (exc2 == null) {
                                            throw exc2;
                                        }
                                        if (decodeStream == null) {
                                            throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                                        }
                                        decodeStream.setDensity(context2.getResources().getDisplayMetrics().densityDpi);
                                        if (z8 || i14 > 0) {
                                            Matrix matrix = new Matrix();
                                            float width = decodeStream.getWidth() / 2.0f;
                                            float height = decodeStream.getHeight() / 2.0f;
                                            if (z8) {
                                                matrix.postScale(-1.0f, 1.0f, width, height);
                                            }
                                            if (i14 > 0) {
                                                matrix.postRotate(i14, width, height);
                                            }
                                            RectF rectF = new RectF(0.0f, 0.0f, decodeStream.getWidth(), decodeStream.getHeight());
                                            matrix.mapRect(rectF);
                                            float f9 = rectF.left;
                                            if (f9 != 0.0f || rectF.top != 0.0f) {
                                                matrix.postTranslate(-f9, -rectF.top);
                                            }
                                            if (i14 == 90 || i14 == 270) {
                                                int height2 = decodeStream.getHeight();
                                                int width2 = decodeStream.getWidth();
                                                Bitmap.Config config5 = decodeStream.getConfig();
                                                if (config5 == null) {
                                                    config5 = Bitmap.Config.ARGB_8888;
                                                }
                                                createBitmap = Bitmap.createBitmap(height2, width2, config5);
                                            } else {
                                                int width3 = decodeStream.getWidth();
                                                int height3 = decodeStream.getHeight();
                                                Bitmap.Config config6 = decodeStream.getConfig();
                                                if (config6 == null) {
                                                    config6 = Bitmap.Config.ARGB_8888;
                                                }
                                                createBitmap = Bitmap.createBitmap(width3, height3, config6);
                                            }
                                            new Canvas(createBitmap).drawBitmap(decodeStream, matrix, AbstractC7788k.f31913a);
                                            decodeStream.recycle();
                                            decodeStream = createBitmap;
                                        }
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(context2.getResources(), decodeStream);
                                        if (options.inSampleSize > 1 || options.inScaled) {
                                            z9 = true;
                                        }
                                        return new C7784g(bitmapDrawable, z9);
                                    }
                                    int i16 = (i14 == 90 || i14 == 270) ? i8 : i15;
                                    if (i14 != 90 && i14 != 270) {
                                        i15 = i8;
                                    }
                                    C10886h c10886h2 = C10886h.f46292c;
                                    boolean m9023c = AbstractC5444k.m9023c(c10886h, c10886h2);
                                    EnumC10885g enumC10885g = c10786m.f45937e;
                                    int m18816d = m9023c ? i16 : AbstractC11539e.m18816d(c10886h.f46293a, enumC10885g);
                                    int m18816d2 = AbstractC5444k.m9023c(c10886h, c10886h2) ? i15 : AbstractC11539e.m18816d(c10886h.f46294b, enumC10885g);
                                    int highestOneBit = Integer.highestOneBit(i16 / m18816d);
                                    int highestOneBit2 = Integer.highestOneBit(i15 / m18816d2);
                                    int ordinal2 = enumC10885g.ordinal();
                                    if (ordinal2 != 0) {
                                        z8 = z11;
                                        i9 = 1;
                                        if (ordinal2 != 1) {
                                            throw new C0907f();
                                        }
                                        min = Math.max(highestOneBit, highestOneBit2);
                                    } else {
                                        z8 = z11;
                                        i9 = 1;
                                        min = Math.min(highestOneBit, highestOneBit2);
                                    }
                                    if (min < i9) {
                                        min = 1;
                                    }
                                    options.inSampleSize = min;
                                    double d8 = i16;
                                    double d9 = min;
                                    double d10 = i15 / d9;
                                    double d11 = m18816d / (d8 / d9);
                                    double d12 = m18816d2 / d10;
                                    int ordinal3 = enumC10885g.ordinal();
                                    if (ordinal3 == 0) {
                                        max = Math.max(d11, d12);
                                    } else {
                                        if (ordinal3 != 1) {
                                            throw new C0907f();
                                        }
                                        max = Math.min(d11, d12);
                                    }
                                    if (c10786m.f45938f && max > 1.0d) {
                                        max = 1.0d;
                                    }
                                    boolean z13 = max == 1.0d;
                                    options.inScaled = !z13;
                                    if (!z13) {
                                        if (max > 1.0d) {
                                            options.inDensity = AbstractC5779a.m9569L(Integer.MAX_VALUE / max);
                                            options.inTargetDensity = Integer.MAX_VALUE;
                                        } else {
                                            options.inDensity = Integer.MAX_VALUE;
                                            options.inTargetDensity = AbstractC5779a.m9569L(Integer.MAX_VALUE * max);
                                        }
                                    }
                                }
                                Bitmap decodeStream2 = BitmapFactory.decodeStream(new C3568D(m6625c), null, options);
                                m6625c.close();
                                exc2 = c7779b.f31887n;
                                if (exc2 == null) {
                                }
                            } finally {
                            }
                            z9 = false;
                        }
                        m2398e2 = 1;
                        switch (m2398e2) {
                        }
                        c7785h = new C7785h(i10, z10);
                        exc = c7779b.f31887n;
                        if (exc == null) {
                        }
                    }
                    m2398e = 1;
                    if (m2398e != 2) {
                    }
                    m2406c = c1191g.m2406c("Orientation");
                    if (m2406c != null) {
                    }
                    m2398e2 = 1;
                    switch (m2398e2) {
                    }
                    c7785h = new C7785h(i10, z10);
                    exc = c7779b.f31887n;
                    if (exc == null) {
                    }
                }
                c7785h = C7785h.f31906c;
                exc = c7779b.f31887n;
                if (exc == null) {
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C11142f c11142f = (C11142f) this.f1136n;
                return Integer.valueOf(AbstractC11572P.m18853d(c11142f, c11142f.f47441k));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return AbstractC10108l.m16112O("kotlin.Unit", C11145i.f47448i, new SerialDescriptor[0], new C2679x7(10, (C11571O) this.f1136n));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C6532O) this.f1136n).m11475j();
                return C0900B.f3255a;
            default:
                ((C12363D) this.f1136n).m19593n(new C11826u(6), "notifications");
                return C0900B.f3255a;
        }
    }
}
