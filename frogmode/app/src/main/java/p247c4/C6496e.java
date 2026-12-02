package p247c4;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.work.impl.WorkDatabase_Impl;
import com.anilili.data.model.Media;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p002A1.C0027a;
import p005A4.AbstractC0165m;
import p028D1.C0522B;
import p028D1.C0523C;
import p028D1.C0528H;
import p028D1.InterfaceC0546r;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.EnumC0909h;
import p047F3.C1077p;
import p047F3.C1079r;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1398o;
import p062H0.C1351G;
import p062H0.C1360P;
import p062H0.C1388j;
import p062H0.C1391k0;
import p062H0.C1417x0;
import p062H0.InterfaceC1402q;
import p068H7.C1493c;
import p081J3.InterfaceC1905d;
import p081J3.InterfaceC1906e;
import p091K4.C2542na;
import p091K4.C2556oa;
import p091K4.C2570pa;
import p091K4.C2626ta;
import p091K4.C2640ua;
import p091K4.C2654va;
import p091K4.C2668wa;
import p091K4.C2682xa;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p213Y6.AbstractC5779a;
import p225a2.C5871F;
import p225a2.InterfaceC5870E;
import p225a2.InterfaceC5883g;
import p295i0.AbstractC7737p;
import p304j$.util.concurrent.ConcurrentHashMap;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p363p4.C10615c;
import p363p4.C10616d;
import p363p4.C10618f;
import p363p4.C10619g;
import p363p4.InterfaceC10621i;
import p363p4.InterfaceC10622j;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: c4.e */
/* loaded from: classes.dex */
public final class C6496e implements InterfaceC0546r, InterfaceC1906e, InterfaceC5883g, InterfaceC10621i {

    /* renamed from: m */
    public final /* synthetic */ int f26224m;

    /* renamed from: n */
    public Object f26225n;

    /* renamed from: o */
    public Object f26226o;

    public /* synthetic */ C6496e(Object obj, int i8, Object obj2) {
        this.f26224m = i8;
        this.f26225n = obj;
        this.f26226o = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x011e, code lost:
    
        if (2 != r2) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0068, code lost:
    
        if (r13 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0104 -> B:12:0x0107). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11330k(C6496e c6496e, String str, int i8, AbstractC3097c abstractC3097c) {
        C2640ua c2640ua;
        int i9;
        C2570pa c2570pa;
        String str2;
        int intValue;
        String str3;
        int i10;
        int m4805c;
        String str4;
        int i11;
        int i12;
        C2570pa c2570pa2;
        int i13;
        String str5;
        c6496e.getClass();
        if (abstractC3097c instanceof C2640ua) {
            c2640ua = (C2640ua) abstractC3097c;
            int i14 = c2640ua.f9471x;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c2640ua.f9471x = i14 - Integer.MIN_VALUE;
                Object obj = c2640ua.f9469v;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2640ua.f9471x;
                int i15 = 2;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2640ua.f9463p = str;
                    c2640ua.f9465r = i8;
                    c2640ua.f9471x = 1;
                    obj = c6496e.m11343s(str, 1, null, c2640ua);
                } else {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            i10 = c2640ua.f9466s;
                            i8 = c2640ua.f9465r;
                            c2570pa = c2640ua.f9464q;
                            str3 = c2640ua.f9463p;
                            AbstractC4759u.m7881Y(obj);
                            str5 = (String) ((C2570pa) obj).m4804b().get(new Integer(i8));
                            if (str5 == null) {
                                return str5;
                            }
                            intValue = i10;
                            str = str3;
                            m4805c = c2570pa.m4805c();
                            if (2 <= m4805c) {
                                str4 = str;
                                i11 = m4805c;
                                i12 = i8;
                                c2570pa2 = c2570pa;
                                i13 = intValue;
                            }
                            return null;
                        }
                        if (i9 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i11 = c2640ua.f9468u;
                        int i16 = c2640ua.f9467t;
                        i13 = c2640ua.f9466s;
                        i12 = c2640ua.f9465r;
                        C2570pa c2570pa3 = c2640ua.f9464q;
                        str4 = c2640ua.f9463p;
                        AbstractC4759u.m7881Y(obj);
                        String str6 = (String) ((C2570pa) obj).m4804b().get(new Integer(i12));
                        if (str6 == null) {
                            return str6;
                        }
                        C2570pa c2570pa4 = c2570pa3;
                        i15 = i16;
                        c2570pa2 = c2570pa4;
                        while (i15 != i11) {
                            i15++;
                            if (i15 != i13) {
                                Integer num = new Integer(c2570pa2.m4803a());
                                c2640ua.f9463p = str4;
                                c2640ua.f9464q = c2570pa2;
                                c2640ua.f9465r = i12;
                                c2640ua.f9466s = i13;
                                c2640ua.f9467t = i15;
                                c2640ua.f9468u = i11;
                                c2640ua.f9471x = 3;
                                obj = c6496e.m11343s(str4, i15, num, c2640ua);
                                if (obj != obj2) {
                                    c2570pa3 = c2570pa2;
                                    i16 = i15;
                                    String str62 = (String) ((C2570pa) obj).m4804b().get(new Integer(i12));
                                    if (str62 == null) {
                                    }
                                }
                                return obj2;
                            }
                        }
                        return null;
                    }
                    i8 = c2640ua.f9465r;
                    str = c2640ua.f9463p;
                    AbstractC4759u.m7881Y(obj);
                }
                c2570pa = (C2570pa) obj;
                str2 = (String) c2570pa.m4804b().get(new Integer(i8));
                if (str2 == null) {
                    return str2;
                }
                Integer num2 = new Integer(c2570pa.m4806d());
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    intValue = ((i8 - 1) / num2.intValue()) + 1;
                    if (2 <= intValue && intValue <= c2570pa.m4805c()) {
                        Integer num3 = new Integer(c2570pa.m4803a());
                        c2640ua.f9463p = str;
                        c2640ua.f9464q = c2570pa;
                        c2640ua.f9465r = i8;
                        c2640ua.f9466s = intValue;
                        c2640ua.f9471x = 2;
                        Object m11343s = c6496e.m11343s(str, intValue, num3, c2640ua);
                        if (m11343s != obj2) {
                            str3 = str;
                            i10 = intValue;
                            obj = m11343s;
                            str5 = (String) ((C2570pa) obj).m4804b().get(new Integer(i8));
                            if (str5 == null) {
                            }
                        }
                        return obj2;
                    }
                    m4805c = c2570pa.m4805c();
                    if (2 <= m4805c) {
                    }
                }
                return null;
            }
        }
        c2640ua = new C2640ua(c6496e, abstractC3097c);
        Object obj3 = c2640ua.f9469v;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2640ua.f9471x;
        int i152 = 2;
        if (i9 != 0) {
        }
        c2570pa = (C2570pa) obj3;
        str2 = (String) c2570pa.m4804b().get(new Integer(i8));
        if (str2 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0192, code lost:
    
        if (r15.intValue() != r9.getId()) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a4, code lost:
    
        if (r14.equals(r9.getIdMal()) != false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0163 -> B:13:0x0166). Please report as a decompilation issue!!! */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11331l(C6496e c6496e, Media media, AbstractC3097c abstractC3097c) {
        C2682xa c2682xa;
        int i8;
        Iterator it;
        Media media2;
        Iterator it2;
        Iterator it3;
        Object m7903z;
        c6496e.getClass();
        if (abstractC3097c instanceof C2682xa) {
            c2682xa = (C2682xa) abstractC3097c;
            int i9 = c2682xa.f9601w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2682xa.f9601w = i9 - Integer.MIN_VALUE;
                Object obj = c2682xa.f9599u;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c2682xa.f9601w;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c6496e.f26226o;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str = (String) concurrentHashMap.get(new Integer(media.getId()));
                    if (str != null) {
                        return str;
                    }
                    ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getEnglish(), media.getTitle().getRomaji(), media.getTitle().getUserPreferred()});
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2276j0, 10));
                    int size = m2276j0.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj3 = m2276j0.get(i11);
                        i11++;
                        AbstractC0165m.m382E((String) obj3, arrayList);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        if (((String) obj4).length() > 0) {
                            arrayList2.add(obj4);
                        }
                    }
                    it = AbstractC1147p.m2295G0(arrayList2).iterator();
                    if (it.hasNext()) {
                    }
                } else if (i8 == 1) {
                    AbstractC11847d abstractC11847d = (AbstractC11847d) c2682xa.f9597s;
                    C2626ta c2626ta = (C2626ta) c2682xa.f9596r;
                    Iterator it4 = c2682xa.f9595q;
                    Media media3 = c2682xa.f9594p;
                    AbstractC4759u.m7881Y(obj);
                    AbstractC11857n m19040d = abstractC11847d.m19040d((String) obj);
                    c2626ta.getClass();
                    media2 = media3;
                    it2 = it4;
                    it3 = AbstractC1147p.m2326l1(C2626ta.m4877e(m19040d), 3).iterator();
                    if (!it3.hasNext()) {
                    }
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C2626ta c2626ta2 = c2682xa.f9598t;
                    Object obj5 = c2682xa.f9597s;
                    it3 = (Iterator) c2682xa.f9596r;
                    it2 = c2682xa.f9595q;
                    media2 = c2682xa.f9594p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    c2626ta2.getClass();
                    m7903z = C2626ta.m4874b((String) obj);
                    Object c0911j = new C0911j(null, null);
                    if (m7903z instanceof C0913l) {
                        m7903z = c0911j;
                    }
                    C0911j c0911j2 = (C0911j) m7903z;
                    Integer num = (Integer) c0911j2.f3268m;
                    Integer num2 = (Integer) c0911j2.f3269n;
                    if (num != null) {
                    }
                    if (num2 != null) {
                        if (media2.getIdMal() != null) {
                        }
                    }
                    if (!it3.hasNext()) {
                        obj5 = it3.next();
                        C2556oa c2556oa = (C2556oa) obj5;
                        C2626ta c2626ta3 = C2626ta.f9430a;
                        String str2 = "/anime/" + c2556oa.m4784a();
                        c2682xa.f9594p = media2;
                        c2682xa.f9595q = it2;
                        c2682xa.f9596r = it3;
                        c2682xa.f9597s = obj5;
                        c2682xa.f9598t = c2626ta3;
                        c2682xa.f9601w = 2;
                        Object m11340p = c6496e.m11340p(str2, c2682xa);
                        if (m11340p == obj2) {
                            return obj2;
                        }
                        obj = m11340p;
                        c2626ta2 = c2626ta3;
                        c2626ta2.getClass();
                        m7903z = C2626ta.m4874b((String) obj);
                        Object c0911j3 = new C0911j(null, null);
                        if (m7903z instanceof C0913l) {
                        }
                        C0911j c0911j22 = (C0911j) m7903z;
                        Integer num3 = (Integer) c0911j22.f3268m;
                        Integer num22 = (Integer) c0911j22.f3269n;
                        if (num3 != null) {
                        }
                        if (num22 != null) {
                        }
                        if (!it3.hasNext()) {
                            obj5 = null;
                            it = it2;
                            media = media2;
                            C2556oa c2556oa2 = (C2556oa) obj5;
                            if (c2556oa2 != null) {
                                concurrentHashMap.put(new Integer(media.getId()), c2556oa2.m4784a());
                                return c2556oa2.m4784a();
                            }
                            if (it.hasNext()) {
                                throw new IllegalStateException("AnimePahe has no confirmed match for this title");
                            }
                            String str3 = (String) it.next();
                            C2626ta c2626ta4 = C2626ta.f9430a;
                            String encode = URLEncoder.encode(str3, "UTF-8");
                            AbstractC5444k.m9027g(encode, "encode(...)");
                            String concat = "/api?m=search&l=8&q=".concat(encode);
                            c2682xa.f9594p = media;
                            c2682xa.f9595q = it;
                            c2682xa.f9596r = c2626ta4;
                            C11862s c11862s = (C11862s) c6496e.f26225n;
                            c2682xa.f9597s = c11862s;
                            c2682xa.f9598t = null;
                            c2682xa.f9601w = 1;
                            Object m11340p2 = c6496e.m11340p(concat, c2682xa);
                            if (m11340p2 == obj2) {
                                return obj2;
                            }
                            Media media4 = media;
                            AbstractC11857n m19040d2 = c11862s.m19040d((String) m11340p2);
                            c2626ta4.getClass();
                            media2 = media4;
                            it2 = it;
                            it3 = AbstractC1147p.m2326l1(C2626ta.m4877e(m19040d2), 3).iterator();
                            if (!it3.hasNext()) {
                            }
                        }
                    }
                }
            }
        }
        c2682xa = new C2682xa(c6496e, abstractC3097c);
        Object obj6 = c2682xa.f9599u;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c2682xa.f9601w;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) c6496e.f26226o;
        if (i8 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [i0.p] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Y.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: o */
    public static void m11332o(C1351G c1351g) {
        C1360P c1360p = c1351g.f4652K;
        int i8 = 0;
        if (c1360p.f4742c == 5 && !c1360p.f4744e && !c1360p.f4743d && !c1351g.f4661T && c1351g.m2846F()) {
            AbstractC7737p abstractC7737p = (AbstractC7737p) c1351g.f4651J.f4811f;
            if ((abstractC7737p.f31628p & 256) != 0) {
                while (abstractC7737p != null) {
                    if ((abstractC7737p.f31627o & 256) != 0) {
                        AbstractC1398o abstractC1398o = abstractC7737p;
                        ?? r62 = 0;
                        while (abstractC1398o != 0) {
                            if (abstractC1398o instanceof InterfaceC1402q) {
                                InterfaceC1402q interfaceC1402q = (InterfaceC1402q) abstractC1398o;
                                interfaceC1402q.mo876K(AbstractC1382g.m3014o(interfaceC1402q, 256));
                            } else if ((abstractC1398o.f31627o & 256) != 0 && (abstractC1398o instanceof AbstractC1398o)) {
                                AbstractC7737p abstractC7737p2 = abstractC1398o.f4900A;
                                int i9 = 0;
                                abstractC1398o = abstractC1398o;
                                r62 = r62;
                                while (abstractC7737p2 != null) {
                                    if ((abstractC7737p2.f31627o & 256) != 0) {
                                        i9++;
                                        r62 = r62;
                                        if (i9 == 1) {
                                            abstractC1398o = abstractC7737p2;
                                        } else {
                                            if (r62 == 0) {
                                                r62 = new C5707d(new AbstractC7737p[16]);
                                            }
                                            if (abstractC1398o != 0) {
                                                r62.m9502b(abstractC1398o);
                                                abstractC1398o = 0;
                                            }
                                            r62.m9502b(abstractC7737p2);
                                        }
                                    }
                                    abstractC7737p2 = abstractC7737p2.f31630r;
                                    abstractC1398o = abstractC1398o;
                                    r62 = r62;
                                }
                                if (i9 == 1) {
                                }
                            }
                            abstractC1398o = AbstractC1382g.m3003d(r62);
                        }
                    }
                    if ((abstractC7737p.f31628p & 256) == 0) {
                        break;
                    } else {
                        abstractC7737p = abstractC7737p.f31630r;
                    }
                }
            }
        }
        c1351g.f4660S = false;
        C5707d m2882v = c1351g.m2882v();
        int i10 = m2882v.f22632o;
        if (i10 > 0) {
            Object[] objArr = m2882v.f22630m;
            do {
                m11332o((C1351G) objArr[i8]);
                i8++;
            } while (i8 < i10);
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: C */
    public int mo11333C() {
        int i8;
        C10619g c10619g = (C10619g) this.f26226o;
        synchronized (c10619g.f46064c) {
            i8 = c10619g.f46065d;
        }
        return i8;
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: a */
    public Object mo1357a() {
        return (C0528H) this.f26225n;
    }

    @Override // p081J3.InterfaceC1906e
    /* renamed from: b */
    public String mo2164b() {
        return (String) this.f26225n;
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: c */
    public C10616d mo11334c(C10615c c10615c) {
        C10618f c10618f = (C10618f) ((C10619g) this.f26226o).m17402b(c10615c);
        if (c10618f != null) {
            return new C10616d(c10618f.f45292a, c10618f.f45293b);
        }
        return null;
    }

    @Override // p081J3.InterfaceC1906e
    /* renamed from: e */
    public void mo2165e(InterfaceC1905d interfaceC1905d) {
        AbstractC5779a.m9592j(interfaceC1905d, (Object[]) this.f26226o);
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: f */
    public void mo11335f(int i8) {
        if (i8 >= 40) {
            mo11336g();
        } else {
            if (10 > i8 || i8 >= 20) {
                return;
            }
            ((C10619g) this.f26226o).m17405f(mo11333C() / 2);
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: g */
    public void mo11336g() {
        ((C10619g) this.f26226o).m17405f(-1);
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: h */
    public int mo11337h() {
        int i8;
        C10619g c10619g = (C10619g) this.f26226o;
        synchronized (c10619g.f46064c) {
            i8 = c10619g.f46062a;
        }
        return i8;
    }

    @Override // p028D1.InterfaceC0546r
    /* renamed from: j */
    public boolean mo1358j(CharSequence charSequence, int i8, int i9, C0522B c0522b) {
        if ((c0522b.f1876c & 4) > 0) {
            return true;
        }
        if (((C0528H) this.f26225n) == null) {
            this.f26225n = new C0528H(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0027a) this.f26226o).getClass();
        ((C0528H) this.f26225n).setSpan(new C0523C(c0522b), i8, i9, 33);
        return true;
    }

    /* renamed from: m */
    public void m11338m(C1351G c1351g) {
        if (c1351g.m2845E()) {
            ((C1417x0) this.f26226o).add(c1351g);
        } else {
            AbstractC5779a.m9577U("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C5871F mo254d() {
        return new C5871F(((InterfaceC5883g) this.f26225n).mo254d(), (InterfaceC5870E) this.f26226o);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11340p(String str, AbstractC3097c abstractC3097c) {
        C2654va c2654va;
        int i8;
        String str2;
        if (abstractC3097c instanceof C2654va) {
            c2654va = (C2654va) abstractC3097c;
            int i9 = c2654va.f9506s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2654va.f9506s = i9 - Integer.MIN_VALUE;
                Object obj = c2654va.f9504q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2654va.f9506s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2542na c2542na = C2542na.f9166a;
                    c2654va.f9503p = str;
                    c2654va.f9506s = 1;
                    obj = c2542na.m4770h(str, AbstractC10102f.f43275g ? 8000L : 15000L, c2654va);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c2654va.f9503p;
                    AbstractC4759u.m7881Y(obj);
                }
                str2 = (String) obj;
                if (str2 == null) {
                    return str2;
                }
                throw new IllegalStateException(("AnimePahe did not answer " + str).toString());
            }
        }
        c2654va = new C2654va(this, abstractC3097c);
        Object obj2 = c2654va.f9504q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2654va.f9506s;
        if (i8 != 0) {
        }
        str2 = (String) obj2;
        if (str2 == null) {
        }
    }

    /* renamed from: q */
    public Long m11341q(String str) {
        C1079r m2161c = C1079r.m2161c(1, "SELECT long_value FROM Preference where `key`=?");
        m2161c.mo2166h(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26225n;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            Long l8 = null;
            if (m19516K.moveToFirst() && !m19516K.isNull(0)) {
                l8 = Long.valueOf(m19516K.getLong(0));
            }
            return l8;
        } finally {
            m19516K.close();
            m2161c.m2167i();
        }
    }

    /* renamed from: r */
    public void m11342r(C6495d c6495d) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f26225n;
        workDatabase_Impl.m10812b();
        workDatabase_Impl.m10813c();
        try {
            ((C6493b) this.f26226o).m11312f(c6495d);
            workDatabase_Impl.m10827q();
        } finally {
            workDatabase_Impl.m10821k();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m11343s(String str, int i8, Integer num, AbstractC3097c abstractC3097c) {
        C2668wa c2668wa;
        int i9;
        C11862s c11862s;
        C2626ta c2626ta;
        if (abstractC3097c instanceof C2668wa) {
            c2668wa = (C2668wa) abstractC3097c;
            int i10 = c2668wa.f9553u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2668wa.f9553u = i10 - Integer.MIN_VALUE;
                Object obj = c2668wa.f9551s;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c2668wa.f9553u;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2626ta c2626ta2 = C2626ta.f9430a;
                    String str2 = "/api?m=release&id=" + str + "&sort=episode_asc&page=" + i8;
                    c2668wa.f9548p = num;
                    c2668wa.f9549q = c2626ta2;
                    C11862s c11862s2 = (C11862s) this.f26225n;
                    c2668wa.f9550r = c11862s2;
                    c2668wa.f9553u = 1;
                    Object m11340p = m11340p(str2, c2668wa);
                    if (m11340p == obj2) {
                        return obj2;
                    }
                    obj = m11340p;
                    c11862s = c11862s2;
                    c2626ta = c2626ta2;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11862s = c2668wa.f9550r;
                    c2626ta = c2668wa.f9549q;
                    num = c2668wa.f9548p;
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC11857n m19040d = c11862s.m19040d((String) obj);
                c2626ta.getClass();
                return C2626ta.m4876d(m19040d, num);
            }
        }
        c2668wa = new C2668wa(this, abstractC3097c);
        Object obj3 = c2668wa.f9551s;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c2668wa.f9553u;
        if (i9 != 0) {
        }
        AbstractC11857n m19040d2 = c11862s.m19040d((String) obj3);
        c2626ta.getClass();
        return C2626ta.m4876d(m19040d2, num);
    }

    /* renamed from: t */
    public boolean m11344t(C1351G c1351g) {
        if (c1351g.m2845E()) {
            return ((C1417x0) this.f26226o).remove(c1351g);
        }
        AbstractC5779a.m9577U("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    public String toString() {
        switch (this.f26224m) {
            case 2:
                return ((C1417x0) this.f26226o).toString();
            default:
                return super.toString();
        }
    }

    @Override // p363p4.InterfaceC10621i
    /* renamed from: z */
    public void mo11345z(C10615c c10615c, Bitmap bitmap, Map map) {
        Object remove;
        int m15036u = AbstractC8970b.m15036u(bitmap);
        if (m15036u <= mo11337h()) {
            ((C10619g) this.f26226o).m17403c(c10615c, new C10618f(bitmap, map, m15036u));
            return;
        }
        C10619g c10619g = (C10619g) this.f26226o;
        c10619g.getClass();
        synchronized (c10619g.f46064c) {
            C1077p c1077p = c10619g.f46063b;
            c1077p.getClass();
            remove = c1077p.f3818a.remove(c10615c);
            if (remove != null) {
                c10619g.f46065d -= c10619g.m17404d(c10615c, remove);
            }
        }
        if (remove != null) {
            c10619g.mo17134a(c10615c, remove, null);
        }
        ((InterfaceC10622j) this.f26225n).mo2039i(c10615c, bitmap, map, m15036u);
    }

    public C6496e(String str, Object[] objArr) {
        this.f26224m = 4;
        AbstractC5444k.m9028h(str, "query");
        this.f26225n = str;
        this.f26226o = objArr;
    }

    public C6496e(int i8) {
        this.f26224m = i8;
        switch (i8) {
            case 3:
                this.f26225n = new C5707d(new C1351G[16]);
                break;
            case 4:
            case 5:
            default:
                this.f26225n = AbstractC12295c.m19506A(EnumC0909h.f3266o, C1388j.f4886p);
                this.f26226o = new C1417x0(new C1391k0(1));
                break;
            case 6:
                this.f26225n = new LinkedHashMap();
                this.f26226o = new LinkedHashMap();
                break;
            case 7:
                this.f26225n = new C2792A(16);
                this.f26226o = new C1493c(16);
                break;
        }
    }

    public C6496e(WorkDatabase_Impl workDatabase_Impl) {
        this.f26224m = 0;
        this.f26225n = workDatabase_Impl;
        this.f26226o = new C6493b(workDatabase_Impl, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6496e(String str) {
        this(str, (Object[]) null);
        this.f26224m = 4;
        AbstractC5444k.m9028h(str, "query");
    }

    public C6496e(int i8, InterfaceC10622j interfaceC10622j) {
        this.f26224m = 9;
        this.f26225n = interfaceC10622j;
        this.f26226o = new C10619g(i8, this);
    }

    public C6496e(C11862s c11862s) {
        this.f26224m = 5;
        this.f26225n = c11862s;
        this.f26226o = new ConcurrentHashMap();
    }
}
