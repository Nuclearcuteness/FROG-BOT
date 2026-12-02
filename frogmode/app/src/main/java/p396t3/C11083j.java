package p396t3;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import p172U1.C4676a0;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: t3.j */
/* loaded from: classes3.dex */
public final class C11083j {

    /* renamed from: A */
    public static final String f47113A;

    /* renamed from: B */
    public static final String f47114B;

    /* renamed from: C */
    public static final String f47115C;

    /* renamed from: o */
    public static final String f47116o;

    /* renamed from: p */
    public static final String f47117p;

    /* renamed from: q */
    public static final String f47118q;

    /* renamed from: r */
    public static final String f47119r;

    /* renamed from: s */
    public static final String f47120s;

    /* renamed from: t */
    public static final String f47121t;

    /* renamed from: u */
    public static final String f47122u;

    /* renamed from: v */
    public static final String f47123v;

    /* renamed from: w */
    public static final String f47124w;

    /* renamed from: x */
    public static final String f47125x;

    /* renamed from: y */
    public static final String f47126y;

    /* renamed from: z */
    public static final String f47127z;

    /* renamed from: a */
    public final int f47128a;

    /* renamed from: b */
    public final int f47129b;

    /* renamed from: c */
    public final InterfaceC11095n f47130c;

    /* renamed from: d */
    public final PendingIntent f47131d;

    /* renamed from: e */
    public final C11115t1 f47132e;

    /* renamed from: f */
    public final C4676a0 f47133f;

    /* renamed from: g */
    public final C4676a0 f47134g;

    /* renamed from: h */
    public final Bundle f47135h;

    /* renamed from: i */
    public final Bundle f47136i;

    /* renamed from: j */
    public final C11094m1 f47137j;

    /* renamed from: k */
    public final AbstractC8318Q f47138k;

    /* renamed from: l */
    public final AbstractC8318Q f47139l;

    /* renamed from: m */
    public final MediaSession.Token f47140m;

    /* renamed from: n */
    public final C8354n0 f47141n;

    static {
        String str = AbstractC5617G.f22445a;
        f47116o = Integer.toString(0, 36);
        f47117p = Integer.toString(1, 36);
        f47118q = Integer.toString(2, 36);
        f47119r = Integer.toString(9, 36);
        f47120s = Integer.toString(14, 36);
        f47121t = Integer.toString(13, 36);
        f47122u = Integer.toString(3, 36);
        f47123v = Integer.toString(4, 36);
        f47124w = Integer.toString(5, 36);
        f47125x = Integer.toString(6, 36);
        f47126y = Integer.toString(11, 36);
        f47127z = Integer.toString(7, 36);
        f47113A = Integer.toString(8, 36);
        f47114B = Integer.toString(10, 36);
        f47115C = Integer.toString(12, 36);
    }

    public C11083j(int i8, int i9, InterfaceC11095n interfaceC11095n, PendingIntent pendingIntent, AbstractC8318Q abstractC8318Q, AbstractC8318Q abstractC8318Q2, C8354n0 c8354n0, C11115t1 c11115t1, C4676a0 c4676a0, C4676a0 c4676a02, Bundle bundle, Bundle bundle2, C11094m1 c11094m1, MediaSession.Token token) {
        this.f47128a = i8;
        this.f47129b = i9;
        this.f47130c = interfaceC11095n;
        this.f47131d = pendingIntent;
        this.f47138k = abstractC8318Q;
        this.f47139l = abstractC8318Q2;
        this.f47141n = c8354n0;
        this.f47132e = c11115t1;
        this.f47133f = c4676a0;
        this.f47134g = c4676a02;
        this.f47135h = bundle;
        this.f47136i = bundle2;
        this.f47137j = c11094m1;
        this.f47140m = token;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [t3.n] */
    /* renamed from: a */
    public static C11083j m18284a(Bundle bundle) {
        C8354n0 c8354n0;
        C8354n0 c8354n02;
        C8354n0 c8354n03;
        C11092m c11092m;
        IBinder binder = bundle.getBinder(f47114B);
        if (binder instanceof BinderC11080i) {
            return ((BinderC11080i) binder).f47100e;
        }
        int i8 = bundle.getInt(f47116o, 0);
        int i9 = bundle.getInt(f47113A, 0);
        IBinder binder2 = bundle.getBinder(f47117p);
        binder2.getClass();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f47118q);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f47119r);
        if (parcelableArrayList != null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i10 = 0;
            int i11 = 0;
            while (i10 < parcelableArrayList.size()) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i10);
                bundle2.getClass();
                C11059b m18188d = C11059b.m18188d(i9, bundle2);
                int i12 = i11 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i11] = m18188d;
                i10++;
                i11 = i12;
            }
            c8354n0 = AbstractC8318Q.m13920n(i11, objArr);
        } else {
            C8316O c8316o2 = AbstractC8318Q.f35904n;
            c8354n0 = C8354n0.f35980q;
        }
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f47120s);
        if (parcelableArrayList2 != null) {
            C8316O c8316o3 = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr2 = new Object[4];
            int i13 = 0;
            int i14 = 0;
            while (i13 < parcelableArrayList2.size()) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i13);
                bundle3.getClass();
                C11059b m18188d2 = C11059b.m18188d(i9, bundle3);
                int i15 = i14 + 1;
                int m13903g2 = AbstractC8312K.m13903g(objArr2.length, i15);
                if (m13903g2 > objArr2.length) {
                    objArr2 = Arrays.copyOf(objArr2, m13903g2);
                }
                objArr2[i14] = m18188d2;
                i13++;
                i14 = i15;
            }
            c8354n02 = AbstractC8318Q.m13920n(i14, objArr2);
        } else {
            C8316O c8316o4 = AbstractC8318Q.f35904n;
            c8354n02 = C8354n0.f35980q;
        }
        C8354n0 c8354n04 = c8354n02;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f47121t);
        if (parcelableArrayList3 != null) {
            C8316O c8316o5 = AbstractC8318Q.f35904n;
            AbstractC8367u.m13979g(4, "initialCapacity");
            Object[] objArr3 = new Object[4];
            int i16 = 0;
            int i17 = 0;
            while (i16 < parcelableArrayList3.size()) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i16);
                bundle4.getClass();
                C11059b m18188d3 = C11059b.m18188d(i9, bundle4);
                int i18 = i17 + 1;
                int m13903g3 = AbstractC8312K.m13903g(objArr3.length, i18);
                if (m13903g3 > objArr3.length) {
                    objArr3 = Arrays.copyOf(objArr3, m13903g3);
                }
                objArr3[i17] = m18188d3;
                i16++;
                i17 = i18;
            }
            c8354n03 = AbstractC8318Q.m13920n(i17, objArr3);
        } else {
            C8316O c8316o6 = AbstractC8318Q.f35904n;
            c8354n03 = C8354n0.f35980q;
        }
        C8354n0 c8354n05 = c8354n03;
        Bundle bundle5 = bundle.getBundle(f47122u);
        C11115t1 m18370a = bundle5 == null ? C11115t1.f47314b : C11115t1.m18370a(bundle5);
        Bundle bundle6 = bundle.getBundle(f47124w);
        C4676a0 m7754b = bundle6 == null ? C4676a0.f18285b : C4676a0.m7754b(bundle6);
        Bundle bundle7 = bundle.getBundle(f47123v);
        C4676a0 m7754b2 = bundle7 == null ? C4676a0.f18285b : C4676a0.m7754b(bundle7);
        Bundle bundle8 = bundle.getBundle(f47125x);
        Bundle bundle9 = bundle.getBundle(f47126y);
        Bundle bundle10 = bundle.getBundle(f47127z);
        C11094m1 m18299r = bundle10 == null ? C11094m1.f47167F : C11094m1.m18299r(i9, bundle10);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f47115C);
        C8354n0 c8354n06 = c8354n0;
        int i19 = BinderC11082i1.f47107j;
        IInterface queryLocalInterface = binder2.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC11095n)) {
            C11092m c11092m2 = new C11092m();
            c11092m2.f47163e = binder2;
            c11092m = c11092m2;
        } else {
            c11092m = (InterfaceC11095n) queryLocalInterface;
        }
        if (bundle8 == null) {
            bundle8 = Bundle.EMPTY;
        }
        Bundle bundle11 = bundle8;
        if (bundle9 == null) {
            bundle9 = Bundle.EMPTY;
        }
        return new C11083j(i8, i9, c11092m, pendingIntent, c8354n06, c8354n04, c8354n05, m18370a, m7754b2, m7754b, bundle11, bundle9, m18299r, token);
    }

    /* renamed from: b */
    public final Bundle m18285b(int i8) {
        Bundle bundle = new Bundle();
        bundle.putInt(f47116o, this.f47128a);
        bundle.putBinder(f47117p, this.f47130c.asBinder());
        bundle.putParcelable(f47118q, this.f47131d);
        AbstractC8318Q abstractC8318Q = this.f47138k;
        boolean isEmpty = abstractC8318Q.isEmpty();
        String str = f47119r;
        if (!isEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC8318Q.size());
            int size = abstractC8318Q.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = abstractC8318Q.get(i9);
                i9++;
                arrayList.add(((C11059b) obj).m18192g());
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        AbstractC8318Q abstractC8318Q2 = this.f47139l;
        if (!abstractC8318Q2.isEmpty()) {
            if (i8 >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(abstractC8318Q2.size());
                int size2 = abstractC8318Q2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = abstractC8318Q2.get(i10);
                    i10++;
                    arrayList2.add(((C11059b) obj2).m18192g());
                }
                bundle.putParcelableArrayList(f47120s, arrayList2);
            } else {
                C8354n0 m18189e = C11059b.m18189e(abstractC8318Q2, true, true);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(m18189e.f35982p);
                C8316O listIterator = m18189e.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList3.add(((C11059b) listIterator.next()).m18192g());
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        C8354n0 c8354n0 = this.f47141n;
        if (!c8354n0.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(c8354n0.f35982p);
            C8316O listIterator2 = c8354n0.listIterator(0);
            while (listIterator2.hasNext()) {
                arrayList4.add(((C11059b) listIterator2.next()).m18192g());
            }
            bundle.putParcelableArrayList(f47121t, arrayList4);
        }
        C11115t1 c11115t1 = this.f47132e;
        c11115t1.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
        AbstractC8303B0 it = c11115t1.f47316a.iterator();
        while (it.hasNext()) {
            arrayList5.add(((C11112s1) it.next()).m18368b());
        }
        bundle2.putParcelableArrayList(C11115t1.f47315c, arrayList5);
        bundle.putBundle(f47122u, bundle2);
        C4676a0 c4676a0 = this.f47133f;
        bundle.putBundle(f47123v, c4676a0.m7756c());
        C4676a0 c4676a02 = this.f47134g;
        bundle.putBundle(f47124w, c4676a02.m7756c());
        bundle.putBundle(f47125x, this.f47135h);
        bundle.putBundle(f47126y, this.f47136i);
        bundle.putBundle(f47127z, this.f47137j.m18316q(AbstractC11085j1.m18295j(c4676a0, c4676a02), false, false).m18318t(i8));
        bundle.putInt(f47113A, this.f47129b);
        MediaSession.Token token = this.f47140m;
        if (token != null) {
            bundle.putParcelable(f47115C, token);
        }
        return bundle;
    }
}
