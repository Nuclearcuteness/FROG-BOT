package p003A2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.StreamItem;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.Inflater;
import p003A2.C0064d0;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p009B0.C0307x;
import p011B2.C0320d;
import p015B6.C0374l;
import p029D2.C0562c;
import p033D6.InterfaceC0639a;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p072I2.C1726K;
import p091K4.AbstractC2209P5;
import p091K4.AbstractC2659w1;
import p091K4.C2617t1;
import p091K4.C2645v1;
import p091K4.C2687y1;
import p091K4.C2701z1;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.RunnableC3522m;
import p159S4.C4115U0;
import p172U1.C4672X;
import p172U1.C4676a0;
import p174U3.AbstractC4759u;
import p190W1.C5214b;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p208Y1.C5729j;
import p259d7.AbstractC6904o;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p270f2.RunnableC7125f0;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;
import p298i3.C7777a;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.concurrent.ConcurrentHashMap;
import p317k2.C8973b;
import p335m2.C10127h;
import p339m6.C10162B;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p341n.AbstractC10229a;
import p341n.C10233e;
import p345n3.C10291a;
import p349o.AbstractC10303E;
import p349o.MenuC10300B;
import p349o.MenuC10317m;
import p349o.MenuItemC10324t;
import p351o1.InterfaceMenuItemC10337a;
import p384s.C10817H;
import p384s.C10825e;
import p396t3.C11008B0;
import p396t3.C11074g;
import p396t3.C11094m1;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11115t1;
import p396t3.InterfaceC11071f;
import p396t3.RunnableC11065d;
import p397t5.InterfaceC11135b;
import p399u.AbstractC11165T;
import p399u.AbstractC11174b;
import p399u.C11163Q;
import p399u.C11164S;
import p403u3.AbstractServiceC11307z;
import p403u3.C11272S;
import p403u3.C11274U;
import p403u3.C11297p;
import p403u3.C11298q;
import p407v.AbstractC11393r;
import p411v3.AbstractC11491a0;
import p411v3.C11509j0;
import p411v3.C11512l;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11869z;
import p429x5.C11893c;
import p429x5.C11898h;
import p438y5.InterfaceC12267d;
import p442z0.AbstractC12295c;
import p447z5.InterfaceC12465c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;

/* renamed from: A2.d0 */
/* loaded from: classes3.dex */
public class C0064d0 implements InterfaceC7169m, InterfaceC11135b {

    /* renamed from: m */
    public final /* synthetic */ int f162m;

    /* renamed from: n */
    public Object f163n;

    /* renamed from: o */
    public Object f164o;

    /* renamed from: p */
    public Object f165p;

    /* renamed from: q */
    public Object f166q;

    public C0064d0(InterfaceC0639a interfaceC0639a, InterfaceC0639a interfaceC0639a2, C10127h c10127h, InterfaceC0639a interfaceC0639a3) {
        this.f162m = 12;
        this.f163n = interfaceC0639a;
        this.f164o = interfaceC0639a2;
        this.f165p = c10127h;
        this.f166q = interfaceC0639a3;
    }

    /* renamed from: G */
    public static void m193G(long j8, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j8) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            hashMap.remove(arrayList.get(i8));
        }
    }

    /* renamed from: H */
    private final /* synthetic */ void m194H() {
    }

    /* renamed from: I */
    private final /* synthetic */ void m195I() {
    }

    /* renamed from: A */
    public boolean m196A(C11114t0 c11114t0, C11112s1 c11112s1) {
        C11074g c11074g;
        synchronized (this.f163n) {
            c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
        }
        if (c11074g == null) {
            return false;
        }
        C11115t1 c11115t1 = c11074g.f47075d;
        c11115t1.getClass();
        c11112s1.getClass();
        return c11115t1.f47316a.contains(c11112s1);
    }

    /* renamed from: B */
    public boolean m197B(AbstractC10229a abstractC10229a, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f163n).onActionItemClicked(m215k(abstractC10229a), new MenuItemC10324t((Context) this.f164o, (InterfaceMenuItemC10337a) menuItem));
    }

    /* renamed from: C */
    public void mo198C() {
        C11298q c11298q = new C11298q(this, (AbstractServiceC11307z) this.f166q);
        this.f164o = c11298q;
        c11298q.onCreate();
    }

    /* renamed from: D */
    public boolean m199D(AbstractC10229a abstractC10229a, MenuC10317m menuC10317m) {
        C10233e m215k = m215k(abstractC10229a);
        C10817H c10817h = (C10817H) this.f166q;
        Menu menu = (Menu) c10817h.get(menuC10317m);
        if (menu == null) {
            menu = new MenuC10300B((Context) this.f164o, menuC10317m);
            c10817h.put(menuC10317m, menu);
        }
        return ((ActionMode.Callback) this.f163n).onCreateActionMode(m215k, menu);
    }

    /* renamed from: E */
    public void m200E(int i8, AbstractC11491a0 abstractC11491a0) {
        SparseArray sparseArray = (SparseArray) this.f164o;
        AbstractC3489c.m6425E("Exactly one SampleExporter can be added for each track type.", !AbstractC5617G.m9302k(sparseArray, i8));
        sparseArray.put(i8, abstractC11491a0);
    }

    /* renamed from: F */
    public void m201F(C11114t0 c11114t0) {
        synchronized (this.f163n) {
            try {
                C11074g c11074g = (C11074g) ((C10825e) this.f165p).remove(c11114t0);
                if (c11074g == null) {
                    return;
                }
                ((C10825e) this.f164o).remove(c11074g.f47072a);
                c11074g.f47073b.mo7301a();
                C11008B0 c11008b0 = (C11008B0) ((WeakReference) this.f166q).get();
                if (c11008b0 == null || c11008b0.m18003k()) {
                    return;
                }
                AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC11065d(c11008b0, c11114t0, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: J */
    public C8973b m202J(List list) {
        C8973b c8973b;
        ArrayList m208d = m208d(list);
        if (m208d.size() < 2) {
            return (C8973b) AbstractC8367u.m13986o(m208d, null);
        }
        Collections.sort(m208d, new C0562c(16));
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        int i9 = ((C8973b) m208d.get(0)).f37565c;
        int i10 = 0;
        while (true) {
            if (i10 >= m208d.size()) {
                break;
            }
            C8973b c8973b2 = (C8973b) m208d.get(i10);
            if (i9 == c8973b2.f37565c) {
                arrayList.add(new Pair(c8973b2.f37564b, Integer.valueOf(c8973b2.f37566d)));
                i10++;
            } else if (arrayList.size() == 1) {
                return (C8973b) m208d.get(0);
            }
        }
        HashMap hashMap = (HashMap) this.f165p;
        C8973b c8973b3 = (C8973b) hashMap.get(arrayList);
        if (c8973b3 != null) {
            return c8973b3;
        }
        List subList = m208d.subList(0, arrayList.size());
        int i11 = 0;
        for (int i12 = 0; i12 < subList.size(); i12++) {
            i11 += ((C8973b) subList.get(i12)).f37566d;
        }
        int nextInt = ((Random) this.f166q).nextInt(i11);
        int i13 = 0;
        while (true) {
            if (i8 >= subList.size()) {
                c8973b = (C8973b) AbstractC8367u.m13987p(subList);
                break;
            }
            c8973b = (C8973b) subList.get(i8);
            i13 += c8973b.f37566d;
            if (nextInt < i13) {
                break;
            }
            i8++;
        }
        hashMap.put(arrayList, c8973b);
        return c8973b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x001e, code lost:
    
        r6 = null;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StreamItem m203K(String str, String str2) {
        String str3;
        String m213i = m213i(str);
        List list = AbstractC2659w1.f9521a;
        C11862s c11862s = (C11862s) this.f164o;
        if (AbstractC2659w1.m4898i(m213i, c11862s) == null) {
            int i8 = 0;
            while (true) {
                int m12352a1 = AbstractC7049p.m12352a1(m213i, "window.location.href", i8, false, 4);
                if (m12352a1 < 0) {
                    break;
                }
                i8 = m12352a1 + 20;
                int i9 = i8;
                while (i9 < m213i.length() && AbstractC3487a.m6315U(m213i.charAt(i9))) {
                    i9++;
                }
                if (i9 < m213i.length() && m213i.charAt(i9) == '=') {
                    int i10 = i9 + 1;
                    Character valueOf = (i10 < 0 || i10 >= m213i.length()) ? null : Character.valueOf(m213i.charAt(i10));
                    if (valueOf == null || valueOf.charValue() != '=') {
                        while (i10 < m213i.length() && AbstractC3487a.m6315U(m213i.charAt(i10))) {
                            i10++;
                        }
                        Character valueOf2 = (i10 < 0 || i10 >= m213i.length()) ? null : Character.valueOf(m213i.charAt(i10));
                        if (valueOf2 == null) {
                            continue;
                        } else {
                            char charValue = valueOf2.charValue();
                            if (charValue != '\'' && charValue != '\"') {
                                valueOf2 = null;
                            }
                            if (valueOf2 == null) {
                                continue;
                            } else {
                                int i11 = i10 + 1;
                                int m12351Z0 = AbstractC7049p.m12351Z0(m213i, valueOf2.charValue(), i11, 4);
                                if (m12351Z0 < 0) {
                                    break;
                                }
                                str3 = m213i.substring(i11, m12351Z0);
                                AbstractC5444k.m9027g(str3, "substring(...)");
                                if (!AbstractC7056w.m12391I0(str3, "https://", false)) {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (str3 != null) {
                m213i = m213i(str3);
            }
            return null;
        }
        C11869z m4898i = AbstractC2659w1.m4898i(m213i, c11862s);
        if (m4898i != null) {
            String m4896g = AbstractC2659w1.m4896g("source", m4898i);
            String str4 = (m4896g == null || !AbstractC7056w.m12391I0(m4896g, "http", false)) ? null : m4896g;
            if (str4 != null) {
                return new StreamItem(str4, "hls", "VOE", str2, null, false, null, null, null, null, false, 0L, null, null, 16128, null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0045  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StreamItem m204L(String str, String str2) {
        int m12352a1;
        int i8;
        int m12351Z0;
        String str3;
        String m213i = m213i(str);
        List list = AbstractC2659w1.f9521a;
        int m12352a12 = AbstractC7049p.m12352a1(m213i, "og:video\"", 0, false, 6);
        if (m12352a12 >= 0 && (m12352a1 = AbstractC7049p.m12352a1(m213i, "content=\"", m12352a12, false, 4)) >= 0 && (m12351Z0 = AbstractC7049p.m12351Z0(m213i, '\"', (i8 = m12352a1 + 9), 4)) > i8) {
            String substring = m213i.substring(i8, m12351Z0);
            AbstractC5444k.m9027g(substring, "substring(...)");
            if (AbstractC7056w.m12391I0(substring, "http", false) && !AbstractC7056w.m12383A0(substring, "/novideo.mp4", false)) {
                str3 = substring;
                if (str3 != null) {
                    return null;
                }
                return new StreamItem(str3, "mp4", "YourUpload", str2, "https://www.yourupload.com/", false, null, null, null, AbstractC10303E.m16471y("Referer", "https://www.yourupload.com/"), false, 0L, null, null, 15616, null);
            }
        }
        str3 = null;
        if (str3 != null) {
        }
    }

    /* renamed from: a */
    public void m205a(Object obj, C11114t0 c11114t0, C11115t1 c11115t1, C4676a0 c4676a0) {
        synchronized (this.f163n) {
            try {
                C11114t0 m219o = m219o(obj);
                if (m219o == null) {
                    ((C10825e) this.f164o).put(obj, c11114t0);
                    ((C10825e) this.f165p).put(c11114t0, new C11074g(obj, new C4115U0(), c11115t1, c4676a0));
                } else {
                    C11074g c11074g = (C11074g) ((C10825e) this.f165p).get(m219o);
                    AbstractC3489c.m6427G(c11074g);
                    c11074g.f47075d = c11115t1;
                    c11074g.f47076e = c4676a0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m206b(C11114t0 c11114t0, int i8, InterfaceC11071f interfaceC11071f) {
        synchronized (this.f163n) {
            try {
                C11074g c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
                if (c11074g != null) {
                    C4676a0 c4676a0 = c11074g.f47078g;
                    c4676a0.getClass();
                    C0320d c0320d = new C0320d(5);
                    c0320d.m813b(c4676a0.f18287a);
                    c0320d.m812a(i8);
                    c11074g.f47078g = new C4676a0(c0320d.m815d());
                    c11074g.f47074c.add(interfaceC11071f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public /* synthetic */ void mo207c() {
        int i8 = this.f162m;
    }

    /* renamed from: d */
    public ArrayList m208d(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.f163n;
        m193G(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.f164o;
        m193G(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            C8973b c8973b = (C8973b) list.get(i8);
            if (!hashMap.containsKey(c8973b.f37564b) && !hashMap2.containsKey(Integer.valueOf(c8973b.f37565c))) {
                arrayList.add(c8973b);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc A[EDGE_INSN: B:30:0x00bc->B:31:0x00bc BREAK  A[LOOP:1: B:15:0x0081->B:41:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[LOOP:1: B:15:0x0081->B:41:?, LOOP_END, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11869z m209e(String str, C0911j... c0911jArr) {
        Object obj;
        String str2;
        AbstractC11857n abstractC11857n;
        String str3 = "https://animeav1.com/" + str + "/__data.json";
        AbstractC5444k.m9028h(str3, "<this>");
        C12504y c12504y = new C12504y();
        C11869z c11869z = null;
        c12504y.m19782i(null, str3);
        C12504y m19791f = c12504y.m19777d().m19791f();
        for (C0911j c0911j : c0911jArr) {
            m19791f.m19776c((String) c0911j.f3268m, (String) c0911j.f3269n);
        }
        String m213i = m213i(m19791f.m19777d().f52740i);
        List list = AbstractC2659w1.f9521a;
        AbstractC11857n m19040d = ((C11862s) this.f164o).m19040d(m213i);
        AbstractC5444k.m9028h(m19040d, "root");
        C11869z c11869z2 = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        AbstractC11857n abstractC11857n2 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("nodes") : null;
        C11849f c11849f = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (c11849f != null) {
            List list2 = c11849f.f50146m;
            ListIterator listIterator = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                AbstractC11857n abstractC11857n3 = (AbstractC11857n) obj;
                C11869z c11869z3 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
                if (c11869z3 != null && (abstractC11857n = (AbstractC11857n) c11869z3.get("type")) != null) {
                    AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                    if (abstractC11841E != null) {
                        str2 = AbstractC11858o.m19048e(abstractC11841E);
                        if (!AbstractC5444k.m9023c(str2, "data")) {
                            break;
                        }
                    }
                }
                str2 = null;
                if (!AbstractC5444k.m9023c(str2, "data")) {
                }
            }
            AbstractC11857n abstractC11857n4 = (AbstractC11857n) obj;
            if (abstractC11857n4 != null) {
                Object obj2 = ((C11869z) abstractC11857n4).get("data");
                C11849f c11849f2 = obj2 instanceof C11849f ? (C11849f) obj2 : null;
                if (c11849f2 != null) {
                    AbstractC11857n m4891b = AbstractC2659w1.m4891b(c11849f2, 0, 0);
                    if (m4891b instanceof C11869z) {
                        c11869z = (C11869z) m4891b;
                    }
                }
            }
        }
        if (c11869z != null) {
            return c11869z;
        }
        throw new IllegalStateException(("AnimeAV1 returned no page data for " + str).toString());
    }

    /* renamed from: f */
    public C2687y1 m210f(Media media) {
        C2687y1 c2687y1;
        Object m7903z;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f165p;
        C2687y1 c2687y12 = (C2687y1) concurrentHashMap.get(Integer.valueOf(media.getId()));
        if (c2687y12 != null) {
            return c2687y12;
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getRomaji(), media.getTitle().getEnglish(), media.getTitle().getUserPreferred()});
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2276j0, 10));
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            AbstractC0165m.m382E((String) obj, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12204q0(new C6900k(AbstractC1147p.m2292D0(m2295G0), new C0158f(9, this), C6908s.f27715u), C2701z1.f9649t), 3));
        if (m12199B0.isEmpty()) {
            throw new IllegalStateException("AnimeAV1 has no entry for this title");
        }
        Integer idMal = media.getIdMal();
        Iterator it = m12199B0.iterator();
        do {
            c2687y1 = null;
            if (!it.hasNext()) {
                break;
            }
            C2645v1 c2645v1 = (C2645v1) it.next();
            if (idMal == null) {
                if (!(m2295G0 instanceof Collection) || !m2295G0.isEmpty()) {
                    Iterator it2 = m2295G0.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String str = (String) it2.next();
                        List list = AbstractC2659w1.f9521a;
                        String str2 = c2645v1.f9489b;
                        AbstractC5444k.m9028h(str, "left");
                        if (!AbstractC5444k.m9023c(AbstractC2209P5.m4368j(str), AbstractC2209P5.m4368j(str2))) {
                        }
                    }
                }
            }
            try {
                List list2 = AbstractC2659w1.f9521a;
                m7903z = AbstractC2659w1.m4892c(m209e("media/" + c2645v1.f9488a, new C0911j[0]));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            C2617t1 c2617t1 = (C2617t1) m7903z;
            if (c2617t1 != null && (idMal == null || AbstractC5444k.m9023c(c2617t1.f9389a, idMal))) {
                c2687y1 = new C2687y1(c2645v1.f9488a, c2617t1.f9390b);
            }
        } while (c2687y1 == null);
        if (c2687y1 == null) {
            throw new IllegalStateException("AnimeAV1 has no confirmed match for this title");
        }
        concurrentHashMap.put(Integer.valueOf(media.getId()), c2687y1);
        return c2687y1;
    }

    /* renamed from: g */
    public void m211g(C11074g c11074g) {
        C11008B0 c11008b0 = (C11008B0) ((WeakReference) this.f166q).get();
        if (c11008b0 == null) {
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            final InterfaceC11071f interfaceC11071f = (InterfaceC11071f) c11074g.f47074c.poll();
            if (interfaceC11071f == null) {
                c11074g.f47077f = false;
                return;
            }
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            final C11074g c11074g2 = c11074g;
            AbstractC5617G.m9285b0(c11008b0.f46799l, new RunnableC7125f0(c11008b0, m219o(c11074g.f47072a), new Runnable() { // from class: t3.e
                @Override // java.lang.Runnable
                public final void run() {
                    C0064d0 c0064d0 = C0064d0.this;
                    c0064d0.getClass();
                    interfaceC11071f.run().mo11832c(new RunnableC3522m(c0064d0, atomicBoolean2, c11074g2, atomicBoolean), EnumC10198w.f43564m);
                }
            }));
            atomicBoolean2.set(false);
            c11074g = c11074g2;
        }
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        return new C11898h((Executor) ((InterfaceC0639a) this.f163n).get(), (InterfaceC12267d) ((InterfaceC0639a) this.f164o).get(), (C11893c) ((C10127h) this.f165p).get(), (InterfaceC12465c) ((InterfaceC0639a) this.f166q).get());
    }

    /* renamed from: h */
    public void m212h(final C11114t0 c11114t0) {
        synchronized (this.f163n) {
            try {
                C11074g c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
                if (c11074g == null) {
                    return;
                }
                final C4676a0 c4676a0 = c11074g.f47078g;
                c11074g.f47078g = C4676a0.f18285b;
                c11074g.f47074c.add(new InterfaceC11071f() { // from class: t3.c
                    @Override // p396t3.InterfaceC11071f
                    public final InterfaceFutureC10167G run() {
                        C11008B0 c11008b0 = (C11008B0) ((WeakReference) C0064d0.this.f166q).get();
                        if (c11008b0 != null) {
                            c11008b0.m18009r(c11114t0, c4676a0);
                        }
                        return C10162B.f43500n;
                    }
                });
                if (c11074g.f47077f) {
                    return;
                }
                c11074g.f47077f = true;
                m211g(c11074g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public String m213i(String str) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Referer", "https://animeav1.com/");
        C12476J m2010f = ((C12470D) this.f163n).m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                m2010f.close();
                return m19744m;
            }
            throw new IllegalStateException(("AnimeAV1 HTTP " + m2010f.f52603p + " for " + AbstractC7049p.m12376y1('?', str, str)).toString());
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public /* synthetic */ InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        int i10 = this.f162m;
        return AbstractC7166j.m12509c(this, bArr, i9);
    }

    /* renamed from: k */
    public C10233e m215k(AbstractC10229a abstractC10229a) {
        ArrayList arrayList = (ArrayList) this.f165p;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C10233e c10233e = (C10233e) arrayList.get(i8);
            if (c10233e != null && c10233e.f43635b == abstractC10229a) {
                return c10233e;
            }
        }
        C10233e c10233e2 = new C10233e((Context) this.f164o, abstractC10229a);
        arrayList.add(c10233e2);
        return c10233e2;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0210  */
    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        ArrayList arrayList;
        C5642y c5642y;
        C5214b c5214b;
        int i10;
        C5214b c5214b2;
        C5214b c5214b3;
        C8354n0 c8354n0;
        Rect rect;
        int i11 = 128;
        int i12 = 3;
        int i13 = 2;
        int i14 = 0;
        int i15 = 4;
        switch (this.f162m) {
            case 3:
                C5642y c5642y2 = (C5642y) this.f163n;
                c5642y2.m9406L(i8 + i9, bArr);
                c5642y2.m9408N(i8);
                if (((Inflater) this.f166q) == null) {
                    this.f166q = new Inflater();
                }
                Inflater inflater = (Inflater) this.f166q;
                String str = AbstractC5617G.f22445a;
                if (c5642y2.m9410a() > 0 && c5642y2.m9417k() == 120) {
                    C5642y c5642y3 = (C5642y) this.f164o;
                    if (AbstractC5617G.m9269N(c5642y2, c5642y3, inflater)) {
                        c5642y2.m9406L(c5642y3.f22537c, c5642y3.f22535a);
                    }
                }
                C7777a c7777a = (C7777a) this.f165p;
                c7777a.f31881d = 0;
                c7777a.f31882e = 0;
                c7777a.f31883f = 0;
                c7777a.f31884g = 0;
                c7777a.f31885h = 0;
                c7777a.f31886i = 0;
                C5642y c5642y4 = c7777a.f31878a;
                c5642y4.m9405K(0);
                c7777a.f31880c = false;
                ArrayList arrayList2 = new ArrayList();
                while (c5642y2.m9410a() >= i12) {
                    int i16 = c5642y2.f22537c;
                    int m9396B = c5642y2.m9396B();
                    int m9402H = c5642y2.m9402H();
                    int i17 = c5642y2.f22536b + m9402H;
                    if (i17 > i16) {
                        c5642y2.m9408N(i16);
                        arrayList = arrayList2;
                        c5214b2 = null;
                    } else {
                        int[] iArr = c7777a.f31879b;
                        if (m9396B != i11) {
                            switch (m9396B) {
                                case 20:
                                    if (m9402H % 5 == i13) {
                                        c5642y2.m9409O(i13);
                                        Arrays.fill(iArr, i14);
                                        int i18 = m9402H / 5;
                                        int i19 = 0;
                                        while (i19 < i18) {
                                            int m9396B2 = c5642y2.m9396B();
                                            double m9396B3 = c5642y2.m9396B();
                                            double m9396B4 = c5642y2.m9396B() - 128;
                                            int[] iArr2 = iArr;
                                            double m9396B5 = c5642y2.m9396B() - 128;
                                            iArr2[m9396B2] = (AbstractC5617G.m9298i((int) ((m9396B3 - (0.34414d * m9396B5)) - (m9396B4 * 0.71414d)), 0, 255) << 8) | (c5642y2.m9396B() << 24) | (AbstractC5617G.m9298i((int) ((1.402d * m9396B4) + m9396B3), 0, 255) << 16) | AbstractC5617G.m9298i((int) ((m9396B5 * 1.772d) + m9396B3), 0, 255);
                                            i19++;
                                            c5642y2 = c5642y2;
                                            arrayList2 = arrayList2;
                                            iArr = iArr2;
                                        }
                                        arrayList = arrayList2;
                                        c5642y = c5642y2;
                                        c7777a.f31880c = true;
                                        break;
                                    }
                                    arrayList = arrayList2;
                                    c5642y = c5642y2;
                                    break;
                                case 21:
                                    if (m9402H >= 4) {
                                        c5642y2.m9409O(i12);
                                        int i20 = m9402H - 4;
                                        if ((c5642y2.m9396B() & i11) != 0) {
                                            if (i20 >= 7) {
                                                int m9399E = c5642y2.m9399E();
                                                if (m9399E >= 4) {
                                                    c7777a.f31885h = c5642y2.m9402H();
                                                    c7777a.f31886i = c5642y2.m9402H();
                                                    c5642y4.m9405K(m9399E - 4);
                                                    i20 = m9402H - 11;
                                                }
                                                arrayList = arrayList2;
                                                c5642y = c5642y2;
                                                break;
                                            }
                                        }
                                        int i21 = c5642y4.f22536b;
                                        int i22 = c5642y4.f22537c;
                                        if (i21 < i22 && i20 > 0) {
                                            int min = Math.min(i20, i22 - i21);
                                            c5642y2.m9418l(c5642y4.f22535a, i21, min);
                                            c5642y4.m9408N(i21 + min);
                                        }
                                        arrayList = arrayList2;
                                        c5642y = c5642y2;
                                    }
                                    arrayList = arrayList2;
                                    c5642y = c5642y2;
                                case 22:
                                    if (m9402H >= 19) {
                                        c7777a.f31881d = c5642y2.m9402H();
                                        c7777a.f31882e = c5642y2.m9402H();
                                        c5642y2.m9409O(11);
                                        c7777a.f31883f = c5642y2.m9402H();
                                        c7777a.f31884g = c5642y2.m9402H();
                                    }
                                default:
                                    arrayList = arrayList2;
                                    c5642y = c5642y2;
                                    break;
                            }
                            i14 = 0;
                            c5214b = null;
                        } else {
                            arrayList = arrayList2;
                            c5642y = c5642y2;
                            if (c7777a.f31881d == 0 || c7777a.f31882e == 0 || c7777a.f31885h == 0 || c7777a.f31886i == 0 || (i10 = c5642y4.f22537c) == 0 || c5642y4.f22536b != i10 || !c7777a.f31880c) {
                                c5214b = null;
                            } else {
                                c5642y4.m9408N(0);
                                int i23 = c7777a.f31885h * c7777a.f31886i;
                                int[] iArr3 = new int[i23];
                                int i24 = 0;
                                while (i24 < i23) {
                                    int m9396B6 = c5642y4.m9396B();
                                    if (m9396B6 != 0) {
                                        iArr3[i24] = iArr[m9396B6];
                                        i24++;
                                    } else {
                                        int m9396B7 = c5642y4.m9396B();
                                        if (m9396B7 != 0) {
                                            int m9396B8 = ((m9396B7 & 64) == 0 ? m9396B7 & 63 : ((m9396B7 & 63) << 8) | c5642y4.m9396B()) + i24;
                                            Arrays.fill(iArr3, i24, m9396B8, (m9396B7 & 128) == 0 ? iArr[0] : iArr[c5642y4.m9396B()]);
                                            i24 = m9396B8;
                                        }
                                    }
                                }
                                Bitmap createBitmap = Bitmap.createBitmap(iArr3, c7777a.f31885h, c7777a.f31886i, Bitmap.Config.ARGB_8888);
                                float f8 = c7777a.f31883f;
                                float f9 = c7777a.f31881d;
                                float f10 = f8 / f9;
                                float f11 = c7777a.f31884g;
                                float f12 = c7777a.f31882e;
                                c5214b = new C5214b(null, null, null, createBitmap, f11 / f12, 0, 0, f10, 0, Integer.MIN_VALUE, -3.4028235E38f, c7777a.f31885h / f9, c7777a.f31886i / f12, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                            }
                            i14 = 0;
                            c7777a.f31881d = 0;
                            c7777a.f31882e = 0;
                            c7777a.f31883f = 0;
                            c7777a.f31884g = 0;
                            c7777a.f31885h = 0;
                            c7777a.f31886i = 0;
                            c5642y4.m9405K(0);
                            c7777a.f31880c = false;
                        }
                        c5642y2 = c5642y;
                        c5642y2.m9408N(i17);
                        c5214b2 = c5214b;
                    }
                    ArrayList arrayList3 = arrayList;
                    if (c5214b2 != null) {
                        arrayList3.add(c5214b2);
                    }
                    arrayList2 = arrayList3;
                    i11 = 128;
                    i12 = 3;
                    i13 = 2;
                }
                interfaceC5627j.accept(new C7157a(-9223372036854775807L, -9223372036854775807L, arrayList2));
                break;
            default:
                C5642y c5642y5 = (C5642y) this.f163n;
                c5642y5.m9406L(i8 + i9, bArr);
                c5642y5.m9408N(i8);
                if (((Inflater) this.f166q) == null) {
                    this.f166q = new Inflater();
                }
                Inflater inflater2 = (Inflater) this.f166q;
                String str2 = AbstractC5617G.f22445a;
                if (c5642y5.m9410a() > 0 && c5642y5.m9417k() == 120) {
                    C5642y c5642y6 = (C5642y) this.f164o;
                    if (AbstractC5617G.m9269N(c5642y5, c5642y6, inflater2)) {
                        c5642y5.m9406L(c5642y6.f22537c, c5642y6.f22535a);
                    }
                }
                C10291a c10291a = (C10291a) this.f165p;
                c10291a.f43945c = false;
                c10291a.f43949g = null;
                c10291a.f43950h = -1;
                c10291a.f43951i = -1;
                int m9410a = c5642y5.m9410a();
                if (m9410a >= 2 && c5642y5.m9402H() == m9410a) {
                    int[] iArr4 = c10291a.f43946d;
                    if (iArr4 != null && c10291a.f43944b) {
                        c5642y5.m9409O(c5642y5.m9402H() - 2);
                        int m9402H2 = c5642y5.m9402H();
                        while (c5642y5.f22536b < m9402H2 && c5642y5.m9410a() > 0) {
                            int m9396B9 = c5642y5.m9396B();
                            int[] iArr5 = c10291a.f43943a;
                            switch (m9396B9) {
                                case 3:
                                    if (c5642y5.m9410a() < 2) {
                                        break;
                                    } else {
                                        int m9396B10 = c5642y5.m9396B();
                                        int m9396B11 = c5642y5.m9396B();
                                        iArr5[3] = C10291a.m16417a(iArr4, m9396B10 >> 4);
                                        iArr5[2] = C10291a.m16417a(iArr4, m9396B10 & 15);
                                        iArr5[1] = C10291a.m16417a(iArr4, m9396B11 >> 4);
                                        iArr5[0] = C10291a.m16417a(iArr4, m9396B11 & 15);
                                        c10291a.f43945c = true;
                                        i15 = 4;
                                    }
                                case 4:
                                    if (c5642y5.m9410a() >= 2 && c10291a.f43945c) {
                                        int m9396B12 = c5642y5.m9396B();
                                        int m9396B13 = c5642y5.m9396B();
                                        iArr5[3] = C10291a.m16418c(iArr5[3], m9396B12 >> 4);
                                        iArr5[2] = C10291a.m16418c(iArr5[2], m9396B12 & 15);
                                        iArr5[1] = C10291a.m16418c(iArr5[1], m9396B13 >> 4);
                                        iArr5[0] = C10291a.m16418c(iArr5[0], m9396B13 & 15);
                                        i15 = 4;
                                    }
                                    break;
                                case 5:
                                    if (c5642y5.m9410a() < 6) {
                                        break;
                                    } else {
                                        int m9396B14 = c5642y5.m9396B();
                                        int m9396B15 = c5642y5.m9396B();
                                        int i25 = (m9396B14 << i15) | (m9396B15 >> 4);
                                        int m9396B16 = ((m9396B15 & 15) << 8) | c5642y5.m9396B();
                                        int m9396B17 = c5642y5.m9396B();
                                        int m9396B18 = c5642y5.m9396B();
                                        c10291a.f43949g = new Rect(i25, (m9396B17 << i15) | (m9396B18 >> 4), m9396B16 + 1, (((m9396B18 & 15) << 8) | c5642y5.m9396B()) + 1);
                                        i15 = 4;
                                    }
                                case 6:
                                    if (c5642y5.m9410a() < i15) {
                                        break;
                                    } else {
                                        c10291a.f43950h = c5642y5.m9402H();
                                        c10291a.f43951i = c5642y5.m9402H();
                                    }
                            }
                        }
                    }
                    if (c10291a.f43946d != null && c10291a.f43944b && c10291a.f43945c && (rect = c10291a.f43949g) != null && c10291a.f43950h != -1 && c10291a.f43951i != -1 && rect.width() >= 2 && c10291a.f43949g.height() >= 2) {
                        Rect rect2 = c10291a.f43949g;
                        int[] iArr6 = new int[rect2.height() * rect2.width()];
                        C1726K c1726k = new C1726K();
                        c5642y5.m9408N(c10291a.f43950h);
                        c1726k.m3783p(c5642y5);
                        c10291a.m16419b(c1726k, true, rect2, iArr6);
                        c5642y5.m9408N(c10291a.f43951i);
                        c1726k.m3783p(c5642y5);
                        c10291a.m16419b(c1726k, false, rect2, iArr6);
                        c5214b3 = new C5214b(null, null, null, Bitmap.createBitmap(iArr6, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / c10291a.f43948f, 0, 0, rect2.left / c10291a.f43947e, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / c10291a.f43947e, rect2.height() / c10291a.f43948f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                        if (c5214b3 == null) {
                            c8354n0 = AbstractC8318Q.m13924t(c5214b3);
                        } else {
                            C8316O c8316o = AbstractC8318Q.f35904n;
                            c8354n0 = C8354n0.f35980q;
                        }
                        interfaceC5627j.accept(new C7157a(-9223372036854775807L, 5000000L, c8354n0));
                        break;
                    }
                }
                c5214b3 = null;
                if (c5214b3 == null) {
                }
                interfaceC5627j.accept(new C7157a(-9223372036854775807L, 5000000L, c8354n0));
                break;
        }
    }

    /* renamed from: m */
    public C4676a0 m217m(C11114t0 c11114t0) {
        synchronized (this.f163n) {
            try {
                C11074g c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
                if (c11074g == null) {
                    return null;
                }
                return c11074g.f47076e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: n */
    public AbstractC8318Q m218n() {
        AbstractC8318Q m13922p;
        synchronized (this.f163n) {
            m13922p = AbstractC8318Q.m13922p(((C10825e) this.f164o).values());
        }
        return m13922p;
    }

    /* renamed from: o */
    public C11114t0 m219o(Object obj) {
        C11114t0 c11114t0;
        synchronized (this.f163n) {
            c11114t0 = (C11114t0) ((C10825e) this.f164o).get(obj);
        }
        return c11114t0;
    }

    /* renamed from: p */
    public C11274U mo220p() {
        C11297p c11297p = ((AbstractServiceC11307z) this.f166q).f48024r;
        if (c11297p != null) {
            return c11297p.f47992d;
        }
        throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
    }

    /* renamed from: q */
    public C4672X m221q(C11114t0 c11114t0) {
        synchronized (this.f163n) {
            try {
                return ((C11074g) ((C10825e) this.f165p).get(c11114t0)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: r */
    public C11094m1 m222r(C11114t0 c11114t0) {
        synchronized (this.f163n) {
            try {
                return ((C11074g) ((C10825e) this.f165p).get(c11114t0)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: s */
    public C4115U0 m223s(C11114t0 c11114t0) {
        C11074g c11074g;
        synchronized (this.f163n) {
            c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
        }
        if (c11074g != null) {
            return c11074g.f47073b;
        }
        return null;
    }

    /* renamed from: t */
    public AbstractC11393r m224t(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2) {
        if (((AbstractC11393r) this.f166q) == null) {
            this.f166q = abstractC11393r.mo18610c();
        }
        AbstractC11393r abstractC11393r3 = (AbstractC11393r) this.f166q;
        if (abstractC11393r3 == null) {
            AbstractC5444k.m9032l("targetVector");
            throw null;
        }
        int mo18609b = abstractC11393r3.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            AbstractC11393r abstractC11393r4 = (AbstractC11393r) this.f166q;
            if (abstractC11393r4 == null) {
                AbstractC5444k.m9032l("targetVector");
                throw null;
            }
            float mo18608a = abstractC11393r.mo18608a(i8);
            float mo18608a2 = abstractC11393r2.mo18608a(i8);
            C11164S c11164s = (C11164S) ((C0307x) this.f163n).f990n;
            c11164s.getClass();
            float[] fArr = AbstractC11174b.f47534a;
            double m18409a = AbstractC11174b.m18409a(mo18608a2, c11164s.f47509a * c11164s.f47510b);
            double d8 = AbstractC11165T.f47511a;
            abstractC11393r4.mo18612e(i8, (Math.signum(mo18608a2) * ((float) (Math.exp((d8 / (d8 - 1.0d)) * m18409a) * r11 * r10))) + mo18608a);
        }
        AbstractC11393r abstractC11393r5 = (AbstractC11393r) this.f166q;
        if (abstractC11393r5 != null) {
            return abstractC11393r5;
        }
        AbstractC5444k.m9032l("targetVector");
        throw null;
    }

    /* renamed from: u */
    public AbstractC11393r m225u(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2) {
        if (((AbstractC11393r) this.f165p) == null) {
            this.f165p = abstractC11393r.mo18610c();
        }
        AbstractC11393r abstractC11393r3 = (AbstractC11393r) this.f165p;
        if (abstractC11393r3 == null) {
            AbstractC5444k.m9032l("velocityVector");
            throw null;
        }
        int mo18609b = abstractC11393r3.mo18609b();
        for (int i8 = 0; i8 < mo18609b; i8++) {
            AbstractC11393r abstractC11393r4 = (AbstractC11393r) this.f165p;
            if (abstractC11393r4 == null) {
                AbstractC5444k.m9032l("velocityVector");
                throw null;
            }
            abstractC11393r.getClass();
            long j9 = j8 / 1000000;
            C11163Q m18407a = ((C11164S) ((C0307x) this.f163n).f990n).m18407a(abstractC11393r2.mo18608a(i8));
            long j10 = m18407a.f47508c;
            abstractC11393r4.mo18612e(i8, (((Math.signum(m18407a.f47506a) * AbstractC11174b.m18410b(j10 > 0 ? j9 / j10 : 1.0f).f47528b) * m18407a.f47507b) / j10) * 1000.0f);
        }
        AbstractC11393r abstractC11393r5 = (AbstractC11393r) this.f165p;
        if (abstractC11393r5 != null) {
            return abstractC11393r5;
        }
        AbstractC5444k.m9032l("velocityVector");
        throw null;
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public int mo226v() {
        switch (this.f162m) {
        }
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0032, code lost:
    
        return false;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m227w() {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f163n;
            if (i8 >= arrayList.size()) {
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    C11509j0 c11509j0 = (C11509j0) arrayList.get(i9);
                    if (c11509j0.f48957b == c11509j0.f48956a.size()) {
                    }
                }
                return true;
            }
            if (((C11509j0) arrayList.get(i8)).f48957b == -1) {
                break;
            }
            i8++;
        }
    }

    /* renamed from: x */
    public boolean m228x(C11114t0 c11114t0) {
        boolean z8;
        synchronized (this.f163n) {
            z8 = ((C10825e) this.f165p).get(c11114t0) != null;
        }
        return z8;
    }

    /* renamed from: y */
    public boolean m229y(C11114t0 c11114t0, int i8) {
        C11074g c11074g;
        synchronized (this.f163n) {
            c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
        }
        C11008B0 c11008b0 = (C11008B0) ((WeakReference) this.f166q).get();
        return c11074g != null && c11074g.f47076e.m7755a(i8) && c11008b0 != null && c11008b0.f46807t.mo6092B().m7755a(i8);
    }

    /* renamed from: z */
    public boolean m230z(C11114t0 c11114t0, int i8) {
        C11074g c11074g;
        synchronized (this.f163n) {
            c11074g = (C11074g) ((C10825e) this.f165p).get(c11114t0);
        }
        if (c11074g == null) {
            return false;
        }
        C11115t1 c11115t1 = c11074g.f47075d;
        c11115t1.getClass();
        boolean z8 = false;
        AbstractC3489c.m6488y("Use contains(Command) for custom command", i8 != 0);
        Iterator<E> it = c11115t1.f47316a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((C11112s1) it.next()).f47302a == i8) {
                z8 = true;
                break;
            }
        }
        return z8;
    }

    public C0064d0(C12470D c12470d, C11862s c11862s) {
        this.f162m = 1;
        this.f163n = c12470d;
        this.f164o = c11862s;
        this.f165p = new ConcurrentHashMap();
        this.f166q = AbstractC12295c.m19507B(new C0374l(2, this));
    }

    public C0064d0(int i8) {
        this.f162m = i8;
        switch (i8) {
            case 4:
                Random random = new Random();
                this.f165p = new HashMap();
                this.f166q = random;
                this.f163n = new HashMap();
                this.f164o = new HashMap();
                break;
            case 9:
                break;
            default:
                this.f163n = new C5642y();
                this.f164o = new C5642y();
                this.f165p = new C7777a();
                break;
        }
    }

    public C0064d0(List list) {
        int i8;
        this.f162m = 6;
        this.f163n = new C5642y();
        this.f164o = new C5642y();
        C10291a c10291a = new C10291a();
        this.f165p = c10291a;
        String trim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = AbstractC5617G.f22445a;
        for (String str2 : trim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] split = str2.substring(9).split(",", -1);
                c10291a.f43946d = new int[split.length];
                for (int i9 = 0; i9 < split.length; i9++) {
                    int[] iArr = c10291a.f43946d;
                    try {
                        i8 = Integer.parseInt(split[i9].trim(), 16);
                    } catch (RuntimeException unused) {
                        i8 = 0;
                    }
                    iArr[i9] = i8;
                }
            } else if (str2.startsWith("size: ")) {
                String[] split2 = str2.substring(6).trim().split("x", -1);
                if (split2.length == 2) {
                    try {
                        c10291a.f43947e = Integer.parseInt(split2[0]);
                        c10291a.f43948f = Integer.parseInt(split2[1]);
                        c10291a.f43944b = true;
                    } catch (RuntimeException e3) {
                        AbstractC5622e.m9365l("VobsubParser", "Parsing IDX failed", e3);
                    }
                }
            }
        }
    }

    public C0064d0(C11008B0 c11008b0) {
        this.f162m = 7;
        this.f164o = new C10825e(0);
        this.f165p = new C10825e(0);
        this.f163n = new Object();
        this.f166q = new WeakReference(c11008b0);
    }

    public C0064d0(C0307x c0307x) {
        this.f162m = 10;
        this.f163n = c0307x;
    }

    public C0064d0(Context context, ActionMode.Callback callback) {
        this.f162m = 5;
        this.f164o = context;
        this.f163n = callback;
        this.f165p = new ArrayList();
        this.f166q = new C10817H(0);
    }

    public C0064d0(AbstractServiceC11307z abstractServiceC11307z) {
        this.f162m = 8;
        this.f166q = abstractServiceC11307z;
        this.f163n = new ArrayList();
    }

    public C0064d0(C8354n0 c8354n0, C5729j c5729j, C11272S c11272s, C5729j c5729j2) {
        Object obj;
        this.f162m = 2;
        if (c8354n0 != null) {
            obj = AbstractC8318Q.m13922p(c8354n0);
        } else {
            C8316O c8316o = AbstractC8318Q.f35904n;
            obj = C8354n0.f35980q;
        }
        this.f163n = obj;
        this.f164o = c5729j;
        this.f165p = c11272s;
        this.f166q = c5729j2;
    }

    public C0064d0(C11512l c11512l) {
        this.f162m = 11;
        this.f163n = new ArrayList();
        for (int i8 = 0; i8 < c11512l.f48961a.size(); i8++) {
            ((ArrayList) this.f163n).add(new C11509j0());
        }
        this.f164o = new SparseArray();
        this.f165p = new SparseArray();
        this.f166q = new SparseArray();
    }

    public C0064d0(C0031B0 c0031b0, boolean[] zArr) {
        this.f162m = 0;
        this.f163n = c0031b0;
        this.f164o = zArr;
        int i8 = c0031b0.f58a;
        this.f165p = new boolean[i8];
        this.f166q = new boolean[i8];
    }
}
