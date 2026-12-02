package p337m4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.concurrent.CancellationException;
import p009B0.C0307x;
import p041E6.C0907f;
import p041E6.C0911j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p247c4.C6505n;
import p281g4.C7485b;
import p281g4.C7486c;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;
import p299i4.AbstractC7791n;
import p299i4.C7780c;
import p299i4.C7782e;
import p299i4.C7784g;
import p299i4.C7790m;
import p299i4.EnumC7783f;
import p328l4.AbstractC9579e;
import p328l4.C9578d;
import p328l4.C9587m;
import p328l4.InterfaceC9580f;
import p328l4.InterfaceC9581g;
import p354o4.C10349a;
import p363p4.C10615c;
import p363p4.C10616d;
import p380r4.C10781h;
import p380r4.C10786m;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p412v4.AbstractC11539e;
import p412v4.ComponentCallbacks2C11545k;

/* renamed from: m4.i */
/* loaded from: classes.dex */
public final class C10155i {

    /* renamed from: a */
    public final C7494k f43478a;

    /* renamed from: b */
    public final ComponentCallbacks2C11545k f43479b;

    /* renamed from: c */
    public final C6505n f43480c;

    /* renamed from: d */
    public final C0307x f43481d;

    public C10155i(C7494k c7494k, ComponentCallbacks2C11545k componentCallbacks2C11545k, C6505n c6505n) {
        this.f43478a = c7494k;
        this.f43479b = componentCallbacks2C11545k;
        this.f43480c = c6505n;
        this.f43481d = new C0307x(c7494k, c6505n);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c1 -> B:10:0x00c8). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m16255a(C10155i c10155i, C9587m c9587m, C7485b c7485b, C10781h c10781h, Object obj, C10786m c10786m, C7486c c7486c, AbstractC3097c abstractC3097c) {
        C10148b c10148b;
        C10155i c10155i2;
        int i8;
        C9587m c9587m2;
        C10781h c10781h2;
        Object obj2;
        C10786m c10786m2;
        C7486c c7486c2;
        C10148b c10148b2;
        int i9;
        C7485b c7485b2;
        List list;
        C0911j c0911j;
        c10155i.getClass();
        if (abstractC3097c instanceof C10148b) {
            c10148b = (C10148b) abstractC3097c;
            int i10 = c10148b.f43423z;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10148b.f43423z = i10 - Integer.MIN_VALUE;
                c10155i2 = c10155i;
                Object obj3 = c10148b.f43421x;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10148b.f43423z;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    c9587m2 = c9587m;
                    c10781h2 = c10781h;
                    obj2 = obj;
                    c10786m2 = c10786m;
                    c7486c2 = c7486c;
                    c10148b2 = c10148b;
                    i9 = 0;
                    c7485b2 = c7485b;
                    C7494k c7494k = c10155i2.f43478a;
                    list = c7485b2.f30883e;
                    if (i9 >= list.size()) {
                    }
                    if (c0911j != null) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i11 = c10148b.f43420w;
                    C7486c c7486c3 = c10148b.f43419v;
                    C10786m c10786m3 = c10148b.f43418u;
                    Object obj4 = c10148b.f43417t;
                    C10781h c10781h3 = c10148b.f43416s;
                    C7485b c7485b3 = c10148b.f43415r;
                    C9587m c9587m3 = c10148b.f43414q;
                    C10155i c10155i3 = c10148b.f43413p;
                    AbstractC4759u.m7881Y(obj3);
                    C10148b c10148b3 = c10148b;
                    c7485b2 = c7485b3;
                    i9 = i11;
                    c10155i2 = c10155i3;
                    c7486c2 = c7486c3;
                    c10781h2 = c10781h3;
                    c10786m2 = c10786m3;
                    obj2 = obj4;
                    C7784g c7784g = (C7784g) obj3;
                    c7486c2.getClass();
                    if (c7784g == null) {
                        EnumC7783f enumC7783f = c9587m3.f40409c;
                        AbstractC7791n abstractC7791n = c9587m3.f40407a;
                        C7790m c7790m = abstractC7791n instanceof C7790m ? (C7790m) abstractC7791n : null;
                        return new C10147a(c7784g.f31904a, c7784g.f31905b, enumC7783f, c7790m != null ? c7790m.f31917o : null);
                    }
                    c9587m2 = c9587m3;
                    c10148b2 = c10148b3;
                    C7494k c7494k2 = c10155i2.f43478a;
                    list = c7485b2.f30883e;
                    if (i9 >= list.size()) {
                        C7780c c7780c = (C7780c) list.get(i9);
                        c7780c.getClass();
                        c0911j = new C0911j(new C7782e(c9587m2.f40407a, c10786m2, c7780c.f31889b, c7780c.f31888a), Integer.valueOf(i9));
                    } else {
                        c0911j = null;
                    }
                    if (c0911j != null) {
                        throw new IllegalStateException(("Unable to create a decoder that supports: " + obj2).toString());
                    }
                    C7782e c7782e = (C7782e) c0911j.f3268m;
                    int intValue = ((Number) c0911j.f3269n).intValue() + 1;
                    c7486c2.getClass();
                    c10148b2.f43413p = c10155i2;
                    c10148b2.f43414q = c9587m2;
                    c10148b2.f43415r = c7485b2;
                    c10148b2.f43416s = c10781h2;
                    c10148b2.f43417t = obj2;
                    c10148b2.f43418u = c10786m2;
                    c10148b2.f43419v = c7486c2;
                    c10148b2.f43420w = intValue;
                    c10148b2.f43423z = 1;
                    Object m13448a = c7782e.m13448a(c10148b2);
                    if (m13448a == enumC2975a) {
                        return enumC2975a;
                    }
                    C10148b c10148b4 = c10148b2;
                    c9587m3 = c9587m2;
                    obj3 = m13448a;
                    i9 = intValue;
                    c10148b3 = c10148b4;
                    C7784g c7784g2 = (C7784g) obj3;
                    c7486c2.getClass();
                    if (c7784g2 == null) {
                    }
                }
            }
        }
        c10155i2 = c10155i;
        c10148b = new C10148b(c10155i2, abstractC3097c);
        Object obj32 = c10148b.f43421x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10148b.f43423z;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0185, code lost:
    
        if (r12.f45916l == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01a0, code lost:
    
        if (r1 == r7) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:26:0x004e, B:27:0x0113, B:45:0x0068, B:47:0x00d9, B:49:0x00e4, B:54:0x00f7, B:67:0x0121, B:69:0x012a, B:71:0x01ba, B:72:0x01bf), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0121 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:26:0x004e, B:27:0x0113, B:45:0x0068, B:47:0x00d9, B:49:0x00e4, B:54:0x00f7, B:67:0x0121, B:69:0x012a, B:71:0x01ba, B:72:0x01bf), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0075  */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m16256b(C10155i c10155i, C10781h c10781h, Object obj, C10786m c10786m, C7486c c7486c, AbstractC3097c abstractC3097c) {
        C10149c c10149c;
        C5457x c5457x;
        C9587m c9587m;
        C10155i c10155i2;
        Object obj2;
        C7486c c7486c2;
        C5457x c5457x2;
        C5457x c5457x3;
        C5457x c5457x4;
        C5457x c5457x5;
        C10781h c10781h2;
        Object obj3;
        AbstractC9579e abstractC9579e;
        C10781h c10781h3;
        C5457x c5457x6;
        C7486c c7486c3;
        C10155i c10155i3;
        C5457x c5457x7;
        C10155i c10155i4;
        C10147a c10147a;
        C9587m c9587m2;
        List list;
        Object obj4;
        Bitmap bitmap;
        c10155i.getClass();
        try {
            if (abstractC3097c instanceof C10149c) {
                c10149c = (C10149c) abstractC3097c;
                int i8 = c10149c.f43434z;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c10149c.f43434z = i8 - Integer.MIN_VALUE;
                    C10149c c10149c2 = c10149c;
                    Object obj5 = c10149c2.f43432x;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    c5457x = c10149c2.f43434z;
                    if (c5457x != 0) {
                        AbstractC4759u.m7881Y(obj5);
                        C5457x c5457x8 = new C5457x();
                        c5457x8.f22113m = c10786m;
                        C5457x c5457x9 = new C5457x();
                        c5457x9.f22113m = c10155i.f43478a.f30915h;
                        C5457x c5457x10 = new C5457x();
                        try {
                            c5457x8.f22113m = c10155i.f43480c.m11365r((C10786m) c5457x8.f22113m);
                            c10781h.getClass();
                            C7485b c7485b = (C7485b) c5457x9.f22113m;
                            C10786m c10786m2 = (C10786m) c5457x8.f22113m;
                            c10149c2.f43424p = c10155i;
                            c10149c2.f43425q = c10781h;
                            c10149c2.f43426r = obj;
                            c10149c2.f43427s = c7486c;
                            c10149c2.f43428t = c5457x8;
                            c10149c2.f43429u = c5457x9;
                            c10149c2.f43430v = c5457x10;
                            c10149c2.f43431w = c5457x10;
                            c10149c2.f43434z = 1;
                            Object m16257c = c10155i.m16257c(c7485b, c10781h, obj, c10786m2, c7486c, c10149c2);
                            if (m16257c != enumC2975a) {
                                c10155i2 = c10155i;
                                obj2 = obj;
                                c7486c2 = c7486c;
                                c5457x2 = c5457x8;
                                c5457x3 = c5457x9;
                                c5457x4 = c5457x10;
                                c5457x5 = c5457x4;
                                c10781h2 = c10781h;
                                obj3 = m16257c;
                            }
                            return enumC2975a;
                        } catch (Throwable th) {
                            th = th;
                            c5457x = c5457x10;
                            Object obj6 = c5457x.f22113m;
                            c9587m = obj6 instanceof C9587m ? (C9587m) obj6 : null;
                            if (c9587m != null) {
                                AbstractC11539e.m18813a(c9587m.f40407a);
                            }
                            throw th;
                        }
                    }
                    if (c5457x == 1) {
                        c5457x4 = c10149c2.f43431w;
                        c5457x5 = c10149c2.f43430v;
                        C5457x c5457x11 = c10149c2.f43429u;
                        C5457x c5457x12 = c10149c2.f43428t;
                        C7486c c7486c4 = (C7486c) c10149c2.f43427s;
                        Object obj7 = c10149c2.f43426r;
                        c10781h2 = c10149c2.f43425q;
                        C10155i c10155i5 = c10149c2.f43424p;
                        AbstractC4759u.m7881Y(obj5);
                        c5457x3 = c5457x11;
                        c5457x2 = c5457x12;
                        c7486c2 = c7486c4;
                        obj2 = obj7;
                        c10155i2 = c10155i5;
                        obj3 = obj5;
                    } else {
                        if (c5457x != 2) {
                            if (c5457x != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj5);
                            C10147a c10147a2 = (C10147a) obj5;
                            Drawable drawable = c10147a2.f43409a;
                            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                                bitmap.prepareToDraw();
                            }
                            return c10147a2;
                        }
                        c5457x5 = c10149c2.f43428t;
                        c5457x7 = (C5457x) c10149c2.f43427s;
                        c7486c3 = (C7486c) c10149c2.f43426r;
                        c10781h3 = c10149c2.f43425q;
                        c10155i4 = c10149c2.f43424p;
                        AbstractC4759u.m7881Y(obj5);
                        obj4 = obj5;
                        c5457x6 = c5457x7;
                        c10155i3 = c10155i4;
                        c10147a = (C10147a) obj4;
                        C7486c c7486c5 = c7486c3;
                        C10781h c10781h4 = c10781h3;
                        Object obj8 = c5457x5.f22113m;
                        c9587m2 = obj8 instanceof C9587m ? (C9587m) obj8 : null;
                        if (c9587m2 != null) {
                            AbstractC11539e.m18813a(c9587m2.f40407a);
                        }
                        C10786m c10786m3 = (C10786m) c5457x6.f22113m;
                        c10149c2.f43424p = null;
                        c10149c2.f43425q = null;
                        c10149c2.f43426r = null;
                        c10149c2.f43427s = null;
                        c10149c2.f43428t = null;
                        c10149c2.f43429u = null;
                        c10149c2.f43430v = null;
                        c10149c2.f43431w = null;
                        c10149c2.f43434z = 3;
                        c10155i3.getClass();
                        list = c10781h4.f45912h;
                        obj5 = c10147a;
                        if (!list.isEmpty()) {
                            if (!(c10147a.f43409a instanceof BitmapDrawable)) {
                                obj5 = c10147a;
                            }
                            obj5 = AbstractC7635F.m13216H(c10781h4.f45926v, new C10154h(c10155i3, c10147a, c10786m3, list, c7486c5, c10781h4, null), c10149c2);
                        }
                    }
                    c5457x4.f22113m = obj3;
                    Object obj9 = c5457x5.f22113m;
                    abstractC9579e = (AbstractC9579e) obj9;
                    if (abstractC9579e instanceof C9587m) {
                        c10781h3 = c10781h2;
                        c5457x6 = c5457x2;
                        c7486c3 = c7486c2;
                        if (!(abstractC9579e instanceof C9578d)) {
                            throw new C0907f();
                        }
                        c10155i3 = c10155i2;
                        c10147a = new C10147a(((C9578d) obj9).m15891b(), ((C9578d) c5457x5.f22113m).m15892c(), ((C9578d) c5457x5.f22113m).m15890a(), null);
                        C7486c c7486c52 = c7486c3;
                        C10781h c10781h42 = c10781h3;
                        Object obj82 = c5457x5.f22113m;
                        if (obj82 instanceof C9587m) {
                        }
                        if (c9587m2 != null) {
                        }
                        C10786m c10786m32 = (C10786m) c5457x6.f22113m;
                        c10149c2.f43424p = null;
                        c10149c2.f43425q = null;
                        c10149c2.f43426r = null;
                        c10149c2.f43427s = null;
                        c10149c2.f43428t = null;
                        c10149c2.f43429u = null;
                        c10149c2.f43430v = null;
                        c10149c2.f43431w = null;
                        c10149c2.f43434z = 3;
                        c10155i3.getClass();
                        list = c10781h42.f45912h;
                        obj5 = c10147a;
                        if (!list.isEmpty()) {
                        }
                    } else {
                        AbstractC7719z abstractC7719z = c10781h2.f45925u;
                        C5457x c5457x13 = c5457x5;
                        C10781h c10781h5 = c10781h2;
                        try {
                            C10150d c10150d = new C10150d(c10155i2, c5457x13, c5457x3, c10781h5, obj2, c5457x2, c7486c2, null);
                            c10781h3 = c10781h5;
                            C5457x c5457x14 = c5457x2;
                            c7486c3 = c7486c2;
                            c10149c2.f43424p = c10155i2;
                            c10149c2.f43425q = c10781h3;
                            c10149c2.f43426r = c7486c3;
                            c10149c2.f43427s = c5457x14;
                            c10149c2.f43428t = c5457x5;
                            c10149c2.f43429u = null;
                            c10149c2.f43430v = null;
                            c10149c2.f43431w = null;
                            c10149c2.f43434z = 2;
                            Object m13216H = AbstractC7635F.m13216H(abstractC7719z, c10150d, c10149c2);
                            if (m13216H == enumC2975a) {
                                return enumC2975a;
                            }
                            c5457x7 = c5457x14;
                            c10155i4 = c10155i2;
                            obj4 = m13216H;
                            c5457x6 = c5457x7;
                            c10155i3 = c10155i4;
                            c10147a = (C10147a) obj4;
                            C7486c c7486c522 = c7486c3;
                            C10781h c10781h422 = c10781h3;
                            Object obj822 = c5457x5.f22113m;
                            if (obj822 instanceof C9587m) {
                            }
                            if (c9587m2 != null) {
                            }
                            C10786m c10786m322 = (C10786m) c5457x6.f22113m;
                            c10149c2.f43424p = null;
                            c10149c2.f43425q = null;
                            c10149c2.f43426r = null;
                            c10149c2.f43427s = null;
                            c10149c2.f43428t = null;
                            c10149c2.f43429u = null;
                            c10149c2.f43430v = null;
                            c10149c2.f43431w = null;
                            c10149c2.f43434z = 3;
                            c10155i3.getClass();
                            list = c10781h422.f45912h;
                            obj5 = c10147a;
                            if (!list.isEmpty()) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c5457x = c5457x13;
                            Object obj62 = c5457x.f22113m;
                            if (obj62 instanceof C9587m) {
                            }
                            if (c9587m != null) {
                            }
                            throw th;
                        }
                    }
                }
            }
            if (c5457x != 0) {
            }
            c5457x4.f22113m = obj3;
            Object obj92 = c5457x5.f22113m;
            abstractC9579e = (AbstractC9579e) obj92;
            if (abstractC9579e instanceof C9587m) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        c10149c = new C10149c(c10155i, abstractC3097c);
        C10149c c10149c22 = c10149c;
        Object obj52 = c10149c22.f43432x;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        c5457x = c10149c22.f43434z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c8 -> B:10:0x00ca). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16257c(C7485b c7485b, C10781h c10781h, Object obj, C10786m c10786m, C7486c c7486c, AbstractC3097c abstractC3097c) {
        C10151e c10151e;
        C10155i c10155i;
        int i8;
        C7485b c7485b2;
        Object obj2;
        C10786m c10786m2;
        C7486c c7486c2;
        C10151e c10151e2;
        C10155i c10155i2;
        int i9;
        C10781h c10781h2;
        int size;
        C0911j c0911j;
        if (abstractC3097c instanceof C10151e) {
            c10151e = (C10151e) abstractC3097c;
            int i10 = c10151e.f43452y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c10151e.f43452y = i10 - Integer.MIN_VALUE;
                c10155i = this;
                Object obj3 = c10151e.f43450w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10151e.f43452y;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    c7485b2 = c7485b;
                    obj2 = obj;
                    c10786m2 = c10786m;
                    c7486c2 = c7486c;
                    c10151e2 = c10151e;
                    c10155i2 = c10155i;
                    i9 = 0;
                    c10781h2 = c10781h;
                    C7494k c7494k = c10155i2.f43478a;
                    List list = c7485b2.f30882d;
                    size = list.size();
                    while (true) {
                        if (i9 < size) {
                        }
                        i9++;
                    }
                    if (c0911j != null) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i11 = c10151e.f43449v;
                    C7486c c7486c3 = c10151e.f43448u;
                    C10786m c10786m3 = c10151e.f43447t;
                    Object obj4 = c10151e.f43446s;
                    C10781h c10781h3 = c10151e.f43445r;
                    C7485b c7485b3 = c10151e.f43444q;
                    c10155i2 = c10151e.f43443p;
                    AbstractC4759u.m7881Y(obj3);
                    c10151e2 = c10151e;
                    c10781h2 = c10781h3;
                    i9 = i11;
                    obj2 = obj4;
                    c7486c2 = c7486c3;
                    c10786m2 = c10786m3;
                    AbstractC9579e abstractC9579e = (AbstractC9579e) obj3;
                    try {
                        c7486c2.getClass();
                        if (abstractC9579e == null) {
                            return abstractC9579e;
                        }
                        c7485b2 = c7485b3;
                        C7494k c7494k2 = c10155i2.f43478a;
                        List list2 = c7485b2.f30882d;
                        size = list2.size();
                        while (true) {
                            if (i9 < size) {
                                c0911j = null;
                                break;
                            }
                            C0911j c0911j2 = (C0911j) list2.get(i9);
                            InterfaceC9580f interfaceC9580f = (InterfaceC9580f) c0911j2.f3268m;
                            if (((Class) c0911j2.f3269n).isAssignableFrom(obj2.getClass())) {
                                AbstractC5444k.m9026f(interfaceC9580f, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                                InterfaceC9581g mo15888a = interfaceC9580f.mo15888a(obj2, c10786m2);
                                if (mo15888a != null) {
                                    c0911j = new C0911j(mo15888a, Integer.valueOf(i9));
                                    break;
                                }
                            }
                            i9++;
                        }
                        if (c0911j != null) {
                            throw new IllegalStateException(("Unable to create a fetcher that supports: " + obj2).toString());
                        }
                        InterfaceC9581g interfaceC9581g = (InterfaceC9581g) c0911j.f3268m;
                        i9 = ((Number) c0911j.f3269n).intValue() + 1;
                        c7486c2.getClass();
                        c10151e2.f43443p = c10155i2;
                        c10151e2.f43444q = c7485b2;
                        c10151e2.f43445r = c10781h2;
                        c10151e2.f43446s = obj2;
                        c10151e2.f43447t = c10786m2;
                        c10151e2.f43448u = c7486c2;
                        c10151e2.f43449v = i9;
                        c10151e2.f43452y = 1;
                        Object mo15889a = interfaceC9581g.mo15889a(c10151e2);
                        if (mo15889a == enumC2975a) {
                            return enumC2975a;
                        }
                        c7485b3 = c7485b2;
                        obj3 = mo15889a;
                        AbstractC9579e abstractC9579e2 = (AbstractC9579e) obj3;
                        c7486c2.getClass();
                        if (abstractC9579e2 == null) {
                        }
                    } catch (Throwable th) {
                        C9587m c9587m = abstractC9579e2 instanceof C9587m ? (C9587m) abstractC9579e2 : null;
                        if (c9587m != null) {
                            AbstractC11539e.m18813a(c9587m.f40407a);
                        }
                        throw th;
                    }
                }
            }
        }
        c10155i = this;
        c10151e = new C10151e(c10155i, abstractC3097c);
        Object obj32 = c10151e.f43450w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10151e.f43452y;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16258d(C10157k c10157k, AbstractC3097c abstractC3097c) {
        C10152f c10152f;
        int i8;
        C10155i c10155i;
        C10155i c10155i2 = this;
        C10157k c10157k2 = c10157k;
        C0307x c0307x = c10155i2.f43481d;
        if (abstractC3097c instanceof C10152f) {
            c10152f = (C10152f) abstractC3097c;
            int i9 = c10152f.f43457t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10152f.f43457t = i9 - Integer.MIN_VALUE;
                C10152f c10152f2 = c10152f;
                Object obj = c10152f2.f43455r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10152f2.f43457t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        C10781h c10781h = c10157k2.f43490d;
                        Object obj2 = c10781h.f45906b;
                        C10886h c10886h = c10157k2.f43491e;
                        Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                        C7486c c7486c = c10157k2.f43492f;
                        C10786m m11359k = c10155i2.f43480c.m11359k(c10781h, c10886h);
                        EnumC10885g enumC10885g = m11359k.f45937e;
                        List list = c10155i2.f43478a.f30915h.f30880b;
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            try {
                                C0911j c0911j = (C0911j) list.get(i10);
                                C10349a c10349a = (C10349a) c0911j.f3268m;
                                if (((Class) c0911j.f3269n).isAssignableFrom(obj2.getClass())) {
                                    AbstractC5444k.m9026f(c10349a, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                                    Object m16576a = c10349a.m16576a(obj2, m11359k);
                                    if (m16576a != null) {
                                        obj2 = m16576a;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                c10155i2 = this;
                                c10155i = c10155i2;
                                if (!(th instanceof CancellationException)) {
                                }
                            }
                        }
                        try {
                            C10615c m714E = c0307x.m714E(c10781h, obj2, m11359k, c7486c);
                            C10616d m745x = m714E != null ? c0307x.m745x(c10781h, m714E, c10886h, enumC10885g) : null;
                            if (m745x != null) {
                                return C0307x.m710F(c10157k2, c10781h, m714E, m745x);
                            }
                            try {
                                AbstractC7719z abstractC7719z = c10781h.f45924t;
                                c10155i2 = this;
                                C10153g c10153g = new C10153g(c10155i2, c10781h, obj2, m11359k, c7486c, m714E, c10157k2, null);
                                c10152f2.f43453p = c10155i2;
                                c10152f2.f43454q = c10157k2;
                                c10152f2.f43457t = 1;
                                Object m13216H = AbstractC7635F.m13216H(abstractC7719z, c10153g, c10152f2);
                                return m13216H == enumC2975a ? enumC2975a : m13216H;
                            } catch (Throwable th2) {
                                th = th2;
                                c10155i2 = this;
                                c10155i = c10155i2;
                                if (!(th instanceof CancellationException)) {
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C10157k c10157k3 = c10152f2.f43454q;
                    c10155i = c10152f2.f43453p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    } catch (Throwable th5) {
                        th = th5;
                        c10157k2 = c10157k3;
                    }
                }
                if (!(th instanceof CancellationException)) {
                    throw th;
                }
                C6505n c6505n = c10155i.f43480c;
                return C6505n.m11353h(c10157k2.f43490d, th);
            }
        }
        c10152f = new C10152f(c10155i2, abstractC3097c);
        C10152f c10152f22 = c10152f;
        Object obj3 = c10152f22.f43455r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10152f22.f43457t;
        if (i8 != 0) {
        }
        if (!(th instanceof CancellationException)) {
        }
    }
}
