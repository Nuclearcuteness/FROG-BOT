package p194W5;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaDrmException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.datastore.preferences.protobuf.InterfaceC6138f;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p003A2.C0064d0;
import p037E2.InterfaceC0736r;
import p055G2.C1228m;
import p055G2.InterfaceC1211S;
import p072I2.C1740l;
import p072I2.C1748t;
import p072I2.C1753y;
import p072I2.InterfaceC1718C;
import p093K6.InterfaceC2722i;
import p129P.AbstractC3489c;
import p134P5.AbstractC3556s;
import p172U1.C4657H0;
import p172U1.C4711s;
import p172U1.C4719w;
import p174U3.AbstractC4759u;
import p185V5.BinderC5038b;
import p188W.AbstractC5147m;
import p190W1.C5214b;
import p195W6.AbstractC5444k;
import p198X0.C5607a;
import p198X0.C5608b;
import p198X0.InterfaceC5609c;
import p199X1.AbstractC5617G;
import p225a2.C5887k;
import p229a6.AbstractC6025b;
import p255d3.InterfaceC6830g;
import p262e2.InterfaceC6934a;
import p270f2.InterfaceC7098J;
import p270f2.InterfaceC7099K;
import p271f3.InterfaceC7167k;
import p271f3.InterfaceC7169m;
import p279g2.C7436g;
import p279g2.C7438h;
import p288h2.C7557r;
import p289h3.C7565h;
import p297i2.C7761k;
import p297i2.InterfaceC7760j;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p309j3.C8927a;
import p317k2.C8991t;
import p318k3.C8992a;
import p327l3.C9572e;
import p335m2.C10119A;
import p335m2.C10122c;
import p335m2.C10128i;
import p335m2.C10132m;
import p335m2.C10137r;
import p335m2.C10138s;
import p335m2.C10139t;
import p335m2.InterfaceC10129j;
import p335m2.InterfaceC10134o;
import p335m2.InterfaceC10135p;
import p335m2.InterfaceC10140u;
import p336m3.C10146a;
import p369q1.C10684i;
import p442z0.AbstractC12295c;

/* renamed from: W5.g */
/* loaded from: classes3.dex */
public final class C5429g implements InterfaceC5609c, InterfaceC6138f, InterfaceC6830g, InterfaceC7098J, InterfaceC7099K, InterfaceC7167k, InterfaceC1211S, InterfaceC7760j, InterfaceC2722i, InterfaceC0736r, InterfaceC10135p, InterfaceC10140u {

    /* renamed from: m */
    public final /* synthetic */ int f22083m;

    public /* synthetic */ C5429g(int i8) {
        this.f22083m = i8;
    }

    /* renamed from: f0 */
    public static byte[] m8944f0(long j8, AbstractC8318Q abstractC8318Q) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC8318Q.size());
        Iterator<E> it = abstractC8318Q.iterator();
        while (it.hasNext()) {
            C5214b c5214b = (C5214b) it.next();
            Bundle m8698c = c5214b.m8698c();
            Bitmap bitmap = c5214b.f21004d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                AbstractC3489c.m6426F(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                m8698c.putByteArray(C5214b.f20998x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(m8698c);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j8);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* renamed from: i0 */
    private final /* synthetic */ void m8945i0() {
    }

    /* renamed from: j0 */
    private final /* synthetic */ void m8946j0() {
    }

    /* renamed from: k0 */
    private final /* synthetic */ void m8947k0() {
    }

    /* renamed from: l0 */
    private final /* synthetic */ void m8948l0() {
    }

    /* renamed from: m0 */
    private final /* synthetic */ void m8949m0() {
    }

    /* renamed from: n0 */
    private final /* synthetic */ void m8950n0(C4719w c4719w) {
    }

    /* renamed from: o0 */
    private final /* synthetic */ void m8951o0(C4719w c4719w) {
    }

    /* renamed from: p0 */
    private final /* synthetic */ void m8952p0(C4719w c4719w) {
    }

    /* renamed from: q0 */
    private final /* synthetic */ void m8953q0(C4719w c4719w, long j8) {
    }

    /* renamed from: r0 */
    private final /* synthetic */ void m8954r0(C4719w c4719w, long j8) {
    }

    /* renamed from: s0 */
    private final /* synthetic */ void m8955s0() {
    }

    /* renamed from: t0 */
    private final /* synthetic */ void m8956t0() {
    }

    /* renamed from: u0 */
    private final /* synthetic */ void m8957u0() {
    }

    /* renamed from: v0 */
    private final /* synthetic */ void m8958v0() {
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: A */
    public /* synthetic */ void mo808A(C4719w c4719w) {
        int i8 = this.f22083m;
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: B */
    public /* synthetic */ void mo8960B(C7436g c7436g) {
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: C */
    public /* synthetic */ void mo8961C(long j8) {
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: D */
    public /* synthetic */ void mo809D() {
        int i8 = this.f22083m;
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: E */
    public byte[] mo8962E(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: F */
    public int mo8963F(C4711s c4711s) {
        return c4711s.f18568r != null ? 1 : 0;
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: G */
    public /* synthetic */ void mo8964G(Exception exc) {
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: H */
    public /* synthetic */ void mo2486H(Exception exc) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: I */
    public C10139t mo8965I() {
        throw new IllegalStateException();
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: J */
    public /* synthetic */ void mo8966J(C7761k c7761k) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: K */
    public void mo8967K(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: L */
    public /* synthetic */ void mo2487L(C7436g c7436g) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: M */
    public C10138s mo8968M(byte[] bArr, List list, int i8, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: N */
    public /* synthetic */ void mo2488N(long j8, Object obj) {
    }

    @Override // p271f3.InterfaceC7167k
    /* renamed from: O */
    public InterfaceC7169m mo8969O(C4711s c4711s) {
        List list;
        InterfaceC7169m c7565h;
        switch (this.f22083m) {
            case AbstractC12295c.f51960e /* 15 */:
                String str = c4711s.f18564n;
                if (str != null) {
                    list = c4711s.f18567q;
                    switch (str) {
                        case "application/dvbsubs":
                            c7565h = new C7565h(list);
                            break;
                        case "application/pgs":
                            return new C0064d0(3);
                        case "application/x-mp4-vtt":
                            return new C1753y(1);
                        case "text/vtt":
                            return new C8991t(2);
                        case "application/x-quicktime-tx3g":
                            c7565h = new C10146a(list);
                            break;
                        case "text/x-ssa":
                            c7565h = new C8927a(list);
                            break;
                        case "application/vobsub":
                            c7565h = new C0064d0(list);
                            break;
                        case "application/x-subrip":
                            return new C8992a();
                        case "application/ttml+xml":
                            return new C9572e();
                    }
                    return c7565h;
                }
                throw new IllegalArgumentException(AbstractC5147m.m8427F("Unsupported MIME type: ", str));
            default:
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
        }
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: P */
    public /* synthetic */ void mo8970P(String str) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: Q */
    public int mo8971Q() {
        return 1;
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public /* synthetic */ void mo810R() {
        int i8 = this.f22083m;
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: T */
    public /* synthetic */ void mo2489T(long j8, long j9, String str) {
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: U */
    public /* synthetic */ void mo8973U(int i8, long j8, long j9) {
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: V */
    public /* synthetic */ void mo2490V(int i8, long j8) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: W */
    public InterfaceC6934a mo8974W(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // p037E2.InterfaceC0736r
    /* renamed from: X */
    public Object mo1600X(Uri uri, C5887k c5887k) {
        return Long.valueOf(AbstractC5617G.m9280Y(new BufferedReader(new InputStreamReader(c5887k)).readLine()));
    }

    @Override // p270f2.InterfaceC7099K
    /* renamed from: Y */
    public /* synthetic */ void mo811Y(C4719w c4719w, long j8) {
        int i8 = this.f22083m;
    }

    @Override // p335m2.InterfaceC10135p, p335m2.InterfaceC10140u
    /* renamed from: a */
    public void mo8975a() {
        int i8 = this.f22083m;
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: a0 */
    public boolean mo8976a0(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: b */
    public /* synthetic */ void mo2491b(C4657H0 c4657h0) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: b0 */
    public byte[] mo8977b0() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: c */
    public /* synthetic */ void mo8978c() {
    }

    @Override // p198X0.InterfaceC5609c
    /* renamed from: c0 */
    public Locale mo8979c0(String str) {
        Locale forLanguageTag = Locale.forLanguageTag(str);
        if (AbstractC5444k.m9023c(forLanguageTag.toLanguageTag(), "und")) {
            Log.e("Locale", "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtags delimiter and must be replaced with '-'.");
        }
        return forLanguageTag;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC6138f
    /* renamed from: d */
    public byte[] mo8980d(byte[] bArr, int i8, int i9) {
        return Arrays.copyOfRange(bArr, i8, i9 + i8);
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: d0 */
    public InterfaceC10129j mo8981d0(C10132m c10132m, C4711s c4711s) {
        if (c4711s.f18568r == null) {
            return null;
        }
        return new C10137r(new C10128i(6001, new C10119A()));
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: e */
    public /* synthetic */ void mo2492e(C7436g c7436g) {
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: e0 */
    public /* synthetic */ void mo8982e0(long j8, long j9, String str) {
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: f */
    public /* synthetic */ void mo8983f(C7761k c7761k) {
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: g */
    public /* synthetic */ InterfaceC10134o mo8984g(C10132m c10132m, C4711s c4711s) {
        return InterfaceC10134o.f43386j;
    }

    /* renamed from: g0 */
    public int m8985g0(Object obj) {
        return ((C10684i) obj).f45513c;
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: h */
    public /* synthetic */ void mo2493h(String str) {
    }

    /* renamed from: h0 */
    public boolean m8986h0(Object obj) {
        return ((C10684i) obj).f45514d;
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: i */
    public void mo8987i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // p271f3.InterfaceC7167k
    /* renamed from: j */
    public boolean mo8988j(C4711s c4711s) {
        switch (this.f22083m) {
            case AbstractC12295c.f51960e /* 15 */:
                String str = c4711s.f18564n;
                return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
            default:
                return false;
        }
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: k */
    public Map mo8989k(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: l */
    public /* synthetic */ void mo8990l(boolean z8) {
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: m */
    public /* synthetic */ void mo8991m(int i8) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: n */
    public /* synthetic */ void mo8992n(byte[] bArr, C7557r c7557r) {
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: p */
    public /* synthetic */ void mo2494p(int i8, long j8) {
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: q */
    public long mo266q(C1740l c1740l) {
        return -1L;
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: r */
    public /* synthetic */ void mo8994r(C4711s c4711s, C7438h c7438h) {
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: s */
    public InterfaceC1718C mo267s() {
        return new C1748t(-9223372036854775807L);
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: t */
    public /* synthetic */ void mo8995t(C7436g c7436g) {
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: u */
    public /* synthetic */ void mo817u() {
        int i8 = this.f22083m;
    }

    @Override // p271f3.InterfaceC7167k
    /* renamed from: v */
    public int mo8996v(C4711s c4711s) {
        switch (this.f22083m) {
            case AbstractC12295c.f51960e /* 15 */:
                String str = c4711s.f18564n;
                if (str != null) {
                    switch (str) {
                        case "application/dvbsubs":
                        case "application/pgs":
                        case "application/x-mp4-vtt":
                        case "application/x-quicktime-tx3g":
                        case "application/vobsub":
                            return 2;
                        case "text/vtt":
                        case "text/x-ssa":
                        case "application/x-subrip":
                        case "application/ttml+xml":
                            return 1;
                    }
                }
                throw new IllegalArgumentException(AbstractC5147m.m8427F("Unsupported MIME type: ", str));
            default:
                return 1;
        }
    }

    @Override // p297i2.InterfaceC7760j
    /* renamed from: x */
    public /* synthetic */ void mo8998x(Exception exc) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x018a, code lost:
    
        if (r8 != false) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0225 A[Catch: all -> 0x00f9, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x00f9, blocks: (B:4:0x000b, B:10:0x00ed, B:99:0x00f3, B:12:0x011b, B:62:0x0190, B:48:0x01a5, B:76:0x02c9, B:77:0x02cc, B:71:0x0225, B:103:0x00ff, B:159:0x02ce, B:6:0x000c, B:105:0x0013, B:106:0x002f, B:113:0x00ea, B:118:0x0053, B:134:0x00ac, B:142:0x00b0, B:152:0x00c8, B:9:0x00ec, B:155:0x00ce), top: B:3:0x000b, inners: #8, #11 }] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1228m m8999x0(C5429g c5429g, Context context, String str) {
        int i8;
        String str2;
        Field declaredField;
        String str3;
        String str4;
        Throwable th;
        RemoteException remoteException;
        String str5;
        int readInt;
        C1228m c1228m = new C1228m();
        c5429g.getClass();
        try {
            synchronized (C5425c.class) {
                Boolean bool = C5425c.f22060c;
                boolean z8 = true;
                i8 = 0;
                Cursor cursor = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e3.toString());
                        bool = Boolean.FALSE;
                        str2 = "Failed to load module via V2: ";
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        ?? systemClassLoader = ClassLoader.getSystemClassLoader();
                        if (classLoader == systemClassLoader) {
                            bool = Boolean.FALSE;
                            str3 = systemClassLoader;
                        } else if (classLoader != null) {
                            try {
                                C5425c.m8886c(classLoader);
                            } catch (C5424b unused) {
                            }
                            bool = Boolean.TRUE;
                            str3 = systemClassLoader;
                        } else if (C5425c.m8887d(context)) {
                            String str6 = systemClassLoader;
                            if (!C5425c.f22062e) {
                                Boolean bool2 = Boolean.TRUE;
                                ?? equals = bool2.equals(null);
                                str6 = equals;
                                if (equals == 0) {
                                    try {
                                        equals = C5425c.m8885b(context, str, true, true);
                                        String str7 = C5425c.f22061d;
                                        if (str7 != null && !str7.isEmpty()) {
                                            ClassLoader m8917b0 = AbstractC5427e.m8917b0();
                                            if (m8917b0 == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    AbstractC5423a.m8883b();
                                                    String str8 = C5425c.f22061d;
                                                    AbstractC3556s.m6544e(str8);
                                                    m8917b0 = AbstractC5423a.m8882a(ClassLoader.getSystemClassLoader(), str8);
                                                } else {
                                                    String str9 = C5425c.f22061d;
                                                    AbstractC3556s.m6544e(str9);
                                                    m8917b0 = new C5428f(str9, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            C5425c.m8886c(m8917b0);
                                            declaredField.set(null, m8917b0);
                                            C5425c.f22060c = bool2;
                                            i8 = equals;
                                        }
                                        i8 = equals;
                                    } catch (C5424b unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                        str3 = equals;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                            str3 = str6;
                        }
                        str2 = str3;
                        C5425c.f22060c = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        i8 = C5425c.m8885b(context, str, true, false);
                    } catch (C5424b e8) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e8.getMessage());
                    }
                } else {
                    C5431i m8888e = C5425c.m8888e(context);
                    if (m8888e != null) {
                        try {
                            try {
                                Parcel m9629W = m8888e.m9629W(m8888e.m9630k0(), 6);
                                int readInt2 = m9629W.readInt();
                                m9629W.recycle();
                                try {
                                    if (readInt2 >= 3) {
                                        ThreadLocal threadLocal = C5425c.f22065h;
                                        C5430h c5430h = (C5430h) threadLocal.get();
                                        if (c5430h != null) {
                                            try {
                                                Cursor cursor2 = c5430h.f22084a;
                                                if (cursor2 != null) {
                                                    i8 = cursor2.getInt(0);
                                                }
                                            } catch (RemoteException e9) {
                                                remoteException = e9;
                                                str5 = str;
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                                str4 = str5;
                                                if (cursor != null) {
                                                    cursor.close();
                                                    str4 = str5;
                                                }
                                                c1228m.f4217b = i8;
                                                if (i8 != 0) {
                                                }
                                            }
                                        }
                                        String str10 = str;
                                        Cursor cursor3 = (Cursor) BinderC5038b.m8219R1(m8888e.m9004U1(new BinderC5038b(context), str10, true, ((Long) C5425c.f22066i.get()).longValue()));
                                        if (cursor3 != null) {
                                            try {
                                                if (cursor3.moveToFirst()) {
                                                    int i9 = cursor3.getInt(0);
                                                    if (i9 > 0) {
                                                        C5430h c5430h2 = (C5430h) threadLocal.get();
                                                        if (c5430h2 == null || c5430h2.f22084a != null) {
                                                            z8 = false;
                                                        } else {
                                                            c5430h2.f22084a = cursor3;
                                                        }
                                                    }
                                                    cursor = cursor3;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    i8 = i9;
                                                    str4 = str10;
                                                }
                                            } catch (RemoteException e10) {
                                                remoteException = e10;
                                                cursor = cursor3;
                                                str5 = str10;
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                                str4 = str5;
                                                if (cursor != null) {
                                                }
                                                c1228m.f4217b = i8;
                                                if (i8 != 0) {
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor = cursor3;
                                                if (cursor == null) {
                                                    throw th;
                                                }
                                                cursor.close();
                                                throw th;
                                            }
                                        }
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        str4 = str10;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                            str4 = str10;
                                        }
                                    } else {
                                        String str11 = str;
                                        if (readInt2 == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                            BinderC5038b binderC5038b = new BinderC5038b(context);
                                            Parcel m9630k0 = m8888e.m9630k0();
                                            AbstractC6025b.m9887c(m9630k0, binderC5038b);
                                            m9630k0.writeString(str11);
                                            m9630k0.writeInt(1);
                                            Parcel m9629W2 = m8888e.m9629W(m9630k0, 5);
                                            readInt = m9629W2.readInt();
                                            m9629W2.recycle();
                                        } else {
                                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                            BinderC5038b binderC5038b2 = new BinderC5038b(context);
                                            Parcel m9630k02 = m8888e.m9630k0();
                                            AbstractC6025b.m9887c(m9630k02, binderC5038b2);
                                            m9630k02.writeString(str11);
                                            m9630k02.writeInt(1);
                                            Parcel m9629W3 = m8888e.m9629W(m9630k02, 3);
                                            readInt = m9629W3.readInt();
                                            m9629W3.recycle();
                                        }
                                        i8 = readInt;
                                        str4 = str11;
                                    }
                                } catch (RemoteException e11) {
                                    e = e11;
                                    remoteException = e;
                                    str5 = str2;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                    str4 = str5;
                                    if (cursor != null) {
                                    }
                                    c1228m.f4217b = i8;
                                    if (i8 != 0) {
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (RemoteException e12) {
                            e = e12;
                            str2 = str;
                        }
                        c1228m.f4217b = i8;
                        if (i8 != 0) {
                            c1228m.f4218c = 1;
                            return c1228m;
                        }
                        int i10 = 0;
                        try {
                            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str4 + ".ModuleDescriptor");
                            Field declaredField2 = loadClass.getDeclaredField("MODULE_ID");
                            Field declaredField3 = loadClass.getDeclaredField("MODULE_VERSION");
                            if (AbstractC3556s.m6547h(declaredField2.get(null), str4)) {
                                i10 = declaredField3.getInt(null);
                            } else {
                                Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField2.get(null)) + "' didn't match expected id '" + str4 + "'");
                            }
                        } catch (ClassNotFoundException unused3) {
                            Log.w("DynamiteModule", "Local module descriptor class for " + str4 + " not found.");
                        } catch (Exception e13) {
                            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e13.getMessage())));
                        }
                        c1228m.f4216a = i10;
                        if (i10 != 0) {
                            c1228m.f4218c = -1;
                        }
                        return c1228m;
                    }
                }
            }
            str4 = str;
            c1228m.f4217b = i8;
            if (i8 != 0) {
            }
        } finally {
        }
    }

    @Override // p055G2.InterfaceC1211S
    /* renamed from: y */
    public /* synthetic */ void mo2495y(C4711s c4711s, C7438h c7438h) {
    }

    @Override // p198X0.InterfaceC5609c
    /* renamed from: z */
    public C5608b mo9000z() {
        return new C5608b(AbstractC4759u.m7871M(new C5607a(Locale.getDefault())));
    }

    public C5429g() {
        this.f22083m = 20;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    /* renamed from: w0 */
    private final void m8959w0() {
    }

    @Override // p255d3.InterfaceC6830g
    /* renamed from: Z */
    public void mo265Z(long j8) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: o */
    public void mo8993o(byte[] bArr) {
    }

    @Override // p335m2.InterfaceC10140u
    /* renamed from: w */
    public void mo8997w(C10122c c10122c) {
    }

    @Override // p335m2.InterfaceC10135p
    /* renamed from: S */
    public void mo8972S(Looper looper, C7557r c7557r) {
    }
}
