package p009B0;

import android.R;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p016B7.ThreadFactoryC0386b;
import p019C1.C0434d;
import p020C2.C0444d;
import p021C3.InterfaceC0452d;
import p025C7.C0471c;
import p028D1.C0539k;
import p035E.C0666X;
import p035E.InterfaceC0695n;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.EnumC0909h;
import p042E7.C0932e;
import p043F.AbstractC0954J;
import p043F.C0947C;
import p043F.C0973l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p055G2.AbstractC1226k;
import p062H0.C1351G;
import p070I0.C1660z;
import p071I1.C1713x;
import p091K4.C2363b;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p100L4.C2792A;
import p101L5.C2967i;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p129P.AbstractC3488b;
import p150R4.C3840V2;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p207Y0.C5715f;
import p207Y0.C5719j;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p247c4.C6502k;
import p247c4.C6505n;
import p281g4.C7486c;
import p281g4.C7494k;
import p299i4.EnumC7783f;
import p304j$.util.concurrent.ConcurrentHashMap;
import p310j4.C8932b;
import p310j4.C8933c;
import p310j4.C8936f;
import p310j4.C8937g;
import p316k1.AbstractC8970b;
import p322k7.InterfaceC9517h;
import p333m0.AbstractC10102f;
import p335m2.RunnableC10124e;
import p337m4.C10157k;
import p346n4.InterfaceC10293b;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.InterfaceC10545u;
import p363p4.C10615c;
import p363p4.C10616d;
import p363p4.C10617e;
import p369q1.InterfaceC10676a;
import p380r4.C10781h;
import p380r4.C10786m;
import p380r4.C10787n;
import p380r4.C10789p;
import p384s.AbstractC10815F;
import p384s.C10812C;
import p384s.C10833m;
import p384s.C10846z;
import p389s4.C10879a;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p394t1.C10964r;
import p399u.AbstractC11181e0;
import p399u.C11164S;
import p401u1.C11212g;
import p401u1.C11213h;
import p401u1.C11214i;
import p407v.AbstractC11393r;
import p407v.C11329D;
import p407v.InterfaceC11327C;
import p407v.InterfaceC11336G0;
import p407v.InterfaceC11395s;
import p412v4.AbstractC11537c;
import p412v4.AbstractC11539e;
import p415w.EnumC11677k0;
import p431x7.C11932u;
import p442z0.AbstractC12295c;
import p443z1.InterfaceC12339i;
import p449z7.C12478L;

/* renamed from: B0.x */
/* loaded from: classes.dex */
public class C0307x implements InterfaceC12339i, InterfaceC0452d, InterfaceC0695n, InterfaceC10676a, InterfaceC11395s, InterfaceC11336G0 {

    /* renamed from: m */
    public final /* synthetic */ int f989m;

    /* renamed from: n */
    public Object f990n;

    public /* synthetic */ C0307x(int i8, Object obj) {
        this.f989m = i8;
        this.f990n = obj;
    }

    /* renamed from: F */
    public static C10789p m710F(C10157k c10157k, C10781h c10781h, C10615c c10615c, C10616d c10616d) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c10781h.f45905a.getResources(), c10616d.f45288a);
        EnumC7783f enumC7783f = EnumC7783f.f31899m;
        Map map = c10616d.f45289b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = AbstractC11539e.f49124a;
        return new C10789p(bitmapDrawable, c10781h, enumC7783f, c10615c, str, booleanValue, c10157k != null && c10157k.f43493g);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f990n).mo711B(abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    /* renamed from: C */
    public void mo712C() {
        View view = (View) this.f990n;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: D */
    public void m713D(float f8, float f9, float f10, float f11) {
        C6491A c6491a = (C6491A) this.f990n;
        InterfaceC10545u m11306w = c6491a.m11306w();
        long m16043J = AbstractC10102f.m16043J(C10336f.m16555e(c6491a.m11270B()) - (f10 + f8), C10336f.m16552b(c6491a.m11270B()) - (f11 + f9));
        if (C10336f.m16555e(m16043J) < 0.0f || C10336f.m16552b(m16043J) < 0.0f) {
            AbstractC6569A.m11646Y("Width and height must be greater than or equal to zero");
            throw null;
        }
        c6491a.m11287X(m16043J);
        m11306w.mo17008j(f8, f9);
    }

    /* renamed from: E */
    public C10615c m714E(C10781h c10781h, Object obj, C10786m c10786m, C7486c c7486c) {
        String str;
        Map map;
        C10615c c10615c = c10781h.f45908d;
        if (c10615c != null) {
            return c10615c;
        }
        List list = ((C7494k) this.f990n).f30915h.f30881c;
        int size = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                str = null;
                break;
            }
            C0911j c0911j = (C0911j) list.get(i8);
            InterfaceC10293b interfaceC10293b = (InterfaceC10293b) c0911j.f3268m;
            if (((Class) c0911j.f3269n).isAssignableFrom(obj.getClass())) {
                AbstractC5444k.m9026f(interfaceC10293b, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                str = interfaceC10293b.mo16420a(obj, c10786m);
                if (str != null) {
                    break;
                }
            }
            i8++;
        }
        if (str == null) {
            return null;
        }
        Map map2 = c10781h.f45930z.f45950m;
        if (map2.isEmpty()) {
            map = C1119A.f3913m;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                ((C10787n) ((Map.Entry) it.next()).getValue()).getClass();
            }
            map = linkedHashMap;
        }
        List list2 = c10781h.f45912h;
        if (list2.isEmpty() && map.isEmpty()) {
            return new C10615c(str);
        }
        LinkedHashMap m2235n0 = AbstractC1125G.m2235n0(map);
        List list3 = list2;
        if (!list3.isEmpty()) {
            int size2 = list3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ((C3840V2) list2.get(i9)).getClass();
                m2235n0.put("coil#transformation_" + i9, "trim-transparent-edges:v1");
            }
            m2235n0.put("coil#transformation_size", c10786m.f45936d.toString());
        }
        return new C10615c(str, m2235n0);
    }

    /* renamed from: G */
    public void m715G() {
        ((C1713x) this.f990n).f6095q.m3625P();
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f990n).mo716H(j8, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    /* renamed from: I */
    public boolean mo717I(int i8, int i9, Bundle bundle) {
        return false;
    }

    /* renamed from: J */
    public C0287d m718J(C2770w c2770w, C1660z c1660z) {
        boolean m707a;
        long j8;
        long m3582I;
        C10833m c10833m = new C10833m(((ArrayList) c2770w.m5061u()).size());
        ArrayList arrayList = (ArrayList) c2770w.m5061u();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0308y c0308y = (C0308y) arrayList.get(i8);
            long m751d = c0308y.m751d();
            C10833m c10833m2 = (C10833m) this.f990n;
            C0306w c0306w = (C0306w) c10833m2.m17393d(m751d);
            if (c0306w == null) {
                j8 = c0308y.m758k();
                m3582I = c0308y.m753f();
                m707a = false;
            } else {
                long m709c = c0306w.m709c();
                m707a = c0306w.m707a();
                j8 = m709c;
                m3582I = c1660z.m3582I(c0306w.m708b());
            }
            c10833m.m17396g(c0308y.m751d(), new C0305v(c0308y.m751d(), c0308y.m758k(), c0308y.m753f(), c0308y.m749b(), c0308y.m755h(), j8, m3582I, m707a, c0308y.m757j(), c0308y.m750c(), c0308y.m756i(), c0308y.m752e()));
            if (c0308y.m749b()) {
                c10833m2.m17396g(c0308y.m751d(), new C0306w(c0308y.m758k(), c0308y.m754g(), c0308y.m749b()));
            } else {
                c10833m2.m17397h(c0308y.m751d());
            }
        }
        return new C0287d(c10833m, c2770w);
    }

    /* renamed from: K */
    public boolean m719K(Object obj, Object obj2) {
        C10846z c10846z = (C10846z) this.f990n;
        Object m17466e = c10846z.m17466e(obj);
        if (m17466e == null) {
            return false;
        }
        if (!(m17466e instanceof C10812C)) {
            if (!m17466e.equals(obj2)) {
                return false;
            }
            c10846z.m17468g(obj);
            return true;
        }
        C10812C c10812c = (C10812C) m17466e;
        boolean m17360j = c10812c.m17360j(obj2);
        if (m17360j && c10812c.m17357g()) {
            c10846z.m17468g(obj);
        }
        return m17360j;
    }

    /* renamed from: L */
    public void m720L(Object obj) {
        boolean z8;
        C10846z c10846z = (C10846z) this.f990n;
        long[] jArr = c10846z.f46118a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j8) < 128) {
                        int i11 = (i8 << 3) + i10;
                        Object obj2 = c10846z.f46119b[i11];
                        Object obj3 = c10846z.f46120c[i11];
                        if (obj3 instanceof C10812C) {
                            AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>");
                            C10812C c10812c = (C10812C) obj3;
                            c10812c.m17360j(obj);
                            z8 = c10812c.m17357g();
                        } else {
                            z8 = obj3 == obj;
                        }
                        if (z8) {
                            c10846z.m17469h(i11);
                        }
                    }
                    j8 >>= 8;
                }
                if (i9 != 8) {
                    return;
                }
            }
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* renamed from: M */
    public void m721M(float f8, long j8) {
        InterfaceC10545u m11306w = ((C6491A) this.f990n).m11306w();
        m11306w.mo17008j(C10333c.m16533f(j8), C10333c.m16534g(j8));
        m11306w.mo17005g(f8);
        m11306w.mo17008j(-C10333c.m16533f(j8), -C10333c.m16534g(j8));
    }

    /* renamed from: N */
    public void m722N(float f8, float f9, long j8) {
        InterfaceC10545u m11306w = ((C6491A) this.f990n).m11306w();
        m11306w.mo17008j(C10333c.m16533f(j8), C10333c.m16534g(j8));
        m11306w.mo17003e(f8, f9);
        m11306w.mo17008j(-C10333c.m16533f(j8), -C10333c.m16534g(j8));
    }

    /* renamed from: O */
    public void mo723O() {
        View view;
        View view2 = (View) this.f990n;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new RunnableC10124e(4, view));
    }

    /* renamed from: P */
    public void m724P(float f8, float f9) {
        ((C6491A) this.f990n).m11306w().mo17008j(f8, f9);
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: a */
    public int mo725a() {
        return ((AbstractC0954J) this.f990n).mo2052l();
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public boolean mo726b() {
        ((C6502k) this.f990n).getClass();
        return false;
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: c */
    public void mo727c(int i8, int i9) {
        AbstractC0954J abstractC0954J = (AbstractC0954J) this.f990n;
        C0932e c0932e = abstractC0954J.f3444c;
        ((C5130d0) c0932e.f3311c).m8390g(i8);
        ((C0666X) c0932e.f3314f).m1536a(i8);
        ((C5128c0) c0932e.f3312d).m8387g(i9 / abstractC0954J.m2054n());
        c0932e.f3313e = null;
        C1351G c1351g = (C1351G) abstractC0954J.f3465x.getValue();
        if (c1351g != null) {
            c1351g.m2871k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p369q1.InterfaceC10676a
    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f990n;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                AbstractC1226k.m2567l((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // p443z1.InterfaceC12339i
    /* renamed from: d */
    public Object mo728d(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        return ((InterfaceC12339i) this.f990n).mo728d(new C0434d(interfaceC5044e, null), interfaceC2717d);
    }

    @Override // p021C3.InterfaceC0452d
    /* renamed from: e */
    public void mo34e(int i8, Serializable serializable) {
        String str;
        switch (i8) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i8 == 6 || i8 == 7 || i8 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f990n).setResultCode(i8);
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: f */
    public int mo729f() {
        return ((AbstractC0954J) this.f990n).f3446e;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0695n
    /* renamed from: g */
    public int mo730g() {
        return ((C0973l) AbstractC1147p.m2307S0(((AbstractC0954J) this.f990n).m2051k().f3398a)).f3527a;
    }

    @Override // p407v.InterfaceC11395s
    public InterfaceC11327C get(int i8) {
        switch (this.f989m) {
            case 26:
                return (C11329D) this.f990n;
            default:
                return (InterfaceC11327C) this.f990n;
        }
    }

    @Override // p443z1.InterfaceC12339i
    public InterfaceC9517h getData() {
        return ((InterfaceC12339i) this.f990n).getData();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0695n
    /* renamed from: h */
    public float mo731h(int i8) {
        Object obj;
        AbstractC0954J abstractC0954J = (AbstractC0954J) this.f990n;
        ?? r12 = abstractC0954J.m2051k().f3398a;
        int size = r12.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = r12.get(i9);
            if (((C0973l) obj).f3527a == i8) {
                break;
            }
            i9++;
        }
        if (((C0973l) obj) != null) {
            return r4.f3539m;
        }
        return ((i8 - abstractC0954J.m2050j()) * (((C0947C) abstractC0954J.f3456o.getValue()).f3400c + abstractC0954J.m2053m())) - (((C5128c0) abstractC0954J.f3444c.f3312d).m8386f() * abstractC0954J.m2054n());
    }

    @Override // p021C3.InterfaceC0452d
    /* renamed from: i */
    public void mo35i() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p369q1.InterfaceC10676a
    /* renamed from: j */
    public Cursor mo732j(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f990n;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e3) {
            Log.w("FontsProvider", "Unable to query the content provider", e3);
            return null;
        }
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: k */
    public int mo733k() {
        return ((AbstractC0954J) this.f990n).f3445d;
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: l */
    public Object mo734l(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object mo961c = ((AbstractC0954J) this.f990n).mo961c(EnumC11677k0.f49443m, interfaceC5044e, interfaceC2717d);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }

    /* renamed from: m */
    public void m735m(Object obj, Object obj2) {
        C10846z c10846z = (C10846z) this.f990n;
        int m17465d = c10846z.m17465d(obj);
        boolean z8 = m17465d < 0;
        Object obj3 = z8 ? null : c10846z.f46120c[m17465d];
        if (obj3 != null) {
            if (obj3 instanceof C10812C) {
                ((C10812C) obj3).m17351a(obj2);
            } else if (obj3 != obj2) {
                C10812C c10812c = new C10812C();
                c10812c.m17351a(obj3);
                c10812c.m17351a(obj2);
                obj2 = c10812c;
            }
            obj2 = obj3;
        }
        if (!z8) {
            c10846z.f46120c[m17465d] = obj2;
            return;
        }
        int i8 = ~m17465d;
        c10846z.f46119b[i8] = obj;
        c10846z.f46120c[i8] = obj2;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f990n).mo736n(j8, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    /* renamed from: q */
    public void m738q() {
        ((SharedPreferences) this.f990n.getValue()).edit().remove("mkissa_client_build").apply();
    }

    /* renamed from: r */
    public void m739r(float f8, float f9, float f10, float f11, int i8) {
        ((C6491A) this.f990n).m11306w().mo17007i(f8, f9, f10, f11, i8);
    }

    /* renamed from: s */
    public C8937g m740s() {
        C8933c m14898e;
        C0471c c0471c = (C0471c) this.f990n;
        C8936f c8936f = (C8936f) c0471c.f1652d;
        synchronized (c8936f) {
            c0471c.m1181c(true);
            m14898e = c8936f.m14898e(((C8932b) c0471c.f1651c).f37430a);
        }
        if (m14898e != null) {
            return new C8937g(m14898e, 0);
        }
        return null;
    }

    /* renamed from: t */
    public synchronized void m741t(C12478L c12478l) {
        AbstractC5444k.m9028h(c12478l, "route");
        ((LinkedHashSet) this.f990n).remove(c12478l);
    }

    /* renamed from: u */
    public C11212g mo742u(int i8) {
        return null;
    }

    /* renamed from: v */
    public C11212g mo743v() {
        return null;
    }

    /* renamed from: w */
    public Object m744w(SerialDescriptor serialDescriptor, C11932u c11932u) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        Map map = (Map) ((ConcurrentHashMap) this.f990n).get(serialDescriptor);
        Object obj = map != null ? map.get(c11932u) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r7 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010c, code lost:
    
        if (r0 != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0113, code lost:
    
        if (r7 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f8, code lost:
    
        if (java.lang.Math.abs(r10 - r1) <= 1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0104, code lost:
    
        if (java.lang.Math.abs(r2 - r5) > r9) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011a A[RETURN] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C10616d m745x(C10781h c10781h, C10615c c10615c, C10886h c10886h, EnumC10885g enumC10885g) {
        C10616d c10616d;
        boolean equals;
        if (c10781h.f45920p.f45852m) {
            C10617e c10617e = (C10617e) ((C7494k) this.f990n).f30910c.getValue();
            if (c10617e != null) {
                c10616d = c10617e.f45290a.mo11334c(c10615c);
                if (c10616d == null) {
                    c10616d = c10617e.f45291b.mo2033c(c10615c);
                }
            } else {
                c10616d = null;
            }
            if (c10616d != null) {
                Bitmap bitmap = c10616d.f45288a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (!AbstractC8970b.m15007H(config) || c10781h.f45917m) {
                    Object obj = c10616d.f45289b.get("coil#is_sampled");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                    if (!AbstractC5444k.m9023c(c10886h, C10886h.f46292c)) {
                        String str = (String) c10615c.f45287n.get("coil#transformation_size");
                        if (str != null) {
                            equals = str.equals(c10886h.toString());
                            if (equals) {
                                return c10616d;
                            }
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            AbstractC10102f abstractC10102f = c10886h.f46293a;
                            int i8 = abstractC10102f instanceof C10879a ? ((C10879a) abstractC10102f).f46281j : Integer.MAX_VALUE;
                            AbstractC10102f abstractC10102f2 = c10886h.f46294b;
                            int i9 = abstractC10102f2 instanceof C10879a ? ((C10879a) abstractC10102f2).f46281j : Integer.MAX_VALUE;
                            double m6410u = AbstractC3488b.m6410u(width, height, i8, i9, enumC10885g);
                            boolean m18812a = AbstractC11537c.m18812a(c10781h);
                            if (m18812a) {
                                double d8 = m6410u > 1.0d ? 1.0d : m6410u;
                                if (Math.abs(i8 - (width * d8)) > 1.0d && Math.abs(i9 - (d8 * height)) > 1.0d) {
                                }
                                equals = true;
                                if (equals) {
                                }
                            } else {
                                int i10 = (i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE) ? 1 : 1;
                                if (i9 != Integer.MIN_VALUE) {
                                    if (i9 != Integer.MAX_VALUE) {
                                    }
                                }
                                equals = true;
                                if (equals) {
                                }
                            }
                            if (m6410u != 1.0d) {
                            }
                            if (m6410u > 1.0d) {
                            }
                            equals = true;
                            if (equals) {
                            }
                        }
                    }
                }
                equals = false;
                if (equals) {
                }
            }
        }
        return null;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f990n).mo746y(abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    /* renamed from: z */
    public InterfaceC5113U0 m747z() {
        C0539k m1335a = C0539k.m1335a();
        if (m1335a.m1337b() == 1) {
            return new C5719j(true);
        }
        C5136g0 m8564S = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        m1335a.m1341g(new C5715f(m8564S, this));
        return m8564S;
    }

    public /* synthetic */ C0307x(int i8, boolean z8) {
        this.f989m = i8;
    }

    public C0307x(InterfaceC6447b interfaceC6447b) {
        this.f989m = 23;
        this.f990n = new C11164S(AbstractC11181e0.f47561a, interfaceC6447b);
    }

    public C0307x(C7494k c7494k, C6505n c6505n) {
        this.f989m = 18;
        this.f990n = c7494k;
    }

    public C0307x(Context context) {
        this.f989m = 7;
        this.f990n = AbstractC12295c.m19506A(EnumC0909h.f3264m, new C2363b(context, 0));
    }

    public C0307x(View view) {
        this.f989m = 22;
        if (Build.VERSION.SDK_INT >= 30) {
            C10964r c10964r = new C10964r(21, view);
            c10964r.f46597o = view;
            this.f990n = c10964r;
            return;
        }
        this.f990n = new C0307x(21, view);
    }

    public C0307x(C6208c0 c6208c0, InterfaceC6204a0 interfaceC6204a0, AbstractC2997b abstractC2997b) {
        this.f989m = 14;
        AbstractC5444k.m9028h(c6208c0, "store");
        AbstractC5444k.m9028h(abstractC2997b, "defaultCreationExtras");
        this.f990n = new C6491A(c6208c0, interfaceC6204a0, abstractC2997b);
    }

    public C0307x(int i8) {
        Object c2967i;
        this.f989m = i8;
        switch (i8) {
            case 4:
                this.f990n = new LinkedHashSet();
                break;
            case 8:
                this.f990n = AbstractC10102f.m16049P(Looper.getMainLooper());
                break;
            case 9:
                if (Build.VERSION.SDK_INT >= 28) {
                    c2967i = new C2792A(15);
                } else {
                    c2967i = new C2967i(29);
                }
                this.f990n = c2967i;
                break;
            case 10:
                this.f990n = new SparseArray(10);
                break;
            case 11:
                long[] jArr = AbstractC10815F.f46021a;
                this.f990n = new C10846z();
                break;
            case 25:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.f990n = new C11214i(this);
                    break;
                } else {
                    this.f990n = new C11213h(this);
                    break;
                }
            case 29:
                this.f990n = new ConcurrentHashMap(16);
                break;
            default:
                this.f990n = new C10833m((Object) null);
                break;
        }
    }

    public C0307x(ThreadFactoryC0386b threadFactoryC0386b) {
        this.f989m = 3;
        this.f990n = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC0386b);
    }

    public C0307x(Context context, Uri uri) {
        this.f989m = 19;
        this.f990n = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public C0307x(float f8, float f9, AbstractC11393r abstractC11393r) {
        InterfaceC11395s c0307x;
        this.f989m = 28;
        if (abstractC11393r != null) {
            c0307x = new C0444d(f8, f9, abstractC11393r);
        } else {
            c0307x = new C0307x(f8, f9);
        }
        this.f990n = new C6502k(c0307x);
    }

    public C0307x(float f8, float f9) {
        this.f989m = 26;
        this.f990n = new C11329D(f8, f9, 0.01f);
    }

    /* renamed from: p */
    public void mo737p(int i8, C11212g c11212g, String str, Bundle bundle) {
    }
}
