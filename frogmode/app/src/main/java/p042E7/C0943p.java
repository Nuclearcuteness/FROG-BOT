package p042E7;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p050F6.AbstractC1147p;
import p050F6.C1144m;
import p195W6.AbstractC5444k;
import p234b0.C6294o;
import p363p4.C10615c;
import p363p4.C10616d;
import p363p4.C10620h;
import p363p4.InterfaceC10622j;
import p384s.AbstractC10830j;
import p384s.C10838r;
import p407v.AbstractC11323A;
import p407v.C11345L;
import p431x7.AbstractC11917f;
import p431x7.C11919h;

/* renamed from: E7.p */
/* loaded from: classes.dex */
public final class C0943p implements InterfaceC10622j {

    /* renamed from: m */
    public final /* synthetic */ int f3374m;

    /* renamed from: n */
    public int f3375n;

    /* renamed from: o */
    public Object f3376o;

    public C0943p(int i8) {
        this.f3374m = i8;
        switch (i8) {
            case 3:
                this.f3375n = 1;
                this.f3376o = Collections.singletonList(null);
                break;
            case 4:
                this.f3375n = 300;
                C10838r c10838r = AbstractC10830j.f46053a;
                this.f3376o = new C10838r();
                break;
            case 5:
                break;
            default:
                this.f3376o = new LinkedHashMap();
                break;
        }
    }

    /* renamed from: a */
    public C11345L m2031a(Float f8, int i8) {
        C11345L c11345l = new C11345L(f8, AbstractC11323A.f48061d);
        ((C10838r) this.f3376o).m17427i(i8, c11345l);
        return c11345l;
    }

    /* renamed from: b */
    public void m2032b() {
        WeakReference weakReference;
        this.f3375n = 0;
        Iterator it = ((LinkedHashMap) this.f3376o).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                C10620h c10620h = (C10620h) AbstractC1147p.m2301M0(arrayList);
                if (((c10620h == null || (weakReference = c10620h.f45297b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i8 = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    int i10 = i9 - i8;
                    if (((C10620h) arrayList.get(i10)).f45297b.get() == null) {
                        arrayList.remove(i10);
                        i8++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: c */
    public synchronized C10616d mo2033c(C10615c c10615c) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.f3376o).get(c10615c);
            C10616d c10616d = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                }
                C10620h c10620h = (C10620h) arrayList.get(i8);
                Bitmap bitmap = (Bitmap) c10620h.f45297b.get();
                C10616d c10616d2 = bitmap != null ? new C10616d(bitmap, c10620h.f45298c) : null;
                if (c10616d2 != null) {
                    c10616d = c10616d2;
                    break;
                }
                i8++;
            }
            int i9 = this.f3375n;
            this.f3375n = i9 + 1;
            if (i9 >= 10) {
                m2032b();
            }
            return c10616d;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public void m2034d(int i8, int i9) {
        int i10 = i9 + i8;
        char[] cArr = (char[]) this.f3376o;
        if (cArr.length <= i10) {
            int i11 = i8 * 2;
            if (i10 < i11) {
                i10 = i11;
            }
            char[] copyOf = Arrays.copyOf(cArr, i10);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f3376o = copyOf;
        }
    }

    /* renamed from: e */
    public boolean m2035e() {
        return this.f3375n < ((ArrayList) this.f3376o).size();
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: f */
    public synchronized void mo2036f(int i8) {
        if (i8 >= 10 && i8 != 20) {
            m2032b();
        }
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: g */
    public synchronized void mo2037g() {
        this.f3375n = 0;
        ((LinkedHashMap) this.f3376o).clear();
    }

    /* renamed from: h */
    public void m2038h() {
        C11919h c11919h = C11919h.f50374c;
        char[] cArr = (char[]) this.f3376o;
        c11919h.getClass();
        AbstractC5444k.m9028h(cArr, "array");
        synchronized (c11919h) {
            int i8 = c11919h.f24716a;
            if (cArr.length + i8 < AbstractC11917f.f50372a) {
                c11919h.f24716a = i8 + cArr.length;
                ((C1144m) c11919h.f24717b).addLast(cArr);
            }
        }
    }

    @Override // p363p4.InterfaceC10622j
    /* renamed from: i */
    public synchronized void mo2039i(C10615c c10615c, Bitmap bitmap, Map map, int i8) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3376o;
            Object obj = linkedHashMap.get(c10615c);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c10615c, obj);
            }
            ArrayList arrayList = (ArrayList) obj;
            int identityHashCode = System.identityHashCode(bitmap);
            C10620h c10620h = new C10620h(identityHashCode, new WeakReference(bitmap), map, i8);
            int size = arrayList.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    arrayList.add(c10620h);
                    break;
                }
                C10620h c10620h2 = (C10620h) arrayList.get(i9);
                if (i8 < c10620h2.f45299d) {
                    i9++;
                } else if (c10620h2.f45296a == identityHashCode && c10620h2.f45297b.get() == bitmap) {
                    arrayList.set(i9, c10620h);
                } else {
                    arrayList.add(i9, c10620h);
                }
            }
            int i10 = this.f3375n;
            this.f3375n = i10 + 1;
            if (i10 >= 10) {
                m2032b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: j */
    public void m2040j(String str) {
        AbstractC5444k.m9028h(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        m2034d(this.f3375n, length);
        str.getChars(0, str.length(), (char[]) this.f3376o, this.f3375n);
        this.f3375n += length;
    }

    public String toString() {
        switch (this.f3374m) {
            case 5:
                return new String((char[]) this.f3376o, 0, this.f3375n);
            default:
                return super.toString();
        }
    }

    public C0943p(C6294o c6294o, int i8) {
        this.f3374m = 1;
        this.f3376o = c6294o;
        this.f3375n = i8;
    }

    public C0943p(int i8, ArrayList arrayList) {
        this.f3374m = i8;
        switch (i8) {
            case 3:
                this.f3375n = 0;
                this.f3376o = arrayList;
                break;
            default:
                this.f3376o = arrayList;
                break;
        }
    }
}
