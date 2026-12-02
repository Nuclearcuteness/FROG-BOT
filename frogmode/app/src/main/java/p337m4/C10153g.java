package p337m4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.LinkedHashMap;
import p009B0.C0307x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p281g4.C7486c;
import p281g4.C7494k;
import p293h7.InterfaceC7631D;
import p299i4.EnumC7783f;
import p333m0.AbstractC10102f;
import p363p4.C10615c;
import p363p4.C10617e;
import p380r4.C10781h;
import p380r4.C10786m;
import p380r4.C10789p;
import p412v4.AbstractC11539e;
import p412v4.ComponentCallbacks2C11545k;

/* renamed from: m4.g */
/* loaded from: classes.dex */
public final class C10153g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43458q;

    /* renamed from: r */
    public final /* synthetic */ C10155i f43459r;

    /* renamed from: s */
    public final /* synthetic */ C10781h f43460s;

    /* renamed from: t */
    public final /* synthetic */ Object f43461t;

    /* renamed from: u */
    public final /* synthetic */ C10786m f43462u;

    /* renamed from: v */
    public final /* synthetic */ C7486c f43463v;

    /* renamed from: w */
    public final /* synthetic */ C10615c f43464w;

    /* renamed from: x */
    public final /* synthetic */ C10157k f43465x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10153g(C10155i c10155i, C10781h c10781h, Object obj, C10786m c10786m, C7486c c7486c, C10615c c10615c, C10157k c10157k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43459r = c10155i;
        this.f43460s = c10781h;
        this.f43461t = obj;
        this.f43462u = c10786m;
        this.f43463v = c7486c;
        this.f43464w = c10615c;
        this.f43465x = c10157k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10153g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10153g(this.f43459r, this.f43460s, this.f43461t, this.f43462u, this.f43463v, this.f43464w, this.f43465x, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m16256b;
        C10617e c10617e;
        Bitmap bitmap;
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43458q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10155i c10155i = this.f43459r;
            C10781h c10781h = this.f43460s;
            Object obj2 = this.f43461t;
            C10786m c10786m = this.f43462u;
            C7486c c7486c = this.f43463v;
            this.f43458q = 1;
            m16256b = C10155i.m16256b(c10155i, c10781h, obj2, c10786m, c7486c, this);
            if (m16256b == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m16256b = obj;
        }
        C10147a c10147a = (C10147a) m16256b;
        ComponentCallbacks2C11545k componentCallbacks2C11545k = this.f43459r.f43479b;
        synchronized (componentCallbacks2C11545k) {
            try {
                C7494k c7494k = (C7494k) componentCallbacks2C11545k.f49140m.get();
                if (c7494k == null) {
                    componentCallbacks2C11545k.m18821b();
                } else if (componentCallbacks2C11545k.f49141n == null) {
                    Context context = c7494k.f30908a;
                    componentCallbacks2C11545k.f49141n = context;
                    context.registerComponentCallbacks(componentCallbacks2C11545k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0307x c0307x = this.f43459r.f43481d;
        C10615c c10615c = this.f43464w;
        if (this.f43460s.f45920p.f45853n && (c10617e = (C10617e) ((C7494k) c0307x.f990n).f30910c.getValue()) != null && c10615c != null) {
            Drawable drawable = c10147a.f43409a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(c10147a.f43410b));
                String str = c10147a.f43412d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                c10617e.f45290a.mo11345z(new C10615c(c10615c.f45286m, AbstractC10102f.m16036D0(c10615c.f45287n)), bitmap, AbstractC10102f.m16036D0(linkedHashMap));
                z8 = true;
                Drawable drawable2 = c10147a.f43409a;
                C10781h c10781h2 = this.f43460s;
                EnumC7783f enumC7783f = c10147a.f43411c;
                C10615c c10615c2 = !z8 ? this.f43464w : null;
                String str2 = c10147a.f43412d;
                boolean z9 = c10147a.f43410b;
                C10157k c10157k = this.f43465x;
                Bitmap.Config[] configArr = AbstractC11539e.f49124a;
                return new C10789p(drawable2, c10781h2, enumC7783f, c10615c2, str2, z9, c10157k == null && c10157k.f43493g);
            }
        }
        z8 = false;
        Drawable drawable22 = c10147a.f43409a;
        C10781h c10781h22 = this.f43460s;
        EnumC7783f enumC7783f2 = c10147a.f43411c;
        if (!z8) {
        }
        String str22 = c10147a.f43412d;
        boolean z92 = c10147a.f43410b;
        C10157k c10157k2 = this.f43465x;
        Bitmap.Config[] configArr2 = AbstractC11539e.f49124a;
        return new C10789p(drawable22, c10781h22, enumC7783f2, c10615c2, str22, z92, c10157k2 == null && c10157k2.f43493g);
    }
}
