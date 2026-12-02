package p100L4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import p008B.AbstractC0203L;
import p012B3.C0331a;
import p050F6.AbstractC1147p;
import p066H4.C1467t;
import p066H4.C1468u;
import p066H4.C1472y;
import p066H4.C1473z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6453h;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p357o7.ExecutorC10362d;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10789p;
import p380r4.EnumC10774a;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;

/* renamed from: L4.f */
/* loaded from: classes3.dex */
public final class C2889f {

    /* renamed from: a */
    public static final C2889f f10383a = new C2889f();

    /* renamed from: b */
    public static final C1468u f10384b = new C1468u("Background for your TV", "Pick a photo. It fills the app's background, darkened so everything stays readable.", 4194304, 320, 1440, true, "That photo is too large. Pick one under 4 MB.", new C1467t(3, (InterfaceC2717d) null, 1));

    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5203a(Context context, File file, AbstractC3097c abstractC3097c) {
        C2885e c2885e;
        int i8;
        BitmapFactory.Options options;
        int i9;
        Object m13011c;
        C10789p c10789p;
        Drawable drawable;
        Bitmap m11079H;
        if (abstractC3097c instanceof C2885e) {
            c2885e = (C2885e) abstractC3097c;
            int i10 = c2885e.f10372t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2885e.f10372t = i10 - Integer.MIN_VALUE;
                Object obj = c2885e.f10371s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2885e.f10372t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file.getPath(), options);
                    int i11 = options.outWidth;
                    if (i11 <= 0 || (i9 = options.outHeight) <= 0) {
                        return new C1472y("That isn't a picture the app can read. Try a JPEG or PNG photo.", 415);
                    }
                    if (Math.min(i11, i9) < 320) {
                        return new C1472y(AbstractC0203L.m510k(options.outWidth, options.outHeight, "That picture is too small (", "×", "). Pick one at least 320 pixels on each side."), 422);
                    }
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = file;
                    c10780g.m17338b(2560, 2560);
                    c10780g.f45899s = EnumC10885g.f46290n;
                    c10780g.f45887g = EnumC10882d.f46285n;
                    c10780g.f45893m = Boolean.FALSE;
                    EnumC10774a enumC10774a = EnumC10774a.f45850q;
                    c10780g.f45895o = enumC10774a;
                    c10780g.f45896p = enumC10774a;
                    C10781h m17337a = c10780g.m17337a();
                    C7494k m13007a = C7484a.m13007a(context);
                    c2885e.f10368p = context;
                    c2885e.f10369q = file;
                    c2885e.f10370r = options;
                    c2885e.f10372t = 1;
                    m13011c = m13007a.m13011c(m17337a, c2885e);
                    if (m13011c == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    BitmapFactory.Options options2 = c2885e.f10370r;
                    file = c2885e.f10369q;
                    Context context2 = c2885e.f10368p;
                    AbstractC4759u.m7881Y(obj);
                    options = options2;
                    context = context2;
                    m13011c = obj;
                }
                c10789p = !(m13011c instanceof C10789p) ? (C10789p) m13011c : null;
                if (c10789p != null || (drawable = c10789p.f45951a) == null || (m11079H = AbstractC6453h.m11079H(drawable)) == null) {
                    return new C1472y("That isn't a picture the app can read. Try a JPEG or PNG photo.", 415);
                }
                File file2 = new File(context.getFilesDir(), "app_backgrounds");
                file2.mkdirs();
                File file3 = new File(file2, UUID.randomUUID() + ".jpg");
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    m11079H.compress(Bitmap.CompressFormat.JPEG, 88, fileOutputStream);
                    fileOutputStream.close();
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int i12 = options.outWidth;
                    int i13 = options.outHeight;
                    String str = options.outMimeType;
                    long length = file.length();
                    int width = m11079H.getWidth();
                    int height = m11079H.getHeight();
                    long length2 = file3.length();
                    StringBuilder m517r = AbstractC0203L.m517r(i12, i13, "App background stored from ", "x", " ");
                    m517r.append(str);
                    m517r.append(" bytes=");
                    m517r.append(length);
                    m517r.append(" -> ");
                    m517r.append(width);
                    m517r.append("x");
                    m517r.append(height);
                    m517r.append(" ");
                    m517r.append(length2);
                    c3057n0.m5415e(m517r.toString());
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        ArrayList arrayList = new ArrayList();
                        for (File file4 : listFiles) {
                            if (!AbstractC5444k.m9023c(file4, file3)) {
                                arrayList.add(file4);
                            }
                        }
                        Iterator it = AbstractC1147p.m2296H0(AbstractC1147p.m2324j1(arrayList, new C0331a(8)), 5).iterator();
                        while (it.hasNext()) {
                            ((File) it.next()).delete();
                        }
                    }
                    String uri = Uri.fromFile(file3).toString();
                    AbstractC5444k.m9027g(uri, "toString(...)");
                    return new C1473z(uri);
                } finally {
                }
            }
        }
        c2885e = new C2885e(abstractC3097c);
        Object obj2 = c2885e.f10371s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2885e.f10372t;
        if (i8 != 0) {
        }
        if (!(m13011c instanceof C10789p)) {
        }
        if (c10789p != null) {
        }
        return new C1472y("That isn't a picture the app can read. Try a JPEG or PNG photo.", 415);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r14 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m5204b(Context context, Uri uri, AbstractC3097c abstractC3097c) {
        C2873b c2873b;
        int i8;
        InputStream inputStream;
        if (abstractC3097c instanceof C2873b) {
            c2873b = (C2873b) abstractC3097c;
            int i9 = c2873b.f10062s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2873b.f10062s = i9 - Integer.MIN_VALUE;
                Object obj = c2873b.f10060q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2873b.f10062s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C2881d c2881d = new C2881d(context, uri, null);
                    c2873b.f10059p = context;
                    c2873b.f10062s = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c2881d, c2873b);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    context = c2873b.f10059p;
                    AbstractC4759u.m7881Y(obj);
                }
                Context context2 = context;
                inputStream = (InputStream) obj;
                if (inputStream != null) {
                    return new C1472y("That file could not be opened. Try another.", 400);
                }
                c2873b.f10059p = null;
                c2873b.f10062s = 2;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2877c(context2, inputStream, 41943040L, null), c2873b);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            }
        }
        c2873b = new C2873b(this, abstractC3097c);
        Object obj2 = c2873b.f10060q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2873b.f10062s;
        if (i8 != 0) {
        }
        Context context22 = context;
        inputStream = (InputStream) obj2;
        if (inputStream != null) {
        }
    }
}
