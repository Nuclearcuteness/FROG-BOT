package p066H4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import p008B.AbstractC0203L;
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

/* renamed from: H4.F */
/* loaded from: classes3.dex */
public final class C1444F {

    /* renamed from: a */
    public static final C1444F f5056a = new C1444F();

    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m3137a(Context context, File file, AbstractC3097c abstractC3097c) {
        C1443E c1443e;
        int i8;
        BitmapFactory.Options options;
        int i9;
        Object m13011c;
        C10789p c10789p;
        Drawable drawable;
        Bitmap m11079H;
        if (abstractC3097c instanceof C1443E) {
            c1443e = (C1443E) abstractC3097c;
            int i10 = c1443e.f5055t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1443e.f5055t = i10 - Integer.MIN_VALUE;
                Object obj = c1443e.f5054s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1443e.f5055t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file.getPath(), options);
                    int i11 = options.outWidth;
                    if (i11 <= 0 || (i9 = options.outHeight) <= 0) {
                        return new C1472y("That isn't a picture this TV can read. Try a JPEG or PNG photo.", 415);
                    }
                    if (Math.min(i11, i9) < 128) {
                        return new C1472y(AbstractC0203L.m510k(options.outWidth, options.outHeight, "That picture is too small (", "×", "). Pick one at least 128 pixels on each side."), 422);
                    }
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = file;
                    c10780g.m17338b(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                    c10780g.f45899s = EnumC10885g.f46289m;
                    c10780g.f45887g = EnumC10882d.f46285n;
                    c10780g.f45893m = Boolean.FALSE;
                    EnumC10774a enumC10774a = EnumC10774a.f45850q;
                    c10780g.f45895o = enumC10774a;
                    c10780g.f45896p = enumC10774a;
                    C10781h m17337a = c10780g.m17337a();
                    C7494k m13007a = C7484a.m13007a(context);
                    c1443e.f5051p = context;
                    c1443e.f5052q = file;
                    c1443e.f5053r = options;
                    c1443e.f5055t = 1;
                    m13011c = m13007a.m13011c(m17337a, c1443e);
                    if (m13011c == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    BitmapFactory.Options options2 = c1443e.f5053r;
                    file = c1443e.f5052q;
                    Context context2 = c1443e.f5051p;
                    AbstractC4759u.m7881Y(obj);
                    options = options2;
                    context = context2;
                    m13011c = obj;
                }
                c10789p = !(m13011c instanceof C10789p) ? (C10789p) m13011c : null;
                if (c10789p != null || (drawable = c10789p.f45951a) == null || (m11079H = AbstractC6453h.m11079H(drawable)) == null) {
                    return new C1472y("That isn't a picture this TV can read. Try a JPEG or PNG photo.", 415);
                }
                int min = Math.min(m11079H.getWidth(), m11079H.getHeight());
                Bitmap createBitmap = Bitmap.createBitmap(m11079H, (m11079H.getWidth() - min) / 2, (m11079H.getHeight() - min) / 3, min, min);
                AbstractC5444k.m9027g(createBitmap, "createBitmap(...)");
                if (min != 512) {
                    createBitmap = Bitmap.createScaledBitmap(createBitmap, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN, true);
                    AbstractC5444k.m9027g(createBitmap, "createScaledBitmap(...)");
                }
                File file2 = new File(context.getFilesDir(), "profile_pictures");
                file2.mkdirs();
                File file3 = new File(file2, UUID.randomUUID() + ".jpg");
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 88, fileOutputStream);
                    fileOutputStream.close();
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int i12 = options.outWidth;
                    int i13 = options.outHeight;
                    String str = options.outMimeType;
                    long length = file.length();
                    long length2 = file3.length();
                    StringBuilder m517r = AbstractC0203L.m517r(i12, i13, "Profile picture stored from ", "x", " ");
                    m517r.append(str);
                    m517r.append(" bytes=");
                    m517r.append(length);
                    m517r.append(" -> ");
                    m517r.append(length2);
                    c3057n0.m5415e(m517r.toString());
                    String uri = Uri.fromFile(file3).toString();
                    AbstractC5444k.m9027g(uri, "toString(...)");
                    return new C1473z(uri);
                } finally {
                }
            }
        }
        c1443e = new C1443E(abstractC3097c);
        Object obj2 = c1443e.f5054s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1443e.f5055t;
        if (i8 != 0) {
        }
        if (!(m13011c instanceof C10789p)) {
        }
        if (c10789p != null) {
        }
        return new C1472y("That isn't a picture this TV can read. Try a JPEG or PNG photo.", 415);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        if (r9 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3138b(Context context, Uri uri, AbstractC3097c abstractC3097c) {
        C1441C c1441c;
        int i8;
        InputStream inputStream;
        if (abstractC3097c instanceof C1441C) {
            c1441c = (C1441C) abstractC3097c;
            int i9 = c1441c.f5047s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1441c.f5047s = i9 - Integer.MIN_VALUE;
                Object obj = c1441c.f5045q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1441c.f5047s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C1442D c1442d = new C1442D(context, uri, null);
                    c1441c.f5044p = context;
                    c1441c.f5047s = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c1442d, c1441c);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    }
                    context = c1441c.f5044p;
                    AbstractC4759u.m7881Y(obj);
                }
                inputStream = (InputStream) obj;
                if (inputStream != null) {
                    return new C1472y("That file could not be opened. Try another.", 400);
                }
                c1441c.f5044p = null;
                c1441c.f5047s = 2;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1440B(context, inputStream, null), c1441c);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            }
        }
        c1441c = new C1441C(this, abstractC3097c);
        Object obj2 = c1441c.f5045q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1441c.f5047s;
        if (i8 != 0) {
        }
        inputStream = (InputStream) obj2;
        if (inputStream != null) {
        }
    }
}
