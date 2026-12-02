package p241b7;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.widget.EdgeEffect;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.semantics.ClearAndSetSemanticsElement;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import com.google.android.gms.internal.cast.AbstractC6689e;
import com.google.android.gms.internal.cast.AbstractC6773z;
import com.google.android.gms.internal.cast.ScheduledFutureC6638R1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p009B0.AbstractC0276G;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3797K2;
import p150R4.C3909k1;
import p150R4.C3939q1;
import p150R4.C3954t1;
import p150R4.C3963v0;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.C4189t1;
import p159S4.C4198w1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.C4272L3;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5273I1;
import p193W4.C5370l1;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.C5454u;
import p213Y6.AbstractC5779a;
import p241b7.AbstractC6437i;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p273f5.C7201F1;
import p273f5.C7264h0;
import p282g5.AbstractC7502h;
import p282g5.C7503i;
import p290h4.AbstractC7585p;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7998V2;
import p300i5.AbstractC8230t;
import p300i5.AbstractC8276x5;
import p300i5.C7999V3;
import p300i5.C8145k4;
import p300i5.C8204q3;
import p300i5.C8224s3;
import p304j$.time.LocalDate;
import p307j1.AbstractC8894f;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9090K5;
import p320k5.AbstractC9300h2;
import p320k5.C9080J4;
import p320k5.C9089K4;
import p320k5.C9098L4;
import p320k5.C9101L7;
import p320k5.C9116N4;
import p320k5.C9117N5;
import p320k5.C9132P2;
import p320k5.C9144Q5;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9196W4;
import p320k5.C9243b5;
import p320k5.C9245b7;
import p320k5.C9261d3;
import p320k5.C9263d5;
import p320k5.C9295g7;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;
import p320k5.EnumC9266d8;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C9661I0;
import p329l5.C9675J5;
import p329l5.C9684K5;
import p329l5.C9764T5;
import p329l5.C9791W5;
import p329l5.C9800X5;
import p329l5.C9809Y5;
import p329l5.C9818Z5;
import p329l5.C9828a6;
import p329l5.C9838b6;
import p329l5.C9848c6;
import p329l5.C9858d6;
import p329l5.C9900i2;
import p329l5.C9909j2;
import p329l5.C9918k2;
import p329l5.C9933m;
import p329l5.C9960p;
import p329l5.C9969q;
import p329l5.C9990s2;
import p330l6.AbstractC10061c;
import p330l6.C10060b;
import p333m0.AbstractC10102f;
import p339m6.InterfaceFutureC10167G;
import p343n1.C10269d;
import p343n1.InterfaceC10267b;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p360p1.ExecutorC10553c;
import p394t1.InterfaceC10921Q;
import p395t2.AbstractC10980c;
import p399u.AbstractC11155I;
import p407v.InterfaceC11325B;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p415w.EnumC11677k0;
import p417w1.AbstractC11711b;
import p417w1.AbstractC11712c;
import p432y.C12011h0;
import p432y.C12014i0;
import p432y.C12017j0;
import p432y.C12020k0;
import p432y.InterfaceC11945D0;

/* renamed from: b7.i */
/* loaded from: classes3.dex */
public abstract class AbstractC6437i implements InterfaceC10921Q {

    /* renamed from: n */
    public static Field f25950n;

    /* renamed from: o */
    public static boolean f25951o;

    /* renamed from: p */
    public static Class f25952p;

    /* renamed from: q */
    public static boolean f25953q;

    /* renamed from: r */
    public static Field f25954r;

    /* renamed from: s */
    public static boolean f25955s;

    /* renamed from: t */
    public static Field f25956t;

    /* renamed from: u */
    public static boolean f25957u;

    /* renamed from: v */
    public static Method f25958v;

    /* renamed from: w */
    public static boolean f25959w;

    /* renamed from: x */
    public static Method f25960x;

    /* renamed from: y */
    public static boolean f25961y;

    /* renamed from: m */
    public final /* synthetic */ int f25962m;

    public /* synthetic */ AbstractC6437i(int i8) {
        this.f25962m = i8;
    }

    /* renamed from: A */
    public static ExecutorC10553c m11011A(Handler handler) {
        return new ExecutorC10553c(handler, 0);
    }

    /* renamed from: B */
    public static boolean m11012B(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: C */
    public static void m11013C(Object obj) {
        LongSparseArray longSparseArray;
        if (!f25953q) {
            try {
                f25952p = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e3) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e3);
            }
            f25953q = true;
        }
        Class cls = f25952p;
        if (cls == null) {
            return;
        }
        if (!f25955s) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f25954r = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e8) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e8);
            }
            f25955s = true;
        }
        Field field = f25954r;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e9) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e9);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }

    /* renamed from: D */
    public static int m11014D(byte b8, byte b9, byte b10, byte b11) {
        return (b8 << 24) | ((b9 & 255) << 16) | ((b10 & 255) << 8) | (b11 & 255);
    }

    /* renamed from: E */
    public static float m11015E(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC11712c.m18925b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: F */
    public static C6438j m11016F() {
        return C6438j.f25963p;
    }

    /* renamed from: G */
    public static int m11017G(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC8894f.m14769e(drawable);
        }
        if (!f25961y) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                f25960x = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e3) {
                Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e3);
            }
            f25961y = true;
        }
        Method method = f25960x;
        if (method == null) {
            return 0;
        }
        try {
            return ((Integer) method.invoke(drawable, null)).intValue();
        } catch (Exception e8) {
            Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e8);
            f25960x = null;
            return 0;
        }
    }

    /* renamed from: H */
    public static int m11018H(int i8, int i9, int i10, int[] iArr) {
        while (i9 < i10) {
            if (iArr[i9] == i8) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* renamed from: I */
    public static final boolean m11019I(float f8) {
        return (Float.floatToRawIntBits(f8) & Integer.MAX_VALUE) > 2139095040;
    }

    /* renamed from: J */
    public static float m11020J(EdgeEffect edgeEffect, float f8, float f9) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC11712c.m18926c(edgeEffect, f8, f9);
        }
        AbstractC11711b.m18923a(edgeEffect, f8, f9);
        return f8;
    }

    /* renamed from: K */
    public static int m11021K(long j8) {
        if (j8 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j8 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j8;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11022L(InterfaceC11945D0 interfaceC11945D0, float f8, AbstractC3097c abstractC3097c) {
        C12017j0 c12017j0;
        int i8;
        C5454u c5454u;
        if (abstractC3097c instanceof C12017j0) {
            c12017j0 = (C12017j0) abstractC3097c;
            int i9 = c12017j0.f50732r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12017j0.f50732r = i9 - Integer.MIN_VALUE;
                Object obj = c12017j0.f50731q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12017j0.f50732r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5454u c5454u2 = new C5454u();
                    InterfaceC5044e c12020k0 = new C12020k0(c5454u2, f8, null);
                    c12017j0.f50730p = c5454u2;
                    c12017j0.f50732r = 1;
                    if (interfaceC11945D0.mo961c(EnumC11677k0.f49443m, c12020k0, c12017j0) == obj2) {
                        return obj2;
                    }
                    c5454u = c5454u2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5454u = c12017j0.f50730p;
                    AbstractC4759u.m7881Y(obj);
                }
                return new Float(c5454u.f22110m);
            }
        }
        c12017j0 = new C12017j0(abstractC3097c);
        Object obj3 = c12017j0.f50731q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12017j0.f50732r;
        if (i8 != 0) {
        }
        return new Float(c5454u.f22110m);
    }

    /* renamed from: M */
    public static boolean m11023M(Drawable drawable, int i8) {
        if (Build.VERSION.SDK_INT >= 23) {
            return AbstractC8894f.m14780p(drawable, i8);
        }
        if (!f25959w) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f25958v = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e3) {
                Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e3);
            }
            f25959w = true;
        }
        Method method = f25958v;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i8));
                return true;
            } catch (Exception e8) {
                Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e8);
                f25958v = null;
            }
        }
        return false;
    }

    /* renamed from: N */
    public static void m11024N(MediaFormat mediaFormat, LogSessionId logSessionId) {
        boolean equals;
        String stringId;
        LogSessionId unused;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (equals) {
            return;
        }
        stringId = logSessionId.getStringId();
        mediaFormat.setString("log-session-id", stringId);
    }

    /* renamed from: O */
    public static void m11025O(Drawable drawable, int i8) {
        drawable.setTint(i8);
    }

    /* renamed from: P */
    public static int[] m11026P(Collection collection) {
        if (collection instanceof C10060b) {
            C10060b c10060b = (C10060b) collection;
            return Arrays.copyOfRange(c10060b.f43173m, c10060b.f43174n, c10060b.f43175o);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            Object obj = array[i8];
            obj.getClass();
            iArr[i8] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* renamed from: Q */
    public static Integer m11027Q(String str) {
        byte b8;
        Long valueOf;
        byte b9;
        str.getClass();
        if (!str.isEmpty()) {
            int i8 = str.charAt(0) == '-' ? 1 : 0;
            if (i8 != str.length()) {
                int i9 = i8 + 1;
                char charAt = str.charAt(i8);
                if (charAt < 128) {
                    b8 = AbstractC10061c.f43176a[charAt];
                } else {
                    byte[] bArr = AbstractC10061c.f43176a;
                    b8 = -1;
                }
                if (b8 >= 0 && b8 < 10) {
                    long j8 = -b8;
                    long j9 = 10;
                    long j10 = Long.MIN_VALUE / j9;
                    while (true) {
                        if (i9 < str.length()) {
                            int i10 = i9 + 1;
                            char charAt2 = str.charAt(i9);
                            if (charAt2 < 128) {
                                b9 = AbstractC10061c.f43176a[charAt2];
                            } else {
                                byte[] bArr2 = AbstractC10061c.f43176a;
                                b9 = -1;
                            }
                            if (b9 < 0 || b9 >= 10 || j8 < j10) {
                                break;
                            }
                            long j11 = j8 * j9;
                            int i11 = i8;
                            long j12 = b9;
                            if (j11 < j12 - Long.MIN_VALUE) {
                                break;
                            }
                            j8 = j11 - j12;
                            i9 = i10;
                            i8 = i11;
                        } else if (i8 != 0) {
                            valueOf = Long.valueOf(j8);
                        } else if (j8 != Long.MIN_VALUE) {
                            valueOf = Long.valueOf(-j8);
                        }
                    }
                }
            }
        }
        valueOf = null;
        if (valueOf == null || valueOf.longValue() != valueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(valueOf.intValue());
    }

    /* renamed from: R */
    public static Drawable m11028R(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 || (drawable instanceof InterfaceC10267b)) {
            return drawable;
        }
        C10269d c10269d = new C10269d();
        c10269d.f43745p = c10269d.m16379b();
        c10269d.m16381d(drawable);
        C10269d.m16378a();
        return c10269d;
    }

    /* renamed from: e */
    public static final void m11029e(C9181U7 c9181u7, String str, String str2, String str3, C5155q c5155q, int i8, int i9) {
        String str4;
        int i10;
        String str5;
        int i11;
        Object c9900i2;
        C5130d0 c5130d0;
        C3679c c3679c;
        InterfaceC5122Z interfaceC5122Z;
        Object obj;
        String str6;
        String str7;
        AbstractC5444k.m9028h(str, "url");
        c5155q.m8509a0(912110214);
        int i12 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16);
        int i13 = i9 & 4;
        if (i13 != 0) {
            i10 = i12 | 384;
            str4 = str2;
        } else {
            str4 = str2;
            i10 = i12 | (c5155q.m8520g(str4) ? 256 : 128);
        }
        int i14 = i9 & 8;
        if (i14 != 0) {
            i11 = i10 | 3072;
            str5 = str3;
        } else {
            str5 = str3;
            i11 = i10 | (c5155q.m8520g(str5) ? 2048 : 1024);
        }
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            str7 = str4;
        } else {
            String str8 = i13 != 0 ? null : str4;
            if (i14 != 0) {
                str5 = null;
            }
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8520g || m8497O == obj2) {
                m8497O = AbstractC6773z.m12086g(context);
                c5155q.m8525i0(m8497O);
            }
            Activity activity = (Activity) m8497O;
            c5155q.m8536q(false);
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            C3679c m6852e = AbstractC3682f.m6852e(c5155q);
            c5155q.m8506Y(5004770);
            int i15 = i11 & 112;
            boolean z8 = i15 == 32;
            Object m8497O2 = c5155q.m8497O();
            if (z8 || m8497O2 == obj2) {
                int hashCode = str.hashCode() & Integer.MAX_VALUE;
                if (hashCode < 1) {
                    hashCode = 1;
                }
                int i16 = -hashCode;
                m8497O2 = new C9132P2(i16, 1, str5 == null ? AbstractC9053G4.m15179j(str) : str5, "Video", "VIDEO", 0, 0, 1, 0, false, i16, null, null, null, null, null, null, null, false, false, null, 16775168);
                c5155q.m8525i0(m8497O2);
            }
            C9132P2 c9132p2 = (C9132P2) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z9 = i15 == 32;
            Object m8497O3 = c5155q.m8497O();
            if (z9 || m8497O3 == obj2) {
                m8497O3 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O3);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z10 = i15 == 32;
            Object m8497O4 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (z10 || m8497O4 == obj2) {
                m8497O4 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z11 = i15 == 32;
            Object m8497O5 = c5155q.m8497O();
            if (z11 || m8497O5 == obj2) {
                m8497O5 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z12 = i15 == 32;
            Object m8497O6 = c5155q.m8497O();
            if (z12 || m8497O6 == obj2) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z13 = i15 == 32;
            Object m8497O7 = c5155q.m8497O();
            if (z13 || m8497O7 == obj2) {
                m8497O7 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O7);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O7;
            c5155q.m8536q(false);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d02, c5155q, -1224400529);
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z4) | (i15 == 32);
            int i17 = i11 & 14;
            boolean z14 = ((i11 & 896) == 256) | m8520g2 | (i17 == 4);
            Object m8497O8 = c5155q.m8497O();
            if (z14 || m8497O8 == obj2) {
                c5130d0 = c5130d02;
                c3679c = m6852e;
                interfaceC5122Z = interfaceC5122Z4;
                obj = obj2;
                str6 = str;
                c9900i2 = new C9900i2(str6, str8, c9181u7, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z, null);
                c5155q.m8525i0(c9900i2);
            } else {
                c9900i2 = m8497O8;
                c5130d0 = c5130d02;
                str6 = str;
                c3679c = m6852e;
                interfaceC5122Z = interfaceC5122Z4;
                obj = obj2;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(str6, m7229o, (InterfaceC5044e) c9900i2, c5155q);
            Boolean valueOf = Boolean.valueOf(((Boolean) interfaceC5122Z5.getValue()).booleanValue());
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(activity) | c5155q.m8520g(interfaceC5122Z5);
            Object m8497O9 = c5155q.m8497O();
            if (m8524i || m8497O9 == obj) {
                m8497O9 = new C9909j2(activity, interfaceC5122Z5, null);
                c5155q.m8525i0(m8497O9);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q, valueOf);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(activity);
            Object m8497O10 = c5155q.m8497O();
            if (m8524i2 || m8497O10 == obj) {
                m8497O10 = new C5370l1(24, activity);
                c5155q.m8525i0(m8497O10);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(str6, (InterfaceC5042c) m8497O10, c5155q);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(interfaceC5122Z5) | (i17 == 4);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g3 || m8497O11 == obj) {
                m8497O11 = new C9969q(c9181u7, interfaceC5122Z5, 2);
                c5155q.m8525i0(m8497O11);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O11, c5155q, 0, 1);
            String str9 = str8;
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC9300h2.f39203a.mo8381a(c9181u7.f38639a), AbstractC3682f.f13371a.mo8381a(c3679c)}, AbstractC6929b.m12224b(372651462, new C8145k4(interfaceC5122Z5, c9180u6, c9181u7, c9132p2, interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, c5130d0, str9), c5155q), c5155q, 56);
            str7 = str9;
        }
        String str10 = str5;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(c9181u7, str, str7, str10, i8, i9);
        }
    }

    /* renamed from: f */
    public static final void m11030f(boolean z8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5042c, "onInterruption");
        c5155q.m8509a0(1904075637);
        int i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5042c) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = ((i9 & 14) == 4) | c5155q.m8524i(context) | c5155q.m8520g(m8571Z);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4189t1(context, z8, m8571Z, 3);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8578d(valueOf, context, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3909k1(z8, interfaceC5042c, i8, 4);
        }
    }

    /* renamed from: g */
    public static final void m11031g(C9181U7 c9181u7, int i8, int i9, C5155q c5155q, int i10) {
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(759928105);
        if ((((c5155q.m8520g(c9181u7) ? 4 : 2) | i10 | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8516e(i9) ? 256 : 128)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8572a(AbstractC3682f.f13371a.mo8381a(AbstractC3682f.m6852e(c5155q)), AbstractC6929b.m12224b(-1067124247, new C9675J5(c9181u7, i8, i9), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9933m(c9181u7, i8, i9, i10, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0b02  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0b6b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0b78 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0b84  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b8a  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b92  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0ba2  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0c30  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0f61  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0bc7  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0b99  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0b3d  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0a1d  */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v87, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v96 */
    /* JADX WARN: Type inference failed for: r64v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r75v0, types: [W.q] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11032h(C9181U7 c9181u7, int i8, int i9, C5155q c5155q, int i10) {
        int i11;
        int i12;
        C1157z c1157z;
        Activity activity;
        int i13;
        int i14;
        int i15;
        InterfaceC5122Z interfaceC5122Z;
        boolean z8;
        C9089K4 c9089k4;
        List list;
        float f8;
        List list2;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        Object obj;
        Object obj2;
        String str;
        C9144Q5 m15280d;
        Iterator it;
        C9144Q5 c9144q5;
        float f9;
        boolean z9;
        Integer num;
        InterfaceC5122Z interfaceC5122Z5;
        String str2;
        C9144Q5 c9144q52;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        C5132e0 c5132e0;
        InterfaceC5122Z interfaceC5122Z8;
        List list3;
        List list4;
        InterfaceC5122Z interfaceC5122Z9;
        boolean z10;
        C9243b5 c9243b5;
        InterfaceC5122Z interfaceC5122Z10;
        Object obj3;
        C5130d0 c5130d0;
        C0911j c0911j;
        InterfaceC5122Z interfaceC5122Z11;
        boolean z11;
        C9132P2 c9132p2;
        boolean z12;
        InterfaceC5122Z interfaceC5122Z12;
        C9196W4 c9196w4;
        C9080J4 c9080j4;
        InterfaceC5122Z interfaceC5122Z13;
        InterfaceC5122Z interfaceC5122Z14;
        C5132e0 c5132e02;
        C9132P2 c9132p22;
        int i16;
        Object obj4;
        C9243b5 c9243b52;
        String str3;
        C9180U6 c9180u6;
        C9144Q5 c9144q53;
        InterfaceFutureC10167G interfaceFutureC10167G;
        InterfaceC5122Z interfaceC5122Z15;
        InterfaceC5122Z interfaceC5122Z16;
        InterfaceC5122Z interfaceC5122Z17;
        C9196W4 c9196w42;
        C9080J4 c9080j42;
        InterfaceC5122Z interfaceC5122Z18;
        InterfaceC5122Z interfaceC5122Z19;
        C5130d0 c5130d02;
        C9181U7 c9181u72;
        Object obj5;
        Integer num2;
        boolean m8524i;
        Object m8497O;
        boolean m8520g;
        Object m8497O2;
        Iterator it2;
        Integer valueOf;
        Integer num3;
        Iterator it3;
        Integer num4;
        ?? r52;
        C9132P2 c9132p23;
        String str4;
        C9144Q5 m11034j;
        int i17;
        Integer valueOf2;
        Integer num5;
        InterfaceC7738q m10176b;
        InterfaceC7738q m493a;
        C7735n c7735n;
        C9132P2 c9132p24;
        InterfaceC5122Z interfaceC5122Z20;
        C5155q c5155q2;
        C9180U6 c9180u62;
        C7735n c7735n2;
        InterfaceC7738q m10214e;
        C9180U6 c9180u63;
        InterfaceC7738q m10214e2;
        InterfaceC7738q m10214e3;
        InterfaceC7738q m10176b2;
        StreamItem m15279c;
        Long clipDurationMs;
        LocalDate m15191v;
        c5155q.m8509a0(572031942);
        int i18 = i10 | (c5155q.m8520g(c9181u7) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8516e(i9) ? 256 : 128);
        if ((i18 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9132P2 m15345m = c9181u7.f38640b.m15345m(i8);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9933m(c9181u7, i8, i9, i10, 3);
                    return;
                }
                return;
            }
            C9180U6 c9180u64 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(context);
            Object m8497O3 = c5155q.m8497O();
            Object obj6 = C5145l.f20694a;
            if (m8520g2 || m8497O3 == obj6) {
                m8497O3 = AbstractC6773z.m12086g(context);
                c5155q.m8525i0(m8497O3);
            }
            Activity activity2 = (Activity) m8497O3;
            c5155q.m8536q(false);
            C9117N5 c9117n5 = C9117N5.f38291a;
            int m8389f = C9117N5.f38300j.m8389f();
            c5155q.m8506Y(-1224400529);
            EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
            int i19 = i18 & 112;
            int i20 = i18 & 896;
            boolean m8516e = c5155q.m8516e(enumC9062H4.ordinal()) | (i19 == 32) | (i20 == 256) | c5155q.m8516e(m8389f);
            Object m8497O4 = c5155q.m8497O();
            C1157z c1157z2 = C1157z.f3959m;
            if (m8516e || m8497O4 == obj6) {
                m8497O4 = AbstractC5157r.m8564S(c1157z2, C5112U.f20651r);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            Object[] objArr = {enumC9062H4, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(m8389f)};
            c5155q.m8506Y(-1224400529);
            int i21 = i18 & 14;
            boolean m8520g3 = c5155q.m8520g(interfaceC5122Z21) | (i21 == 4) | (i19 == 32) | (i20 == 256);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g3 || m8497O5 == obj6) {
                i11 = m8389f;
                i12 = i21;
                c1157z = c1157z2;
                activity = activity2;
                i13 = -1224400529;
                i14 = i8;
                i15 = i9;
                C9684K5 c9684k5 = new C9684K5(c9181u7, i14, i15, interfaceC5122Z21, null);
                interfaceC5122Z = interfaceC5122Z21;
                c5155q.m8525i0(c9684k5);
                m8497O5 = c9684k5;
            } else {
                i15 = i9;
                i12 = i21;
                i11 = m8389f;
                c1157z = c1157z2;
                interfaceC5122Z = interfaceC5122Z21;
                activity = activity2;
                i13 = -1224400529;
                i14 = i8;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O5, c5155q);
            c5155q.m8506Y(i13);
            boolean m8516e2 = c5155q.m8516e(enumC9062H4.ordinal()) | (i19 == 32) | (i20 == 256) | c5155q.m8516e(i11);
            Object m8497O6 = c5155q.m8497O();
            if (m8516e2 || m8497O6 == obj6) {
                C9443w5 c9443w5 = C9443w5.f39873a;
                m8497O6 = C9443w5.m15673v(enumC9062H4, i14, i15);
                c5155q.m8525i0(m8497O6);
            }
            List list5 = (List) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1746271574);
            boolean m8520g4 = (i19 == 32) | (i20 == 256) | c5155q.m8520g(list5);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g4 || m8497O7 == obj6) {
                m8497O7 = new C9080J4(i14, i15, list5);
                c5155q.m8525i0(m8497O7);
            }
            C9080J4 c9080j43 = (C9080J4) m8497O7;
            c5155q.m8536q(false);
            C9196W4 c9196w43 = (C9196W4) c9181u7.f38642d.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g5 = c5155q.m8520g(c9080j43);
            Object m8497O8 = c5155q.m8497O();
            if (m8520g5 || m8497O8 == obj6) {
                z8 = false;
                m8497O8 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O8);
            } else {
                z8 = false;
            }
            C5130d0 c5130d03 = (C5130d0) m8497O8;
            c5155q.m8536q(z8);
            c5155q.m8504W(-33082511, Integer.valueOf(c5130d03.m8389f()));
            InterfaceFutureC10167G m13834h0 = AbstractC8276x5.m13834h0(c5155q);
            c5155q.m8536q(z8);
            int m8389f2 = c5130d03.m8389f();
            c5155q.m8506Y(-1633490746);
            boolean m8520g6 = c5155q.m8520g(c9080j43) | c5155q.m8516e(m8389f2);
            Object m8497O9 = c5155q.m8497O();
            if (m8520g6 || m8497O9 == obj6) {
                c9196w43.getClass();
                AbstractC5444k.m9028h(c9080j43, "query");
                C9261d3 m15358a = c9196w43.m15358a(c9080j43);
                if (m15358a == null || (c9089k4 = (C9089K4) m15358a.f39035a.getValue()) == null || (m8497O9 = C9089K4.m15223b(c9089k4)) == null) {
                    C9144Q5 m15359c = c9196w43.m15359c(c9080j43);
                    m8497O9 = m15359c != null ? new C9089K4(14, 0L, AbstractC4759u.m7871M(m15359c), false) : null;
                }
                if (c5130d03.m8389f() != 0) {
                    m8497O9 = null;
                }
                c5155q.m8525i0(m8497O9);
            }
            C9089K4 c9089k42 = (C9089K4) m8497O9;
            c5155q.m8539t();
            int m11033i = m11033i(c5130d03);
            c5155q.m8506Y(-1633490746);
            boolean m8520g7 = c5155q.m8520g(c9080j43) | c5155q.m8516e(m11033i);
            Object m8497O10 = c5155q.m8497O();
            if (m8520g7 || m8497O10 == obj6) {
                m8497O10 = AbstractC5157r.m8564S(c9089k42 == null ? new C9089K4(15, 0L, (List) null, false) : c9089k42, C5112U.f20651r);
                c5155q.m8525i0(m8497O10);
            }
            InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m8497O10;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g8 = c5155q.m8520g(c9080j43);
            Object m8497O11 = c5155q.m8497O();
            if (m8520g8 || m8497O11 == obj6) {
                m8497O11 = AbstractC5157r.m8564S((c9089k42 == null || (list = c9089k42.f38141a) == null) ? null : (C9144Q5) AbstractC1147p.m2301M0(list), C5112U.f20651r);
                c5155q.m8525i0(m8497O11);
            }
            InterfaceC5122Z interfaceC5122Z23 = (InterfaceC5122Z) m8497O11;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g9 = c5155q.m8520g(c9080j43);
            Object m8497O12 = c5155q.m8497O();
            if (m8520g9 || m8497O12 == obj6) {
                m8497O12 = AbstractC5157r.m8564S(C1119A.f3913m, C5112U.f20651r);
                c5155q.m8525i0(m8497O12);
            }
            InterfaceC5122Z interfaceC5122Z24 = (InterfaceC5122Z) m8497O12;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g10 = c5155q.m8520g(c9080j43);
            Object m8497O13 = c5155q.m8497O();
            if (m8520g10 || m8497O13 == obj6) {
                m8497O13 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O13);
            }
            InterfaceC5122Z interfaceC5122Z25 = (InterfaceC5122Z) m8497O13;
            c5155q.m8539t();
            int m11033i2 = m11033i(c5130d03);
            c5155q.m8506Y(-1633490746);
            boolean m8516e3 = c5155q.m8516e(m11033i2) | c5155q.m8520g(c9080j43);
            Object m8497O14 = c5155q.m8497O();
            if (m8516e3 || m8497O14 == obj6) {
                m8497O14 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O14);
            }
            InterfaceC5122Z interfaceC5122Z26 = (InterfaceC5122Z) m8497O14;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g11 = c5155q.m8520g(c9080j43);
            Object m8497O15 = c5155q.m8497O();
            if (m8520g11 || m8497O15 == obj6) {
                m8497O15 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O15);
            }
            InterfaceC5122Z interfaceC5122Z27 = (InterfaceC5122Z) m8497O15;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g12 = c5155q.m8520g(c9080j43);
            Object m8497O16 = c5155q.m8497O();
            if (m8520g12 || m8497O16 == obj6) {
                m8497O16 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O16);
            }
            InterfaceC5122Z interfaceC5122Z28 = (InterfaceC5122Z) m8497O16;
            c5155q.m8539t();
            c5155q.m8506Y(-1633490746);
            boolean z13 = (i19 == 32) | (i20 == 256);
            Object m8497O17 = c5155q.m8497O();
            if (z13 || m8497O17 == obj6) {
                m8497O17 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O17);
            }
            InterfaceC5122Z interfaceC5122Z29 = (InterfaceC5122Z) m8497O17;
            c5155q.m8539t();
            c5155q.m8506Y(-1633490746);
            boolean z14 = (i19 == 32) | (i20 == 256);
            Object m8497O18 = c5155q.m8497O();
            if (z14 || m8497O18 == obj6) {
                C9295g7 c9295g7 = (C9295g7) c9181u7.m15316m().m15207f().get(Integer.valueOf(i14));
                if (c9295g7 != null) {
                    if (c9295g7.m15449a() != i15) {
                        c9295g7 = null;
                    }
                    if (c9295g7 != null) {
                        f8 = AbstractC3487a.m6300D(c9295g7.f39193b, 0.0f, 1.0f);
                        m8497O18 = Float.valueOf(f8);
                        c5155q.m8525i0(m8497O18);
                    }
                }
                f8 = 0.0f;
                m8497O18 = Float.valueOf(f8);
                c5155q.m8525i0(m8497O18);
            }
            float floatValue = ((Number) m8497O18).floatValue();
            c5155q.m8539t();
            c5155q.m8506Y(-1633490746);
            boolean z15 = (i19 == 32) | (i20 == 256);
            Object m8497O19 = c5155q.m8497O();
            if (z15 || m8497O19 == obj6) {
                m8497O19 = AbstractC5157r.m8563R(-1L);
                c5155q.m8525i0(m8497O19);
            }
            C5132e0 c5132e03 = (C5132e0) m8497O19;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean z16 = i20 == 256;
            Object m8497O20 = c5155q.m8497O();
            if (z16 || m8497O20 == obj6) {
                C9443w5 c9443w52 = C9443w5.f39873a;
                m8497O20 = C9443w5.m15665g(i15);
                c5155q.m8525i0(m8497O20);
            }
            C0911j c0911j2 = (C0911j) m8497O20;
            c5155q.m8539t();
            boolean z17 = c9181u7.m15313j() == EnumC9062H4.f37940u;
            int intValue = ((Number) c0911j2.m1986a()).intValue();
            c5155q.m8506Y(-1633490746);
            boolean m8516e4 = (i19 == 32) | c5155q.m8516e(intValue);
            Object m8497O21 = c5155q.m8497O();
            if (m8516e4 || m8497O21 == obj6) {
                m8497O21 = AbstractC5157r.m8564S(c1157z, C5112U.f20651r);
                c5155q.m8525i0(m8497O21);
            }
            InterfaceC5122Z interfaceC5122Z30 = (InterfaceC5122Z) m8497O21;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean z18 = i19 == 32;
            Object m8497O22 = c5155q.m8497O();
            if (z18 || m8497O22 == obj6) {
                m8497O22 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O22);
            }
            InterfaceC5122Z interfaceC5122Z31 = (InterfaceC5122Z) m8497O22;
            c5155q.m8539t();
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q);
            List m11037m = m11037m(interfaceC5122Z30);
            EnumC2941u enumC2941u = (EnumC2941u) m8606z.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g13 = c5155q.m8520g(m11037m) | c5155q.m8516e(enumC2941u.ordinal());
            Object m8497O23 = c5155q.m8497O();
            if (m8520g13 || m8497O23 == obj6) {
                List m2324j1 = AbstractC1147p.m2324j1(m11037m(interfaceC5122Z30), new C9661I0(10));
                if (((EnumC2941u) m8606z.getValue()) == EnumC2941u.f10624p) {
                    m2324j1 = AbstractC1147p.m2291C0(m2324j1);
                }
                m8497O23 = m2324j1;
                c5155q.m8525i0(m8497O23);
            }
            List list6 = (List) m8497O23;
            c5155q.m8539t();
            c5155q.m8506Y(5004770);
            boolean m8520g14 = c5155q.m8520g(list6);
            Object m8497O24 = c5155q.m8497O();
            if (m8520g14 || m8497O24 == obj6) {
                List list7 = list6;
                list2 = list6;
                interfaceC5122Z2 = interfaceC5122Z26;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list7, 10));
                Iterator it4 = list7.iterator();
                while (it4.hasNext()) {
                    C9243b5 c9243b53 = (C9243b5) it4.next();
                    arrayList.add(new EpisodeItem(String.valueOf(c9243b53.m15392a()), c9243b53.m15392a(), c9243b53.f38965b, c9243b53.f38968e, false, c9243b53.f38967d, c9243b53.f38966c, Integer.valueOf(c9243b53.f38969f), (Double) null, false, (Long) null, 1792, (AbstractC5439f) null));
                    interfaceC5122Z22 = interfaceC5122Z22;
                    it4 = it4;
                    interfaceC5122Z23 = interfaceC5122Z23;
                }
                interfaceC5122Z3 = interfaceC5122Z23;
                interfaceC5122Z4 = interfaceC5122Z22;
                c5155q.m8525i0(arrayList);
                obj = arrayList;
            } else {
                list2 = list6;
                interfaceC5122Z2 = interfaceC5122Z26;
                interfaceC5122Z3 = interfaceC5122Z23;
                interfaceC5122Z4 = interfaceC5122Z22;
                obj = m8497O24;
            }
            List list8 = (List) obj;
            c5155q.m8539t();
            Iterator it5 = m11037m(interfaceC5122Z30).iterator();
            while (true) {
                if (it5.hasNext()) {
                    obj2 = it5.next();
                    if (((C9243b5) obj2).m15392a() == ((Number) c0911j2.m1987b()).intValue()) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            C9243b5 c9243b54 = (C9243b5) obj2;
            String str5 = z17 ? "S" + c0911j2.m1986a() + " · E" + c0911j2.m1987b() : "MOVIE";
            if (c9181u7.m15313j() == EnumC9062H4.f37939t) {
                str = m15345m.m15270d();
            } else {
                if (c9243b54 != null) {
                    String str6 = c9243b54.f38965b;
                    if (!AbstractC5444k.m9023c(str6, "Episode " + c9243b54.m15392a())) {
                        str = "Episode " + c9243b54.m15392a() + ": " + str6;
                    }
                }
                str = "Episode " + c0911j2.m1987b();
            }
            String str7 = str;
            List list9 = ((C9089K4) interfaceC5122Z4.getValue()).f38141a;
            Map map = (Map) interfaceC5122Z24.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g15 = c5155q.m8520g(list9) | c5155q.m8520g(map);
            Object m8497O25 = c5155q.m8497O();
            Object obj7 = m8497O25;
            if (m8520g15 || m8497O25 == obj6) {
                List list10 = ((C9089K4) interfaceC5122Z4.getValue()).f38141a;
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = list10.iterator();
                while (it6.hasNext()) {
                    C9144Q5 c9144q54 = (C9144Q5) it6.next();
                    m15280d = c9144q54.m15280d(System.currentTimeMillis() / 1000);
                    if (m15280d != null) {
                        it = it6;
                        Set set = (Set) ((Map) interfaceC5122Z24.getValue()).get(c9144q54.f38432a.f39042a);
                        if (set == null) {
                            set = C1120B.f3914m;
                        }
                        c9144q5 = m15280d.m15278b(set);
                    } else {
                        it = it6;
                        c9144q5 = null;
                    }
                    if (c9144q5 != null) {
                        arrayList2.add(c9144q5);
                    }
                    it6 = it;
                }
                c5155q.m8525i0(arrayList2);
                obj7 = arrayList2;
            }
            c5155q.m8539t();
            C9144Q5 c9144q55 = (C9144Q5) AbstractC1147p.m2301M0((List) obj7);
            C9144Q5 c9144q56 = m11034j(interfaceC5122Z3) == null ? c9144q55 : null;
            boolean z19 = m11034j(interfaceC5122Z3) == null && c9144q55 == null && !((C9089K4) interfaceC5122Z4.getValue()).f38143c && ((Boolean) interfaceC5122Z25.getValue()).booleanValue() && !((Boolean) interfaceC5122Z27.getValue()).booleanValue();
            if (m11034j(interfaceC5122Z3) == null && (c9144q56 != null || ((C9089K4) interfaceC5122Z4.getValue()).f38143c || z19)) {
                f9 = floatValue;
                z9 = true;
            } else {
                f9 = floatValue;
                z9 = false;
            }
            Integer valueOf3 = Integer.valueOf(i8);
            Object m1986a = c0911j2.m1986a();
            boolean z20 = z19;
            c5155q.m8506Y(-1224400529);
            boolean z21 = z17;
            boolean m8522h = (i19 == 32) | c5155q.m8522h(z17) | c5155q.m8520g(interfaceC5122Z30) | c5155q.m8520g(c0911j2);
            Object m8497O26 = c5155q.m8497O();
            if (m8522h || m8497O26 == obj6) {
                num = valueOf3;
                interfaceC5122Z5 = interfaceC5122Z31;
                str2 = str5;
                c9144q52 = c9144q56;
                interfaceC5122Z6 = interfaceC5122Z28;
                interfaceC5122Z7 = interfaceC5122Z27;
                c5132e0 = c5132e03;
                interfaceC5122Z8 = interfaceC5122Z2;
                list3 = list5;
                list4 = list2;
                interfaceC5122Z9 = interfaceC5122Z24;
                z10 = z20;
                c9243b5 = c9243b54;
                interfaceC5122Z10 = interfaceC5122Z25;
                obj3 = m1986a;
                c5130d0 = c5130d03;
                C9800X5 c9800x5 = new C9800X5(z21, i8, c0911j2, interfaceC5122Z30, null);
                c0911j = c0911j2;
                interfaceC5122Z11 = interfaceC5122Z30;
                z11 = z21;
                c5155q.m8525i0(c9800x5);
                m8497O26 = c9800x5;
            } else {
                c9144q52 = c9144q56;
                interfaceC5122Z11 = interfaceC5122Z30;
                c0911j = c0911j2;
                interfaceC5122Z5 = interfaceC5122Z31;
                interfaceC5122Z6 = interfaceC5122Z28;
                interfaceC5122Z7 = interfaceC5122Z27;
                c5132e0 = c5132e03;
                interfaceC5122Z8 = interfaceC5122Z2;
                c5130d0 = c5130d03;
                list3 = list5;
                str2 = str5;
                list4 = list2;
                interfaceC5122Z9 = interfaceC5122Z24;
                num = valueOf3;
                c9243b5 = c9243b54;
                z11 = z21;
                obj3 = m1986a;
                z10 = z20;
                interfaceC5122Z10 = interfaceC5122Z25;
            }
            c5155q.m8539t();
            AbstractC5157r.m8586h(num, obj3, (InterfaceC5044e) m8497O26, c5155q);
            Integer valueOf4 = Integer.valueOf(i8);
            c5155q.m8506Y(-1224400529);
            int i22 = i12;
            boolean m8520g16 = (i22 == 4) | c5155q.m8520g(m15345m) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8522h(z11);
            Object m8497O27 = c5155q.m8497O();
            if (m8520g16 || m8497O27 == obj6) {
                InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z5;
                c9132p2 = m15345m;
                C9809Y5 c9809y5 = new C9809Y5(c9181u7, c9132p2, z11, interfaceC5122Z32, null);
                z12 = z11;
                interfaceC5122Z12 = interfaceC5122Z32;
                c5155q.m8525i0(c9809y5);
                m8497O27 = c9809y5;
            } else {
                z12 = z11;
                interfaceC5122Z12 = interfaceC5122Z5;
                c9132p2 = m15345m;
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O27, c5155q, valueOf4);
            Integer valueOf5 = Integer.valueOf(m11033i(c5130d0));
            c5155q.m8506Y(-1224400529);
            InterfaceC5122Z interfaceC5122Z33 = interfaceC5122Z4;
            boolean m8524i2 = c5155q.m8524i(c9196w43) | c5155q.m8524i(c9080j43) | c5155q.m8520g(c5130d0) | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8520g(interfaceC5122Z33);
            Object m8497O28 = c5155q.m8497O();
            if (m8524i2 || m8497O28 == obj6) {
                InterfaceC5122Z interfaceC5122Z34 = interfaceC5122Z9;
                m8497O28 = new C9818Z5(c9196w43, c9080j43, c5130d0, interfaceC5122Z34, interfaceC5122Z33, null);
                c9196w4 = c9196w43;
                c9080j4 = c9080j43;
                interfaceC5122Z13 = interfaceC5122Z34;
                c5155q.m8525i0(m8497O28);
            } else {
                interfaceC5122Z13 = interfaceC5122Z9;
                c9080j4 = c9080j43;
                c9196w4 = c9196w43;
            }
            c5155q.m8539t();
            AbstractC5157r.m8586h(c9080j4, valueOf5, (InterfaceC5044e) m8497O28, c5155q);
            c5155q.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z3;
            C9144Q5 c9144q57 = c9144q52;
            boolean m8520g17 = c5155q.m8520g(interfaceC5122Z35) | c5155q.m8524i(c9144q57);
            Object m8497O29 = c5155q.m8497O();
            if (m8520g17 || m8497O29 == obj6) {
                m8497O29 = new C9828a6(c9144q57, interfaceC5122Z35, null);
                c5155q.m8525i0(m8497O29);
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O29, c5155q, c9144q57);
            Boolean valueOf6 = Boolean.valueOf(z10);
            c5155q.m8506Y(-1224400529);
            boolean z22 = z10;
            InterfaceC5122Z interfaceC5122Z36 = interfaceC5122Z7;
            InterfaceC5122Z interfaceC5122Z37 = interfaceC5122Z10;
            boolean m8522h2 = c5155q.m8522h(z22) | c5155q.m8520g(interfaceC5122Z36) | c5155q.m8520g(interfaceC5122Z37) | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z33) | c5155q.m8520g(c5130d0);
            Object m8497O30 = c5155q.m8497O();
            if (m8522h2 || m8497O30 == obj6) {
                m8497O30 = new C9838b6(z22, interfaceC5122Z36, interfaceC5122Z37, interfaceC5122Z13, interfaceC5122Z33, c5130d0, null);
                interfaceC5122Z14 = interfaceC5122Z36;
                c5155q.m8525i0(m8497O30);
            } else {
                interfaceC5122Z14 = interfaceC5122Z36;
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O30, c5155q, valueOf6);
            C9144Q5 m11034j2 = m11034j(interfaceC5122Z35);
            c5155q.m8506Y(-1224400529);
            InterfaceC5122Z interfaceC5122Z38 = interfaceC5122Z6;
            C5132e0 c5132e04 = c5132e0;
            boolean m8520g18 = c5155q.m8520g(interfaceC5122Z35) | c5155q.m8520g(interfaceC5122Z38) | c5155q.m8520g(interfaceC5122Z33) | c5155q.m8524i(m13834h0) | c5155q.m8520g(c5132e04) | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z37);
            InterfaceC5122Z interfaceC5122Z39 = interfaceC5122Z8;
            boolean m8520g19 = m8520g18 | c5155q.m8520g(interfaceC5122Z39) | c5155q.m8524i(c9196w4) | c5155q.m8524i(c9080j4) | (i22 == 4) | c5155q.m8520g(c5130d0);
            Object m8497O31 = c5155q.m8497O();
            if (m8520g19 || m8497O31 == obj6) {
                c5132e02 = c5132e04;
                c9132p22 = c9132p2;
                i16 = i22;
                obj4 = obj6;
                c9243b52 = c9243b5;
                str3 = str2;
                c9180u6 = c9180u64;
                c9144q53 = m11034j2;
                C5130d0 c5130d04 = c5130d0;
                C9080J4 c9080j44 = c9080j4;
                m8497O31 = new C9848c6(m13834h0, interfaceC5122Z35, interfaceC5122Z38, interfaceC5122Z33, c5132e02, c9196w4, c9080j44, c9181u7, interfaceC5122Z13, interfaceC5122Z37, interfaceC5122Z39, c5130d04, null);
                interfaceFutureC10167G = m13834h0;
                interfaceC5122Z15 = interfaceC5122Z35;
                interfaceC5122Z16 = interfaceC5122Z38;
                interfaceC5122Z17 = interfaceC5122Z33;
                c9196w42 = c9196w4;
                c9080j42 = c9080j44;
                interfaceC5122Z18 = interfaceC5122Z13;
                interfaceC5122Z19 = interfaceC5122Z39;
                c5130d02 = c5130d04;
                c9181u72 = c9181u7;
                c5155q.m8525i0(m8497O31);
            } else {
                c9132p22 = c9132p2;
                interfaceC5122Z17 = interfaceC5122Z33;
                c9196w42 = c9196w4;
                interfaceC5122Z16 = interfaceC5122Z38;
                c5130d02 = c5130d0;
                interfaceC5122Z18 = interfaceC5122Z13;
                interfaceFutureC10167G = m13834h0;
                interfaceC5122Z15 = interfaceC5122Z35;
                i16 = i22;
                c5132e02 = c5132e04;
                obj4 = obj6;
                c9243b52 = c9243b5;
                str3 = str2;
                c9180u6 = c9180u64;
                interfaceC5122Z19 = interfaceC5122Z39;
                c9181u72 = c9181u7;
                c9080j42 = c9080j4;
                c9144q53 = m11034j2;
            }
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O31, c5155q, c9144q53);
            Boolean valueOf7 = Boolean.valueOf(m11036l(interfaceC5122Z29));
            c5155q.m8506Y(-1633490746);
            Activity activity3 = activity;
            boolean m8524i3 = c5155q.m8524i(activity3) | c5155q.m8520g(interfaceC5122Z29);
            Object m8497O32 = c5155q.m8497O();
            if (m8524i3) {
                obj5 = obj4;
            } else {
                obj5 = obj4;
                if (m8497O32 != obj5) {
                    num2 = null;
                    c5155q.m8539t();
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O32, c5155q, valueOf7);
                    C0900B c0900b = C0900B.f3255a;
                    c5155q.m8506Y(-1633490746);
                    int i23 = i16;
                    int i24 = 4;
                    m8524i = c5155q.m8524i(activity3) | (i23 != 4);
                    m8497O = c5155q.m8497O();
                    if (!m8524i || m8497O == obj5) {
                        m8497O = new C9960p(activity3, c9181u72, 3);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8539t();
                    AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O, c5155q);
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(interfaceC5122Z29) | (i23 != 4);
                    m8497O2 = c5155q.m8497O();
                    if (!m8520g || m8497O2 == obj5) {
                        m8497O2 = new C9969q(c9181u72, interfaceC5122Z29, i24);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8539t();
                    AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O2, c5155q, 0, 1);
                    List m11037m2 = m11037m(interfaceC5122Z11);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj8 : m11037m2) {
                        if (((C9243b5) obj8).m15392a() < ((Number) c0911j.m1987b()).intValue()) {
                            arrayList3.add(obj8);
                        }
                    }
                    it2 = arrayList3.iterator();
                    if (it2.hasNext()) {
                        valueOf = num2;
                    } else {
                        valueOf = Integer.valueOf(((C9243b5) it2.next()).m15392a());
                        while (it2.hasNext()) {
                            Integer valueOf8 = Integer.valueOf(((C9243b5) it2.next()).m15392a());
                            if (valueOf.compareTo(valueOf8) < 0) {
                                valueOf = valueOf8;
                            }
                        }
                    }
                    if (valueOf == null) {
                        int intValue2 = ((Number) c0911j.m1987b()).intValue() - 1;
                        valueOf = Integer.valueOf(intValue2);
                        if (!m11037m(interfaceC5122Z11).isEmpty() || intValue2 <= 0) {
                            num3 = num2;
                            List m11037m3 = m11037m(interfaceC5122Z11);
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj9 : m11037m3) {
                                C9243b5 c9243b55 = (C9243b5) obj9;
                                if (c9243b55.m15392a() > ((Number) c0911j.m1987b()).intValue() && ((m15191v = AbstractC9053G4.m15191v(c9243b55.f38967d)) == null || !m15191v.isAfter(LocalDate.now()))) {
                                    arrayList4.add(obj9);
                                }
                            }
                            it3 = arrayList4.iterator();
                            if (it3.hasNext()) {
                                Integer valueOf9 = Integer.valueOf(((C9243b5) it3.next()).m15392a());
                                while (it3.hasNext()) {
                                    Integer valueOf10 = Integer.valueOf(((C9243b5) it3.next()).m15392a());
                                    if (valueOf9.compareTo(valueOf10) > 0) {
                                        valueOf9 = valueOf10;
                                    }
                                }
                                num4 = valueOf9;
                            } else {
                                num4 = num2;
                            }
                            boolean z23 = (z12 || num3 == null) ? false : true;
                            boolean z24 = (z12 || num4 == null) ? false : true;
                            C9243b5 c9243b56 = c9243b52;
                            r52 = c9243b56 != null ? c9243b56.f38966c : num2;
                            if (r52 == 0) {
                                r52 = "";
                            }
                            if (AbstractC7049p.m12354c1(r52)) {
                                c9132p23 = c9132p22;
                                str4 = c9132p23.f38363n;
                            } else {
                                c9132p23 = c9132p22;
                                str4 = r52;
                            }
                            String str8 = str4;
                            m11034j = m11034j(interfaceC5122Z15);
                            if (m11034j != null || (m15279c = m11034j.m15279c()) == null || (clipDurationMs = m15279c.getClipDurationMs()) == null) {
                                if (!z12) {
                                    i17 = c9132p23.f38358i;
                                } else if (c9243b56 != null) {
                                    i17 = c9243b56.f38969f;
                                } else {
                                    num5 = num2;
                                    C7735n c7735n3 = C7735n.f31624m;
                                    InterfaceC7738q m10213d = AbstractC6079e.m10213d(c7735n3);
                                    int i25 = C10548x.f44722j;
                                    m10176b = AbstractC6065a.m10176b(m10213d, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
                                    c5155q.m8506Y(-32757670);
                                    if (m11036l(interfaceC5122Z29)) {
                                        WeakHashMap weakHashMap = C0194G0.f664w;
                                        m493a = AbstractC0200J0.m493a(c7735n3, C0222c.m557f(c5155q).f675k);
                                    } else {
                                        m493a = c7735n3;
                                    }
                                    c5155q.m8539t();
                                    InterfaceC7738q mo483j = m10176b.mo483j(m493a);
                                    C0222c c0222c = AbstractC0240l.f808c;
                                    C7728g c7728g = C7723b.f31611y;
                                    C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
                                    int m8555J = AbstractC5157r.m8555J(c5155q);
                                    ?? r64 = num2;
                                    InterfaceC5142j0 m8483A = c5155q.m8483A();
                                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
                                    InterfaceC1392l.f4899d.getClass();
                                    C1388j m3068a = C1390k.m3068a();
                                    if (AbstractC0165m.m385H(c5155q.m8545z())) {
                                        AbstractC5157r.m8558M();
                                        throw r64;
                                    }
                                    c5155q.m8513c0();
                                    if (c5155q.m8486D()) {
                                        c5155q.m8532m(m3068a);
                                    } else {
                                        c5155q.m8531l0();
                                    }
                                    AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m591a);
                                    AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A);
                                    C1386i m3069b = C1390k.m3069b();
                                    if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J))) {
                                        AbstractC10303E.m16437A(m8555J, c5155q, m8555J, m3069b);
                                    }
                                    AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c);
                                    c5155q.m8506Y(-18456140);
                                    if (m11036l(interfaceC5122Z29)) {
                                        c7735n = c7735n3;
                                        c9132p24 = c9132p23;
                                        interfaceC5122Z20 = interfaceC5122Z29;
                                        c5155q2 = c5155q;
                                        c9180u62 = c9180u6;
                                    } else {
                                        m10214e3 = AbstractC6079e.m10214e(c7735n3, 1.0f);
                                        C9180U6 c9180u65 = c9180u6;
                                        m10176b2 = AbstractC6065a.m10176b(m10214e3, c9180u65.f38627h, AbstractC10513V.f44630a);
                                        float f10 = 10;
                                        InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10176b2, f10, 8);
                                        C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
                                        int m8555J2 = AbstractC5157r.m8555J(c5155q);
                                        InterfaceC5142j0 m8483A2 = c5155q.m8483A();
                                        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10198i);
                                        C1388j m3068a2 = C1390k.m3068a();
                                        if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                                            AbstractC5157r.m8558M();
                                            throw r64;
                                        }
                                        c5155q.m8513c0();
                                        if (c5155q.m8486D()) {
                                            c5155q.m8532m(m3068a2);
                                        } else {
                                            c5155q.m8531l0();
                                        }
                                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m589b);
                                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A2);
                                        C1386i m3069b2 = C1390k.m3069b();
                                        if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J2))) {
                                            AbstractC10303E.m16437A(m8555J2, c5155q, m8555J2, m3069b2);
                                        }
                                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c2);
                                        C11428g m9601u = AbstractC5779a.m9601u();
                                        c5155q.m8506Y(-1633490746);
                                        boolean m8520g20 = c5155q.m8520g(interfaceC5122Z29) | (i23 == 4);
                                        Object m8497O33 = c5155q.m8497O();
                                        if (m8520g20 || m8497O33 == obj5) {
                                            m8497O33 = new C9918k2(c9181u72, interfaceC5122Z29, 2);
                                            c5155q.m8525i0(m8497O33);
                                        }
                                        c5155q.m8539t();
                                        c9132p24 = c9132p23;
                                        AbstractC9778V1.m15954p(m9601u, "Back", (InterfaceC5040a) ((AbstractC5442i) m8497O33), null, 0L, c5155q, 48, 24);
                                        if (1.0f <= 0.0d) {
                                            throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                        }
                                        InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f10, 0.0f, 2);
                                        C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
                                        int m8555J3 = AbstractC5157r.m8555J(c5155q);
                                        InterfaceC5142j0 m8483A3 = c5155q.m8483A();
                                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10199j);
                                        C1388j m3068a3 = C1390k.m3068a();
                                        if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                                            AbstractC5157r.m8558M();
                                            throw r64;
                                        }
                                        c5155q.m8513c0();
                                        if (c5155q.m8486D()) {
                                            c5155q.m8532m(m3068a3);
                                        } else {
                                            c5155q.m8531l0();
                                        }
                                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m591a2);
                                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A3);
                                        C1386i m3069b3 = C1390k.m3069b();
                                        if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J3))) {
                                            AbstractC10303E.m16437A(m8555J3, c5155q, m8555J3, m3069b3);
                                        }
                                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c3);
                                        c9180u62 = c9180u65;
                                        interfaceC5122Z20 = interfaceC5122Z29;
                                        c7735n = c7735n3;
                                        AbstractC4237E3.m7395b(c9132p24.m15270d(), null, c9180u65.m15303b(), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, AbstractC9820Z7.f41705d, c5155q, 0, 1575936, 57338);
                                        String str9 = str3;
                                        str3 = str9;
                                        AbstractC4237E3.m7395b(AbstractC5147m.m8442m(str9, "  //  Frog-Source"), null, c9180u62.m15302a(), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1575936, 57338);
                                        c5155q2 = c5155q;
                                        c5155q2.m8538s();
                                        c5155q2.m8538s();
                                    }
                                    c5155q2.m8539t();
                                    if (z9 || !(m11034j(interfaceC5122Z15) == null || m11035k(interfaceC5122Z16))) {
                                        c7735n2 = c7735n;
                                        c5155q2.m8506Y(-571401143);
                                        long m15302a = c9180u62.m15302a();
                                        m10214e = AbstractC6079e.m10214e(c7735n2, 1.0f);
                                        c9180u63 = c9180u62;
                                        AbstractC4352e2.m7459d(0.0f, 0, 6, 24, m15302a, c9180u63.f38628i, c5155q, AbstractC6079e.m10216g(m10214e, 3));
                                        c5155q.m8539t();
                                    } else {
                                        if (m11036l(interfaceC5122Z20)) {
                                            c7735n2 = c7735n;
                                            c5155q2.m8506Y(-571144122);
                                            c5155q2.m8539t();
                                        } else {
                                            c5155q2.m8506Y(-571195055);
                                            c7735n2 = c7735n;
                                            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n2, 3));
                                            c5155q2.m8539t();
                                        }
                                        c9180u63 = c9180u62;
                                    }
                                    boolean m11036l = m11036l(interfaceC5122Z20);
                                    m10214e2 = AbstractC6079e.m10214e(c7735n2, 1.0f);
                                    C9180U6 c9180u66 = c9180u63;
                                    InterfaceC5122Z interfaceC5122Z40 = interfaceC5122Z16;
                                    List list11 = list4;
                                    boolean z25 = z12;
                                    C0911j c0911j3 = c0911j;
                                    InterfaceC5122Z interfaceC5122Z41 = interfaceC5122Z11;
                                    C9132P2 c9132p25 = c9132p24;
                                    AbstractC6689e.m11934C(m11036l, AbstractC0165m.m388K(m10214e2), AbstractC6929b.m12224b(1244592913, new C9764T5(c9080j42, list11, z25, c0911j3, interfaceC5122Z41, c9181u7, i8, num3, num4, c9132p25, str3, f9, str7, str8, i9, interfaceC5122Z12, interfaceC5122Z15, interfaceC5122Z40, c5132e02, interfaceC5122Z18, interfaceC5122Z17, interfaceC5122Z37, interfaceC5122Z19, c9196w42, c5130d02, interfaceC5122Z20, z24, z23, list8, interfaceFutureC10167G, interfaceC5122Z, z9, list3, c9180u66, interfaceC5122Z14), c5155q), AbstractC6929b.m12224b(540729938, new C9791W5(i8, i9, c0911j3, interfaceC5122Z15, interfaceC5122Z, m8606z, interfaceC5122Z40, interfaceC5122Z41, num5, str7, str8, str3, list11, c9132p25, c9180u66, c9181u7, z25), c5155q), c5155q, 3456);
                                    c5155q.m8538s();
                                }
                                valueOf2 = Integer.valueOf(i17);
                            } else {
                                valueOf2 = Integer.valueOf(AbstractC3487a.m6297A((int) ((clipDurationMs.longValue() + 30000) / 60000), 1));
                            }
                            num5 = valueOf2;
                            C7735n c7735n32 = C7735n.f31624m;
                            InterfaceC7738q m10213d2 = AbstractC6079e.m10213d(c7735n32);
                            int i252 = C10548x.f44722j;
                            m10176b = AbstractC6065a.m10176b(m10213d2, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
                            c5155q.m8506Y(-32757670);
                            if (m11036l(interfaceC5122Z29)) {
                            }
                            c5155q.m8539t();
                            InterfaceC7738q mo483j2 = m10176b.mo483j(m493a);
                            C0222c c0222c2 = AbstractC0240l.f808c;
                            C7728g c7728g2 = C7723b.f31611y;
                            C0181A m591a3 = AbstractC0266y.m591a(c0222c2, c7728g2, c5155q, 0);
                            int m8555J4 = AbstractC5157r.m8555J(c5155q);
                            ?? r642 = num2;
                            InterfaceC5142j0 m8483A4 = c5155q.m8483A();
                            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, mo483j2);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j m3068a4 = C1390k.m3068a();
                            if (AbstractC0165m.m385H(c5155q.m8545z())) {
                            }
                        }
                    }
                    num3 = valueOf;
                    List m11037m32 = m11037m(interfaceC5122Z11);
                    ArrayList arrayList42 = new ArrayList();
                    while (r2.hasNext()) {
                    }
                    it3 = arrayList42.iterator();
                    if (it3.hasNext()) {
                    }
                    if (z12) {
                    }
                    if (z12) {
                    }
                    C9243b5 c9243b562 = c9243b52;
                    if (c9243b562 != null) {
                    }
                    if (r52 == 0) {
                    }
                    if (AbstractC7049p.m12354c1(r52)) {
                    }
                    String str82 = str4;
                    m11034j = m11034j(interfaceC5122Z15);
                    if (m11034j != null) {
                    }
                    if (!z12) {
                    }
                    valueOf2 = Integer.valueOf(i17);
                    num5 = valueOf2;
                    C7735n c7735n322 = C7735n.f31624m;
                    InterfaceC7738q m10213d22 = AbstractC6079e.m10213d(c7735n322);
                    int i2522 = C10548x.f44722j;
                    m10176b = AbstractC6065a.m10176b(m10213d22, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
                    c5155q.m8506Y(-32757670);
                    if (m11036l(interfaceC5122Z29)) {
                    }
                    c5155q.m8539t();
                    InterfaceC7738q mo483j22 = m10176b.mo483j(m493a);
                    C0222c c0222c22 = AbstractC0240l.f808c;
                    C7728g c7728g22 = C7723b.f31611y;
                    C0181A m591a32 = AbstractC0266y.m591a(c0222c22, c7728g22, c5155q, 0);
                    int m8555J42 = AbstractC5157r.m8555J(c5155q);
                    ?? r6422 = num2;
                    InterfaceC5142j0 m8483A42 = c5155q.m8483A();
                    InterfaceC7738q m13360c42 = AbstractC7739r.m13360c(c5155q, mo483j22);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j m3068a42 = C1390k.m3068a();
                    if (AbstractC0165m.m385H(c5155q.m8545z())) {
                    }
                }
            }
            num2 = null;
            m8497O32 = new C9858d6(activity3, interfaceC5122Z29, null);
            c5155q.m8525i0(m8497O32);
            c5155q.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O32, c5155q, valueOf7);
            C0900B c0900b2 = C0900B.f3255a;
            c5155q.m8506Y(-1633490746);
            int i232 = i16;
            int i242 = 4;
            m8524i = c5155q.m8524i(activity3) | (i232 != 4);
            m8497O = c5155q.m8497O();
            if (!m8524i) {
            }
            m8497O = new C9960p(activity3, c9181u72, 3);
            c5155q.m8525i0(m8497O);
            c5155q.m8539t();
            AbstractC5157r.m8576c(c0900b2, (InterfaceC5042c) m8497O, c5155q);
            c5155q.m8506Y(-1633490746);
            m8520g = c5155q.m8520g(interfaceC5122Z29) | (i232 != 4);
            m8497O2 = c5155q.m8497O();
            if (!m8520g) {
            }
            m8497O2 = new C9969q(c9181u72, interfaceC5122Z29, i242);
            c5155q.m8525i0(m8497O2);
            c5155q.m8539t();
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O2, c5155q, 0, 1);
            List m11037m22 = m11037m(interfaceC5122Z11);
            ArrayList arrayList32 = new ArrayList();
            while (r2.hasNext()) {
            }
            it2 = arrayList32.iterator();
            if (it2.hasNext()) {
            }
            if (valueOf == null) {
            }
            num3 = valueOf;
            List m11037m322 = m11037m(interfaceC5122Z11);
            ArrayList arrayList422 = new ArrayList();
            while (r2.hasNext()) {
            }
            it3 = arrayList422.iterator();
            if (it3.hasNext()) {
            }
            if (z12) {
            }
            if (z12) {
            }
            C9243b5 c9243b5622 = c9243b52;
            if (c9243b5622 != null) {
            }
            if (r52 == 0) {
            }
            if (AbstractC7049p.m12354c1(r52)) {
            }
            String str822 = str4;
            m11034j = m11034j(interfaceC5122Z15);
            if (m11034j != null) {
            }
            if (!z12) {
            }
            valueOf2 = Integer.valueOf(i17);
            num5 = valueOf2;
            C7735n c7735n3222 = C7735n.f31624m;
            InterfaceC7738q m10213d222 = AbstractC6079e.m10213d(c7735n3222);
            int i25222 = C10548x.f44722j;
            m10176b = AbstractC6065a.m10176b(m10213d222, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
            c5155q.m8506Y(-32757670);
            if (m11036l(interfaceC5122Z29)) {
            }
            c5155q.m8539t();
            InterfaceC7738q mo483j222 = m10176b.mo483j(m493a);
            C0222c c0222c222 = AbstractC0240l.f808c;
            C7728g c7728g222 = C7723b.f31611y;
            C0181A m591a322 = AbstractC0266y.m591a(c0222c222, c7728g222, c5155q, 0);
            int m8555J422 = AbstractC5157r.m8555J(c5155q);
            ?? r64222 = num2;
            InterfaceC5142j0 m8483A422 = c5155q.m8483A();
            InterfaceC7738q m13360c422 = AbstractC7739r.m13360c(c5155q, mo483j222);
            InterfaceC1392l.f4899d.getClass();
            C1388j m3068a422 = C1390k.m3068a();
            if (AbstractC0165m.m385H(c5155q.m8545z())) {
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.m8481f(new C9933m(c9181u7, i8, i9, i10, 4));
        }
    }

    /* renamed from: i */
    public static final int m11033i(C5130d0 c5130d0) {
        return c5130d0.m8389f();
    }

    /* renamed from: j */
    public static final C9144Q5 m11034j(InterfaceC5122Z interfaceC5122Z) {
        return (C9144Q5) interfaceC5122Z.getValue();
    }

    /* renamed from: k */
    public static final boolean m11035k(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: l */
    public static final boolean m11036l(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: m */
    public static final List m11037m(InterfaceC5122Z interfaceC5122Z) {
        return (List) interfaceC5122Z.getValue();
    }

    /* renamed from: n */
    public static final void m11038n(C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z) {
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            interfaceC5122Z.setValue(Boolean.FALSE);
            return;
        }
        C0431a c0431a = PlaybackService.f26556M;
        AbstractC4759u.m7879W();
        c9181u7.m15305b();
    }

    /* renamed from: o */
    public static final void m11039o(C9196W4 c9196w4, C9080J4 c9080j4, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, C5130d0 c5130d0, C9144Q5 c9144q5, String str, long j8, String str2, EnumC9266d8 enumC9266d8) {
        Object obj;
        String url;
        C9144Q5 m15280d;
        C9263d5 c9263d5;
        boolean z8 = false;
        if (((C9144Q5) interfaceC5122Z.getValue()) != c9144q5) {
            return;
        }
        if (m11035k(interfaceC5122Z2) || j8 > 0) {
            c5132e0.m8392g(j8 >= 0 ? j8 : 0L);
        }
        Iterator it = c9144q5.f38433b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC5444k.m9023c(((StreamItem) obj).getUrl(), str)) {
                    break;
                }
            }
        }
        StreamItem streamItem = (StreamItem) obj;
        if (streamItem == null || (url = streamItem.getUrl()) == null) {
            url = c9144q5.m15279c().getUrl();
        }
        String str3 = c9144q5.f38432a.f39042a;
        Set set = (Set) ((Map) interfaceC5122Z3.getValue()).get(str3);
        if (set == null) {
            set = C1120B.f3914m;
        }
        LinkedHashSet m2243V = AbstractC1130L.m2243V(set, url);
        interfaceC5122Z3.setValue(AbstractC1125G.m2230i0((Map) interfaceC5122Z3.getValue(), new C0911j(str3, m2243V)));
        m15280d = c9144q5.m15280d(System.currentTimeMillis() / 1000);
        C9144Q5 m15278b = m15280d != null ? m15280d.m15278b(m2243V) : null;
        boolean z9 = m15280d == null || (m15278b == null && c9144q5.f38435d) || (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && SystemClock.elapsedRealtime() - ((C9089K4) interfaceC5122Z4.getValue()).f38144d > 60000);
        if (AbstractC9090K5.f38146b.contains(enumC9266d8)) {
            interfaceC5122Z5.setValue(Boolean.TRUE);
        }
        EnumC9266d8 enumC9266d82 = EnumC9266d8.f39052m;
        if (enumC9266d8 == enumC9266d82) {
            interfaceC5122Z6.setValue(Boolean.TRUE);
        }
        if (m15278b == null && AbstractC1130L.m2244W(EnumC9266d8.f39053n, EnumC9266d8.f39061v, enumC9266d82).contains(enumC9266d8)) {
            z8 = true;
        }
        c9196w4.getClass();
        AbstractC5444k.m9028h(c9080j4, "query");
        AbstractC5444k.m9028h(str3, "sourceId");
        LruCache lruCache = c9196w4.f38758e;
        C9098L4 c9098l4 = (C9098L4) lruCache.get(c9080j4);
        if (AbstractC5444k.m9023c((c9098l4 == null || (c9263d5 = c9098l4.f38181a.f38432a) == null) ? null : c9263d5.f39042a, str3)) {
            lruCache.remove(c9080j4);
        }
        if (z8) {
            C9245b7 m15219a = c9080j4.m15219a(c9196w4.f38754a);
            LruCache lruCache2 = c9196w4.f38759f;
            if (AbstractC5444k.m9023c(lruCache2.get(m15219a), str3)) {
                lruCache2.remove(m15219a);
            }
            AbstractC7635F.m13243x(c9196w4.f38755b, null, null, new C9116N4(c9196w4, m15219a, str3, null), 3);
        }
        interfaceC5122Z2.setValue(Boolean.FALSE);
        if (!z9 && m15278b != null) {
            interfaceC5122Z.setValue(m15278b);
            return;
        }
        AbstractC0165m.m381D("Frog-Source failed provider=", str3, " reason=", str2, C3057n0.f11008a);
        AbstractC9300h2.m15450a(c9181u7.f38639a.m15198a(), str3, enumC9266d8);
        interfaceC5122Z.setValue(null);
        if (z9) {
            AbstractC10980c.m17936r(c5130d0, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* renamed from: p */
    public static final void m11040p(C9243b5 c9243b5, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        C1386i c1386i;
        String str;
        C9180U6 c9180u6;
        boolean z10;
        String m511l;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(280035122);
        if (((i8 | (c5155q2.m8520g(c9243b5) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8522h(z9) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024)) & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C9990s2(11, interfaceC5122Z);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            float f8 = 8;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(AbstractC9778V1.m15964z(AbstractC6093a.m10258c(m10214e, (InterfaceC5042c) m8497O2), c9180u62, f8, (z8 || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) ? c9180u62.f38628i : c9180u62.f38627h, (z8 || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) ? c9180u62.f38620a : c9180u62.f38629j, false, false, 224), !z8, null, null, interfaceC5040a, 6), f8);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31609w, c5155q2, 54);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i4);
            }
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            c5155q2.m8506Y(-976130765);
            String str2 = c9243b5.f38968e;
            if (AbstractC7049p.m12354c1(str2)) {
                c1386i = c1386i5;
                str = null;
                c9180u6 = c9180u62;
                z10 = false;
            } else {
                c9180u6 = c9180u62;
                c1386i = c1386i5;
                str = null;
                z10 = false;
                AbstractC7585p.m13184c(AbstractC9778V1.m15960v(context, str2, null, null), null, AbstractC6079e.m10222m(c7735n, 84, 48), null, C1029i.f3680b, c5155q2, 1573296, 4024);
            }
            c5155q2.m8536q(z10);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(3), C7723b.f31611y, c5155q2, 6);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m13360c2);
            C3617M c3617m = AbstractC9820Z7.f41707f;
            String str3 = c9243b5.f38965b;
            C9180U6 c9180u63 = c9180u6;
            AbstractC4237E3.m7395b(str3, null, c9180u63.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m, c5155q, 0, 1575984, 55290);
            c5155q2 = c5155q;
            StringBuilder sb = new StringBuilder("Episode ");
            int i11 = c9243b5.f38964a;
            sb.append(i11);
            String m16467u = str3.equals(sb.toString()) ? str : AbstractC10303E.m16467u(i11, "Episode ");
            if (z8 && z9) {
                m511l = "Now playing";
            } else if (z8) {
                m511l = "Selected";
            } else {
                int i12 = c9243b5.f38969f;
                ?? r52 = Integer.valueOf(i12);
                if (i12 <= 0) {
                    r52 = str;
                }
                m511l = r52 != 0 ? AbstractC0203L.m511l(r52.intValue(), " min") : str;
            }
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m16467u, m511l}), " · ", null, null, 0, null, null, 62);
            c5155q2.m8506Y(998204288);
            if (m2306R0.length() > 0) {
                AbstractC4237E3.m7395b(m2306R0, null, z8 ? c9180u63.f38620a : c9180u63.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                c5155q2 = c5155q;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7999V3(c9243b5, z8, z9, interfaceC5040a, i8);
        }
    }

    /* renamed from: q */
    public static final void m11041q(InterfaceC5040a interfaceC5040a, C7735n c7735n, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n2;
        AbstractC5444k.m9028h(interfaceC5040a, "onLock");
        c5155q.m8509a0(-420066375);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i10 = i9 | 48;
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            c7735n2 = C7735n.f31624m;
            C11428g c11428g = AbstractC4002a.f14698f;
            if (c11428g == null) {
                C11427f c11427f = new C11427f("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = AbstractC11418H.f48460a;
                C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                C5144k0 c5144k0 = new C5144k0(3);
                c5144k0.m8413q(18.0f, 8.0f);
                c5144k0.m8410n(-1.0f);
                c5144k0.m8411o(17.0f, 6.0f);
                c5144k0.m8407k(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                c5144k0.m8414r(7.0f, 3.24f, 7.0f, 6.0f);
                c5144k0.m8421y(2.0f);
                c5144k0.m8411o(6.0f, 8.0f);
                c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                c5144k0.m8421y(10.0f);
                c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                c5144k0.m8410n(12.0f);
                c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c5144k0.m8411o(20.0f, 10.0f);
                c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                c5144k0.m8405i();
                c5144k0.m8413q(12.0f, 17.0f);
                c5144k0.m8407k(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                c5144k0.m8415s(0.9f, -2.0f, 2.0f, -2.0f);
                c5144k0.m8415s(2.0f, 0.9f, 2.0f, 2.0f);
                c5144k0.m8415s(-0.9f, 2.0f, -2.0f, 2.0f);
                c5144k0.m8405i();
                c5144k0.m8413q(15.1f, 8.0f);
                c5144k0.m8411o(8.9f, 8.0f);
                c5144k0.m8411o(8.9f, 6.0f);
                c5144k0.m8407k(0.0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
                c5144k0.m8407k(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
                c5144k0.m8421y(2.0f);
                c5144k0.m8405i();
                C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                c11428g = c11427f.m18651b();
                AbstractC4002a.f14698f = c11428g;
            }
            C11428g c11428g2 = c11428g;
            c5155q.m8506Y(5004770);
            boolean z8 = (i10 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C3954t1(8, interfaceC5040a);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC7998V2.m13687i(24582, 4, (InterfaceC5040a) m8497O, c5155q, c7735n2, "Lock screen", c11428g2, false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(interfaceC5040a, (Object) c7735n2, i8, 11);
        }
    }

    /* renamed from: r */
    public static final void m11042r(final int i8, final InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, final boolean z8) {
        InterfaceC5040a interfaceC5040a2;
        final InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onUnlock");
        c5155q2.m8509a0(930211327);
        int i9 = i8 | (c5155q2.m8522h(z8) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if (((i9 | 384) & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            final C7735n c7735n = C7735n.f31624m;
            if (!z8) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: i5.p3
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = i10;
                            C5155q c5155q3 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    AbstractC6437i.m11042r(AbstractC5157r.m8587h0(i8 | 1), interfaceC5040a, c5155q3, c7735n, z8);
                                    break;
                                default:
                                    AbstractC6437i.m11042r(AbstractC5157r.m8587h0(i8 | 1), interfaceC5040a, c5155q3, c7735n, z8);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC5040a2 = interfaceC5040a;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m507h);
            }
            C5130d0 c5130d0 = (C5130d0) m507h;
            c5155q2.m8536q(false);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q2, 5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C8204q3(interfaceC5122Z, null);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q2, m7229o);
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C5273I1(c5130d0, 3);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC3489c.m6447a(true, (InterfaceC5040a) m8497O3, c5155q2, 54, 0);
            InterfaceC7738q m13361d = AbstractC7739r.m13361d(AbstractC6079e.f24408c, 2.0f);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(5004770);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = new C8224s3(c5130d0, null);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m595a = AbstractC0276G.m595a(m13361d, c0900b, (InterfaceC5044e) m8497O4);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m595a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC6063a.m10171d(((Boolean) interfaceC5122Z.getValue()).booleanValue(), AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31602p), 12, 0.0f, 0.0f, 0.0f, 14), AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC6929b.m12224b(-1696044707, new C3963v0(13, interfaceC5040a2), c5155q2), c5155q2, 200064, 16);
            c5155q2 = c5155q;
            AbstractC6063a.m10171d(((Boolean) interfaceC5122Z.getValue()).booleanValue(), AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31600n), 0.0f, 24, 0.0f, 0.0f, 13), AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC8230t.f35305a, c5155q2, 200064, 16);
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i12 = 1;
            final InterfaceC5040a interfaceC5040a3 = interfaceC5040a2;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: i5.p3
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    int i112 = i12;
                    C5155q c5155q3 = (C5155q) obj;
                    ((Integer) obj2).getClass();
                    switch (i112) {
                        case 0:
                            AbstractC6437i.m11042r(AbstractC5157r.m8587h0(i8 | 1), interfaceC5040a3, c5155q3, interfaceC7738q2, z8);
                            break;
                        default:
                            AbstractC6437i.m11042r(AbstractC5157r.m8587h0(i8 | 1), interfaceC5040a3, c5155q3, interfaceC7738q2, z8);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: s */
    public static final void m11043s(final String str, final long j8, final long j9, C10548x c10548x, C5155q c5155q, final int i8, final int i9) {
        int i10;
        C10548x c10548x2;
        int i11;
        C5155q c5155q2;
        final C10548x c10548x3;
        c5155q.m8509a0(-195508308);
        if ((i8 & 48) == 0) {
            i10 = i8 | (c5155q.m8518f(j8) ? 32 : 16);
        } else {
            i10 = i8;
        }
        int i12 = i10 | (c5155q.m8518f(j9) ? 256 : 128);
        int i13 = i9 & 8;
        if (i13 != 0) {
            i11 = i12 | 3072;
            c10548x2 = c10548x;
        } else {
            c10548x2 = c10548x;
            i11 = i12 | (c5155q.m8520g(c10548x2) ? 2048 : 1024);
        }
        if ((i11 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
            c10548x3 = c10548x2;
        } else {
            C10548x c10548x4 = i13 != 0 ? null : c10548x2;
            C1522f m3266b = AbstractC1523g.m3266b(99);
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, m3266b), j8, m3266b);
            if (c10548x4 != null) {
                interfaceC7738q = AbstractC10102f.m16044K(interfaceC7738q, 1, c10548x4.f44723a, m3266b);
            }
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10176b.mo483j(interfaceC7738q), 14, 7);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i14 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC4237E3.m7395b(str, null, j9, 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 196614 | (i11 & 896), 0, 65498);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c10548x3 = c10548x4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: f5.G1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    String str2 = str;
                    C10548x c10548x5 = c10548x3;
                    AbstractC6437i.m11043s(str2, j8, j9, c10548x5, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: t */
    public static final void m11044t(C7735n c7735n, C5155q c5155q, int i8) {
        C1386i c1386i;
        C1388j c1388j;
        C1386i c1386i2;
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-690682125);
        if (((i8 | 6) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C7503i c7503i = (C7503i) c5155q2.m8530l(AbstractC7502h.f30947a);
            C4370i0 c4370i0 = c7503i.f30948a;
            C1522f m3266b = AbstractC1523g.m3266b(16);
            float f8 = 6;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, f8, 1), m3266b);
            long j8 = c4370i0.f16753I;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, m3266b);
            float f9 = 1;
            long j9 = c7503i.f30950c;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC10102f.m16044K(m10176b, f9, j9, m3266b), 14);
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C7264h0(20);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AtomicInteger atomicInteger = AbstractC3225m.f11625a;
            InterfaceC7738q mo483j = m10197h.mo483j(new ClearAndSetSemanticsElement((InterfaceC5042c) m8497O));
            C0230g m577h = AbstractC0240l.m577h(12);
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(m577h, c7728g, c5155q2, 6);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i3 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m591a);
            C1386i c1386i4 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i5);
            }
            C1386i c1386i6 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q2, 6);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n3);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c2);
            m11043s("Play", c4370i0.f16768a, c4370i0.f16769b, null, c5155q2, 6, 8);
            m11043s("Save", c4370i0.f16770c, c4370i0.f16771d, null, c5155q, 6, 8);
            m11043s("Sub", c4370i0.f16775h, c4370i0.f16776i, null, c5155q, 6, 8);
            m11043s("Dub", C10548x.f44720h, c4370i0.f16786s, new C10548x(c7503i.f30951d), c5155q, 54, 0);
            c5155q.m8536q(true);
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(3), c7728g, c5155q, 6);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, c7735n3);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q, m591a2);
            AbstractC5157r.m8579d0(c1386i4, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                c1386i = c1386i5;
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
            } else {
                c1386i = c1386i5;
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q, m13360c3);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C1386i c1386i7 = c1386i;
            AbstractC4237E3.m7395b("Episode 12 · The Journey Continues", null, c4370i0.f16784q, 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16150k, c5155q, 196614, 0, 65498);
            AbstractC4237E3.m7395b("24 min · Sub and dub", null, c4370i0.f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, 6, 0, 65530);
            AbstractC4237E3.m7395b("Aired 2 days ago", null, c7503i.f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, 6, 0, 65530);
            C5155q c5155q3 = c5155q;
            C7735n c7735n4 = c7735n3;
            float f10 = 4;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(AbstractC6075a.m10201l(c7735n4, 0.0f, f8, 0.0f, 0.0f, 13), 1.0f), f10);
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(m10216g, c1522f);
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, c7503i.f30953f, c2792a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i12 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m10176b2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c1388j = c1388j2;
                c5155q3.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q3, m587e);
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m8533n4);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i12))) {
                c1386i2 = c1386i7;
                AbstractC10303E.m16437A(i12, c5155q3, i12, c1386i2);
            } else {
                c1386i2 = c1386i7;
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q3, m13360c4);
            InterfaceC7738q m16047N3 = AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n4, 0.62f), f10), c1522f);
            long j10 = c4370i0.f16768a;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N3, j10, c2792a), c5155q3, 0);
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31609w, c5155q3, 54);
            int i13 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n5 = c5155q3.m8533n();
            InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q3, c7735n4);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q3, m589b2);
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m8533n5);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q3, i13, c1386i2);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q3, m13360c5);
            c5155q3.m8506Y(1375414722);
            Iterator it = AbstractC1148q.m2345h0(new C10548x(c4370i0.f16781n), new C10548x(j8), new C10548x(c4370i0.f16750F), new C10548x(c4370i0.f16751G), new C10548x(c4370i0.f16752H)).iterator();
            while (it.hasNext()) {
                long j11 = ((C10548x) it.next()).f44723a;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                AbstractC0254s.m583a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 22), AbstractC1523g.m3266b(f8)), j11, c2792a), f9, j9, AbstractC1523g.m3266b(f8)), c5155q3, 0);
            }
            c5155q3.m8536q(false);
            c5155q3.m8506Y(1375428389);
            Iterator it2 = AbstractC1148q.m2345h0(new C10548x(j10), new C10548x(c4370i0.f16773f), new C10548x(c4370i0.f16777j), new C10548x(c4370i0.f16790w)).iterator();
            while (it2.hasNext()) {
                C5155q c5155q4 = c5155q3;
                m11045u(((C10548x) it2.next()).f44723a, AbstractC6075a.m10201l(c7735n4, 2, 0.0f, 0.0f, 0.0f, 14), c5155q4, 48, 0);
                c5155q3 = c5155q4;
                c7735n4 = c7735n4;
            }
            c5155q2 = c5155q3;
            AbstractC5147m.m8422A(c5155q2, false, true, true);
            c7735n2 = c7735n4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3797K2(c7735n2, i8, 8);
        }
    }

    /* renamed from: u */
    public static final void m11045u(long j8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        c5155q.m8509a0(-847072270);
        int i10 = (c5155q.m8518f(j8) ? 4 : 2) | i8;
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(interfaceC7738q, 18);
            C1522f c1522f = AbstractC1523g.f5359a;
            AbstractC0254s.m583a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10221l, c1522f), j8, AbstractC10513V.f44630a), 1, ((C7503i) c5155q.m8530l(AbstractC7502h.f30947a)).f30951d, c1522f), c5155q, 0);
        }
        InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7201F1(j8, interfaceC7738q2, i8, i9);
        }
    }

    /* renamed from: v */
    public static final void m11046v(C0911j c0911j, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, int i9) {
        LocalDate m15191v;
        if (i9 != ((Number) c0911j.f3269n).intValue()) {
            List<C9243b5> list = (List) interfaceC5122Z.getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (C9243b5 c9243b5 : list) {
                    if (c9243b5.f38964a == i9 && (m15191v = AbstractC9053G4.m15191v(c9243b5.f38967d)) != null && m15191v.isAfter(LocalDate.now())) {
                        return;
                    }
                }
            }
            C9443w5 c9443w5 = C9443w5.f39873a;
            c9181u7.m15319p(new C9101L7(i8, C9443w5.m15666i(((Number) c0911j.f3268m).intValue(), i9)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11047w(InterfaceC11945D0 interfaceC11945D0, float f8, InterfaceC11325B interfaceC11325B, AbstractC3097c abstractC3097c) {
        C12011h0 c12011h0;
        int i8;
        C5454u c5454u;
        if (abstractC3097c instanceof C12011h0) {
            c12011h0 = (C12011h0) abstractC3097c;
            int i9 = c12011h0.f50702r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12011h0.f50702r = i9 - Integer.MIN_VALUE;
                Object obj = c12011h0.f50701q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c12011h0.f50702r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5454u c5454u2 = new C5454u();
                    InterfaceC5044e c12014i0 = new C12014i0(f8, interfaceC11325B, c5454u2, null);
                    c12011h0.f50700p = c5454u2;
                    c12011h0.f50702r = 1;
                    if (interfaceC11945D0.mo961c(EnumC11677k0.f49443m, c12014i0, c12011h0) == obj2) {
                        return obj2;
                    }
                    c5454u = c5454u2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5454u = c12011h0.f50700p;
                    AbstractC4759u.m7881Y(obj);
                }
                return new Float(c5454u.f22110m);
            }
        }
        c12011h0 = new C12011h0(abstractC3097c);
        Object obj3 = c12011h0.f50701q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c12011h0.f50702r;
        if (i8 != 0) {
        }
        return new Float(c5454u.f22110m);
    }

    /* renamed from: x */
    public static List m11048x(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new C10060b(0, iArr.length, iArr);
    }

    /* renamed from: y */
    public static void m11049y(long j8, String str) {
        if (j8 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j8 + ") must be >= 0");
    }

    /* renamed from: z */
    public static int m11050z(long j8) {
        int i8 = (int) j8;
        AbstractC3487a.m6349p(j8, "Out of range: %s", ((long) i8) == j8);
        return i8;
    }

    public String toString() {
        switch (this.f25962m) {
            case 1:
                return ((ScheduledFutureC6638R1) this).f26877z.toString();
            default:
                return super.toString();
        }
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: b */
    public void mo1265b() {
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: d */
    public void mo1266d() {
    }
}
