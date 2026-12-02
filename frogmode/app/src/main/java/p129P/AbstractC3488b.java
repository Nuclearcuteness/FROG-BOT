package p129P;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C6180C;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import p004A3.C0143q;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p009B0.C0298o;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0861w;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p085J7.AbstractC1965l;
import p090K3.C1992i;
import p100L4.C2792A;
import p100L4.C2880c2;
import p109M4.C3019O;
import p117N4.C3172c;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p137Q0.C3620a;
import p141Q4.AbstractC3692p;
import p141Q4.C3681e;
import p141Q4.C3684h;
import p141Q4.C3686j;
import p141Q4.C3687k;
import p141Q4.C3693q;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3799L0;
import p150R4.C3787I0;
import p150R4.C3840V2;
import p150R4.C3888g0;
import p150R4.C3922n;
import p150R4.C3933p0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p166T3.AbstractC4509j;
import p166T3.C4486B;
import p166T3.C4491G;
import p166T3.C4502c;
import p166T3.C4508i;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.AbstractC4756r;
import p174U3.C4737J;
import p174U3.C4743e;
import p174U3.C4757s;
import p174U3.InterfaceC4745g;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p180V0.InterfaceC4859h;
import p184V4.C5026w0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p198X0.AbstractC5610d;
import p198X0.C5608b;
import p207Y0.C5712c;
import p213Y6.AbstractC5779a;
import p215Z0.C5785a;
import p235b1.C6307i;
import p244c1.AbstractC6453h;
import p244c1.C6449d;
import p244c1.C6459n;
import p244c1.C6460o;
import p244c1.C6461p;
import p244c1.InterfaceC6447b;
import p247c4.C6494c;
import p247c4.C6501j;
import p247c4.C6505n;
import p247c4.C6516y;
import p251d.C6801k;
import p253d1.AbstractC6820b;
import p253d1.InterfaceC6819a;
import p256d4.AbstractC6842i;
import p256d4.C6841h;
import p260e.AbstractC6920h;
import p260e.C6913a;
import p260e.C6914b;
import p260e.C6915c;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p268f0.AbstractC7073o;
import p275f7.AbstractC7326b;
import p275f7.C7325a;
import p275f7.EnumC7327c;
import p276g.InterfaceC7338i;
import p282g5.AbstractC7501g;
import p287h1.AbstractC7533g;
import p287h1.C7529c;
import p287h1.C7532f;
import p287h1.C7534h;
import p287h1.InterfaceC7535i;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p313j7.C8947e;
import p313j7.C8950h;
import p313j7.C8957o;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8951i;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p380r4.C10780g;
import p380r4.C10781h;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;
import p399u.AbstractC11155I;
import p407v.AbstractC11375i;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11434m;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;

/* renamed from: P.b */
/* loaded from: classes.dex */
public abstract class AbstractC3488b {

    /* renamed from: a */
    public static C11428g f12664a;

    /* renamed from: b */
    public static C11428g f12665b;

    /* renamed from: c */
    public static C11428g f12666c;

    /* renamed from: d */
    public static C11428g f12667d;

    /* renamed from: A */
    public static final float m6360A(C0799B c0799b, double d8) {
        if (c0799b == null) {
            return 0.0f;
        }
        if (c0799b.f2871k.contains(Double.valueOf(d8))) {
            return 1.0f;
        }
        C0861w m1844j = AbstractC0802E.m1844j(c0799b, d8);
        if (m1844j == null || m1844j.m1929a() <= 0) {
            return 0.0f;
        }
        return AbstractC3487a.m6300D(m1844j.m1930b() / m1844j.m1929a(), 0.0f, 1.0f);
    }

    /* renamed from: B */
    public static String m6361B(List list, String str, C0298o c0298o, int i8) {
        if ((i8 & 1) != 0) {
            str = ", ";
        }
        if ((i8 & 32) != 0) {
            c0298o = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            i9++;
            if (i9 > 1) {
                sb.append((CharSequence) str);
            }
            if (c0298o != null) {
                c0298o.mo350c(obj);
                throw null;
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    /* renamed from: C */
    public static final Serializable m6362C(byte b8, DataInputStream dataInputStream) {
        if (b8 == 0) {
            return null;
        }
        if (b8 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b8 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b8 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b8 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b8 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b8 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b8 == 7) {
            return dataInputStream.readUTF();
        }
        int i8 = 0;
        if (b8 == 8) {
            int readInt = dataInputStream.readInt();
            ?? r02 = new Boolean[readInt];
            while (i8 < readInt) {
                r02[i8] = Boolean.valueOf(dataInputStream.readBoolean());
                i8++;
            }
            return r02;
        }
        if (b8 == 9) {
            int readInt2 = dataInputStream.readInt();
            ?? r03 = new Byte[readInt2];
            while (i8 < readInt2) {
                r03[i8] = Byte.valueOf(dataInputStream.readByte());
                i8++;
            }
            return r03;
        }
        if (b8 == 10) {
            int readInt3 = dataInputStream.readInt();
            ?? r04 = new Integer[readInt3];
            while (i8 < readInt3) {
                r04[i8] = Integer.valueOf(dataInputStream.readInt());
                i8++;
            }
            return r04;
        }
        if (b8 == 11) {
            int readInt4 = dataInputStream.readInt();
            ?? r05 = new Long[readInt4];
            while (i8 < readInt4) {
                r05[i8] = Long.valueOf(dataInputStream.readLong());
                i8++;
            }
            return r05;
        }
        if (b8 == 12) {
            int readInt5 = dataInputStream.readInt();
            ?? r06 = new Float[readInt5];
            while (i8 < readInt5) {
                r06[i8] = Float.valueOf(dataInputStream.readFloat());
                i8++;
            }
            return r06;
        }
        if (b8 == 13) {
            int readInt6 = dataInputStream.readInt();
            ?? r07 = new Double[readInt6];
            while (i8 < readInt6) {
                r07[i8] = Double.valueOf(dataInputStream.readDouble());
                i8++;
            }
            return r07;
        }
        if (b8 != 14) {
            throw new IllegalStateException(AbstractC10303E.m16467u(b8, "Unsupported type "));
        }
        int readInt7 = dataInputStream.readInt();
        ?? r12 = new String[readInt7];
        while (i8 < readInt7) {
            String readUTF = dataInputStream.readUTF();
            if (AbstractC5444k.m9023c(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                readUTF = null;
            }
            r12[i8] = readUTF;
            i8++;
        }
        return r12;
    }

    /* renamed from: D */
    public static final byte[] m6363D(C6841h c6841h) {
        AbstractC5444k.m9028h(c6841h, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = c6841h.f27382a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] m12163e = AbstractC6842i.m12163e(networkRequest);
                int[] m12162d = AbstractC6842i.m12162d(networkRequest);
                objectOutputStream.writeInt(m12163e.length);
                for (int i8 : m12163e) {
                    objectOutputStream.writeInt(i8);
                }
                objectOutputStream.writeInt(m12162d.length);
                for (int i9 : m12162d) {
                    objectOutputStream.writeInt(i9);
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC5444k.m9027g(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: E */
    public static final C11428g m6364E() {
        C11428g c11428g = f12664a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(16.59f, 8.59f));
        arrayList.add(new C11435n(12.0f, 13.17f));
        arrayList.add(new C11435n(7.41f, 8.59f));
        arrayList.add(new C11435n(6.0f, 10.0f));
        arrayList.add(new C11443v(6.0f, 6.0f));
        arrayList.add(new C11443v(6.0f, -6.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12664a = m18651b;
        return m18651b;
    }

    /* renamed from: F */
    public static final C11428g m6365F() {
        C11428g c11428g = f12665b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(10.0f, 20.0f);
        c5144k0.m8421y(-6.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(5.0f);
        c5144k0.m8421y(-8.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8411o(12.0f, 3.0f);
        c5144k0.m8411o(2.0f, 12.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8421y(8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12665b = m18651b;
        return m18651b;
    }

    /* renamed from: G */
    public static final C11428g m6366G() {
        C11428g c11428g = f12666c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        long j8 = C10548x.f44714b;
        C10525d0 c10525d0 = new C10525d0(j8);
        C5144k0 m504e = AbstractC0203L.m504e(11.99f, 2.0f);
        m504e.m8406j(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        m504e.m8415s(4.47f, 10.0f, 9.99f, 10.0f);
        m504e.m8406j(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        m504e.m8414r(17.52f, 2.0f, 11.99f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 20.0f);
        m504e.m8407k(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        m504e.m8415s(3.58f, -8.0f, 8.0f, -8.0f);
        m504e.m8415s(8.0f, 3.58f, 8.0f, 8.0f);
        m504e.m8415s(-3.58f, 8.0f, -8.0f, 8.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C10525d0 c10525d02 = new C10525d0(j8);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(12.5f, 7.0f));
        arrayList.add(new C11434m(11.0f));
        arrayList.add(new C11411A(6.0f));
        arrayList.add(new C11443v(5.25f, 3.15f));
        arrayList.add(new C11443v(0.75f, -1.23f));
        arrayList.add(new C11443v(-4.5f, -2.67f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d02);
        C11428g m18651b = c11427f.m18651b();
        f12666c = m18651b;
        return m18651b;
    }

    /* renamed from: H */
    public static final long m6367H(double d8) {
        return m6380U((float) d8, 4294967296L);
    }

    /* renamed from: I */
    public static final long m6368I(int i8) {
        return m6380U(i8, 4294967296L);
    }

    /* renamed from: J */
    public static final C11428g m6369J() {
        C11428g c11428g = f12667d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(12.0f, 17.27f);
        c5144k0.m8411o(18.18f, 21.0f);
        c5144k0.m8412p(-1.64f, -7.03f);
        c5144k0.m8411o(22.0f, 9.24f);
        c5144k0.m8412p(-7.19f, -0.61f);
        c5144k0.m8411o(12.0f, 2.0f);
        c5144k0.m8411o(9.19f, 8.63f);
        c5144k0.m8411o(2.0f, 9.24f);
        c5144k0.m8412p(5.46f, 4.73f);
        c5144k0.m8411o(5.82f, 21.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f12667d = m18651b;
        return m18651b;
    }

    /* renamed from: K */
    public static final int m6370K(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Could not convert ", i8, " to BackoffPolicy"));
    }

    /* renamed from: L */
    public static final int m6371L(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        if (i8 == 2) {
            return 3;
        }
        if (i8 == 3) {
            return 4;
        }
        if (i8 == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT < 30 || i8 != 5) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Could not convert ", i8, " to NetworkType"));
        }
        return 6;
    }

    /* renamed from: M */
    public static final int m6372M(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Could not convert ", i8, " to OutOfQuotaPolicy"));
    }

    /* renamed from: N */
    public static final EnumC4493I m6373N(int i8) {
        if (i8 == 0) {
            return EnumC4493I.f17389m;
        }
        if (i8 == 1) {
            return EnumC4493I.f17390n;
        }
        if (i8 == 2) {
            return EnumC4493I.f17391o;
        }
        if (i8 == 3) {
            return EnumC4493I.f17392p;
        }
        if (i8 == 4) {
            return EnumC4493I.f17393q;
        }
        if (i8 == 5) {
            return EnumC4493I.f17394r;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Could not convert ", i8, " to State"));
    }

    /* renamed from: O */
    public static final boolean m6374O(String str) {
        return AbstractC7056w.m12384B0(str, "MOVIE", true);
    }

    /* renamed from: P */
    public static final boolean m6375P(long j8) {
        C6461p[] c6461pArr = C6460o.f26003b;
        return (j8 & 1095216660480L) == 0;
    }

    /* renamed from: Q */
    public static final C4486B m6376Q(final C4491G c4491g, final String str, final Executor executor, final InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(c4491g, "tracer");
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(executor, "executor");
        final C6180C c6180c = new C6180C(0);
        return new C4486B(c6180c, AbstractC3489c.m6443W(new InterfaceC7535i() { // from class: T3.C
            @Override // p287h1.InterfaceC7535i
            /* renamed from: h */
            public final Object mo91h(final C7534h c7534h) {
                final InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
                final C6180C c6180c2 = c6180c;
                final C4491G c4491g2 = c4491g;
                final String str2 = str;
                executor.execute(new Runnable() { // from class: T3.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str2;
                        InterfaceC5040a interfaceC5040a3 = interfaceC5040a2;
                        C6180C c6180c3 = c6180c2;
                        C7534h c7534h2 = c7534h;
                        C4491G c4491g3 = C4491G.this;
                        c4491g3.getClass();
                        boolean m9563D = AbstractC5779a.m9563D();
                        if (m9563D) {
                            try {
                                c4491g3.getClass();
                                AbstractC5444k.m9028h(str3, "label");
                                Trace.beginSection(AbstractC5779a.m9581Y(str3));
                            } finally {
                                if (m9563D) {
                                    Trace.endSection();
                                }
                            }
                        }
                        try {
                            interfaceC5040a3.mo15a();
                            C4485A c4485a = C4486B.f17372b;
                            c6180c3.m10562c(c4485a);
                            c7534h2.m13049a(c4485a);
                        } catch (Throwable th) {
                            c6180c3.m10562c(new C4524y(th));
                            c7534h2.m13050b(th);
                        }
                    }
                });
                return C0900B.f3255a;
            }
        }));
    }

    /* renamed from: R */
    public static final C6505n m6377R(InterfaceC5044e interfaceC5044e, InterfaceC5042c interfaceC5042c) {
        C0143q c0143q = new C0143q(interfaceC5044e);
        AbstractC5433A.m9010d(1, interfaceC5042c);
        C6505n c6505n = AbstractC7073o.f28434a;
        return new C6505n(c0143q, interfaceC5042c);
    }

    /* renamed from: S */
    public static final void m6378S(Context context) {
        String str;
        Map map;
        String str2;
        String str3;
        File file;
        String[] strArr;
        AbstractC5444k.m9028h(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        AbstractC5444k.m9027g(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23 || !databasePath.exists()) {
            return;
        }
        C4521v m7575e = C4521v.m7575e();
        str = AbstractC4756r.f18813a;
        m7575e.m7577a(str, "Migrating WorkDatabase to the no-backup directory");
        if (i8 >= 23) {
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            AbstractC5444k.m9027g(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            if (i8 < 23) {
                file = context.getDatabasePath("androidx.work.workdb");
                AbstractC5444k.m9027g(file, "context.getDatabasePath(WORK_DATABASE_NAME)");
            } else {
                file = new File(AbstractC1965l.m4127x(context), "androidx.work.workdb");
            }
            strArr = AbstractC4756r.f18814b;
            int m2224c0 = AbstractC1125G.m2224c0(strArr.length);
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
            for (String str4 : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str4), new File(file.getPath() + str4));
            }
            map = AbstractC1125G.m2230i0(linkedHashMap, new C0911j(databasePath2, file));
        } else {
            map = C1119A.f3913m;
        }
        for (Map.Entry entry : map.entrySet()) {
            File file2 = (File) entry.getKey();
            File file3 = (File) entry.getValue();
            if (file2.exists()) {
                if (file3.exists()) {
                    C4521v m7575e2 = C4521v.m7575e();
                    str3 = AbstractC4756r.f18813a;
                    m7575e2.m7582h(str3, "Over-writing contents of " + file3);
                }
                String str5 = file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed";
                C4521v m7575e3 = C4521v.m7575e();
                str2 = AbstractC4756r.f18813a;
                m7575e3.m7577a(str2, str5);
            }
        }
    }

    /* renamed from: T */
    public static final int m6379T(int i8) {
        AbstractC5147m.m8455z(i8, "networkType");
        int m18602c = AbstractC11375i.m18602c(i8);
        if (m18602c == 0) {
            return 0;
        }
        int i9 = 1;
        if (m18602c != 1) {
            i9 = 2;
            if (m18602c != 2) {
                i9 = 3;
                if (m18602c != 3) {
                    i9 = 4;
                    if (m18602c != 4) {
                        if (Build.VERSION.SDK_INT >= 30 && i8 == 6) {
                            return 5;
                        }
                        throw new IllegalArgumentException("Could not convert " + AbstractC0203L.m498C(i8) + " to int");
                    }
                }
            }
        }
        return i9;
    }

    /* renamed from: U */
    public static final long m6380U(float f8, long j8) {
        long floatToIntBits = j8 | (Float.floatToIntBits(f8) & 4294967295L);
        C6461p[] c6461pArr = C6460o.f26003b;
        return floatToIntBits;
    }

    /* renamed from: V */
    public static final long m6381V(String str) {
        char charAt;
        int length = str.length();
        int i8 = (length <= 0 || !AbstractC7049p.m12341P0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i8 > 16) {
            int i9 = i8;
            while (true) {
                if (i8 < length) {
                    char charAt2 = str.charAt(i8);
                    if (charAt2 != '0') {
                        if ('1' > charAt2 || charAt2 >= ':') {
                            break;
                        }
                    } else if (i9 == i8) {
                        i9++;
                    }
                    i8++;
                } else if (length - i9 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!AbstractC7056w.m12391I0(str, "+", false) || length <= 1 || '0' > (charAt = str.charAt(1)) || charAt >= ':') ? Long.parseLong(str) : Long.parseLong(AbstractC7049p.m12343R0(1, str));
    }

    /* renamed from: Y */
    public static final C6922j m6382Y(AbstractC3487a abstractC3487a, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        Object c6914b;
        AbstractC3487a abstractC3487a2;
        c5155q.m8507Z(-1408504823);
        AbstractC5157r.m8571Z(abstractC3487a, c5155q);
        InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
        String str = (String) AbstractC3489c.m6472m0(new Object[0], null, C6915c.f27733o, c5155q, 3072, 6);
        C5173z c5173z = AbstractC6920h.f27745a;
        c5155q.m8507Z(1418020823);
        InterfaceC7338i interfaceC7338i = (InterfaceC7338i) c5155q.m8530l(AbstractC6920h.f27745a);
        if (interfaceC7338i == null) {
            Object obj = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            while (true) {
                if (!(obj instanceof ContextWrapper)) {
                    obj = null;
                    break;
                }
                if (obj instanceof InterfaceC7338i) {
                    break;
                }
                obj = ((ContextWrapper) obj).getBaseContext();
            }
            interfaceC7338i = (InterfaceC7338i) obj;
        }
        c5155q.m8536q(false);
        if (interfaceC7338i == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        C6801k mo3760f = interfaceC7338i.mo3760f();
        c5155q.m8507Z(-1672765924);
        Object m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (m8497O == obj2) {
            m8497O = new C6913a();
            c5155q.m8525i0(m8497O);
        }
        C6913a c6913a = (C6913a) m8497O;
        c5155q.m8536q(false);
        c5155q.m8507Z(-1672765850);
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj2) {
            m8497O2 = new C6922j(c6913a);
            c5155q.m8525i0(m8497O2);
        }
        C6922j c6922j = (C6922j) m8497O2;
        c5155q.m8536q(false);
        c5155q.m8507Z(-1672765582);
        boolean m8520g = c5155q.m8520g(c6913a) | c5155q.m8520g(mo3760f) | c5155q.m8520g(str) | c5155q.m8520g(abstractC3487a) | c5155q.m8520g(m8571Z);
        Object m8497O3 = c5155q.m8497O();
        if (m8520g || m8497O3 == obj2) {
            abstractC3487a2 = abstractC3487a;
            c6914b = new C6914b(c6913a, mo3760f, str, abstractC3487a2, m8571Z);
            c5155q.m8525i0(c6914b);
        } else {
            c6914b = m8497O3;
            abstractC3487a2 = abstractC3487a;
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8580e(mo3760f, str, abstractC3487a2, (InterfaceC5042c) c6914b, c5155q);
        c5155q.m8536q(false);
        return c6922j;
    }

    /* renamed from: Z */
    public static final float m6383Z(long j8, float f8, InterfaceC6447b interfaceC6447b) {
        float m11153c;
        long m11152b = C6460o.m11152b(j8);
        if (C6461p.m11155a(m11152b, 4294967296L)) {
            if (interfaceC6447b.mo625p() <= 1.05d) {
                return interfaceC6447b.mo613V(j8);
            }
            m11153c = C6460o.m11153c(j8) / C6460o.m11153c(interfaceC6447b.mo616c0(f8));
        } else {
            if (!C6461p.m11155a(m11152b, 8589934592L)) {
                return Float.NaN;
            }
            m11153c = C6460o.m11153c(j8);
        }
        return m11153c * f8;
    }

    /* renamed from: a */
    public static C8947e m6384a(int i8, int i9, EnumC8943a enumC8943a) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        if ((i9 & 2) != 0) {
            enumC8943a = EnumC8943a.f37468m;
        }
        if (i8 == -2) {
            if (enumC8943a != EnumC8943a.f37468m) {
                return new C8957o(1, enumC8943a);
            }
            InterfaceC8951i.f37513i.getClass();
            return new C8947e(C8950h.f37512b);
        }
        if (i8 != -1) {
            return i8 != 0 ? i8 != Integer.MAX_VALUE ? enumC8943a == EnumC8943a.f37468m ? new C8947e(i8) : new C8957o(i8, enumC8943a) : new C8947e(Integer.MAX_VALUE) : enumC8943a == EnumC8943a.f37468m ? new C8947e(0) : new C8957o(1, enumC8943a);
        }
        if (enumC8943a == EnumC8943a.f37468m) {
            return new C8957o(1, EnumC8943a.f37469n);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    /* renamed from: a0 */
    public static final void m6385a0(Spannable spannable, long j8, int i8, int i9) {
        if (j8 != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC10513V.m16884E(j8)), i8, i9, 33);
        }
    }

    /* renamed from: b */
    public static final void m6386b(final int i8, C5155q c5155q, final String str, final boolean z8) {
        C6076b c6076b = C6076b.f24403a;
        c5155q.m8509a0(1947470445);
        int i9 = (c5155q.m8522h(z8) ? 32 : 16) | i8 | (c5155q.m8520g(str) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC3487a.m6308M(context);
                c5155q.m8525i0(m8497O);
            }
            Object obj2 = (Activity) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1633490746);
            boolean z9 = (i9 & 112) == 32;
            Object m8497O2 = c5155q.m8497O();
            if (z9 || m8497O2 == obj) {
                m8497O2 = new C3686j(z8, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            int i10 = (i9 >> 3) & 14;
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            Long l8 = (Long) interfaceC5122Z.getValue();
            c5155q.m8506Y(5004770);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C3687k(interfaceC5122Z, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, l8);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(obj2);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i || m8497O4 == obj) {
                m8497O4 = new C3684h(obj2, 0, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(z8, (InterfaceC5040a) m8497O4, c5155q, i10, 0);
            AbstractC6063a.m10171d(((Long) interfaceC5122Z.getValue()) != null, AbstractC6075a.m10201l(c6076b.mo590a(C7735n.f31624m, C7723b.f31606t), 0.0f, 0.0f, 0.0f, 48, 7), AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC6929b.m12224b(-1729174891, new C5026w0(2, str), c5155q), c5155q, 200064, 16);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, str, i8) { // from class: Q4.i

                /* renamed from: m */
                public final /* synthetic */ boolean f13387m;

                /* renamed from: n */
                public final /* synthetic */ String f13388n;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    AbstractC3488b.m6386b(AbstractC5157r.m8587h0(7), (C5155q) obj3, this.f13388n, this.f13387m);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b0 */
    public static final void m6387b0(Spannable spannable, long j8, InterfaceC6447b interfaceC6447b, int i8, int i9) {
        long m11152b = C6460o.m11152b(j8);
        if (C6461p.m11155a(m11152b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(AbstractC5779a.m9570M(interfaceC6447b.mo613V(j8)), false), i8, i9, 33);
        } else if (C6461p.m11155a(m11152b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C6460o.m11153c(j8)), i8, i9, 33);
        }
    }

    /* renamed from: c */
    public static final C6449d m6388c(Context context) {
        float f8 = context.getResources().getConfiguration().fontScale;
        float f9 = context.getResources().getDisplayMetrics().density;
        InterfaceC6819a m12140a = AbstractC6820b.m12140a(f8);
        if (m12140a == null) {
            m12140a = new C6459n(f8);
        }
        return new C6449d(f9, f8, m12140a);
    }

    /* renamed from: c0 */
    public static final void m6389c0(Spannable spannable, C5608b c5608b, int i8, int i9) {
        Object localeSpan;
        if (c5608b != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                localeSpan = C5785a.f22900a.m9608a(c5608b);
            } else {
                localeSpan = new LocaleSpan((c5608b.f22429m.isEmpty() ? AbstractC5610d.f22431a.mo9000z().m9236a() : c5608b.m9236a()).f22427a);
            }
            spannable.setSpan(localeSpan, i8, i9, 33);
        }
    }

    /* renamed from: d */
    public static final long m6390d(float f8, float f9) {
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }

    /* renamed from: d0 */
    public static final byte[] m6391d0(Set set) {
        AbstractC5444k.m9028h(set, "triggers");
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C4502c c4502c = (C4502c) it.next();
                    objectOutputStream.writeUTF(c4502c.m7555a().toString());
                    objectOutputStream.writeBoolean(c4502c.m7556b());
                }
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC5444k.m9027g(byteArray, "outputStream.toByteArray()");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6392e(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        int i10;
        boolean z9;
        boolean z10;
        boolean z11;
        InterfaceC7738q interfaceC7738q2;
        C5154p0 m8541v;
        c5155q.m8509a0(-860890089);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i12 = i9 & 2;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            z9 = z8;
            i10 |= c5155q.m8522h(z9) ? 32 : 16;
            if ((i10 & 19) == 18 || !c5155q.m8487E()) {
                InterfaceC7738q interfaceC7738q3 = i11 == 0 ? C7735n.f31624m : interfaceC7738q;
                z10 = i12 == 0 ? false : z9;
                C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                long j8 = ((C4370i0) c5155q.m8530l(c5115v0)).f16778k;
                long m6368I = !z10 ? m6368I(8) : m6368I(9);
                long m6368I2 = m6368I(z10 ? 9 : 10);
                C4871t c4871t = C4871t.f19476w;
                float f8 = 4;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q3, AbstractC1523g.m3266b(f8)), C10548x.m17061c(0.96f, ((C4370i0) c5155q.m8530l(c5115v0)).f16777j), AbstractC10513V.f44630a);
                if (!z10) {
                    f8 = 6;
                }
                AbstractC4237E3.m7395b("FILLER", AbstractC6075a.m10198i(m10176b, f8, 2), j8, m6368I, c4871t, null, 0L, null, m6368I2, 0, false, 0, 0, null, null, c5155q, 196614, 0, 130000);
                z11 = z10;
                interfaceC7738q2 = interfaceC7738q3;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
                z11 = z9;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3888g0(interfaceC7738q2, z11, i8, i9, 1);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i10 & 19) == 18) {
        }
        if (i11 == 0) {
        }
        if (i12 == 0) {
        }
        C5115V0 c5115v02 = AbstractC4380k0.f16860a;
        long j82 = ((C4370i0) c5155q.m8530l(c5115v02)).f16778k;
        if (!z10) {
        }
        long m6368I22 = m6368I(z10 ? 9 : 10);
        C4871t c4871t2 = C4871t.f19476w;
        float f82 = 4;
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q3, AbstractC1523g.m3266b(f82)), C10548x.m17061c(0.96f, ((C4370i0) c5155q.m8530l(c5115v02)).f16777j), AbstractC10513V.f44630a);
        if (!z10) {
        }
        AbstractC4237E3.m7395b("FILLER", AbstractC6075a.m10198i(m10176b2, f82, 2), j82, m6368I, c4871t2, null, 0L, null, m6368I22, 0, false, 0, 0, null, null, c5155q, 196614, 0, 130000);
        z11 = z10;
        interfaceC7738q2 = interfaceC7738q3;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: e0 */
    public static final int m6393e0(EnumC4493I enumC4493I) {
        AbstractC5444k.m9028h(enumC4493I, "state");
        int ordinal = enumC4493I.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i8 = 1;
        if (ordinal != 1) {
            i8 = 2;
            if (ordinal != 2) {
                i8 = 3;
                if (ordinal != 3) {
                    i8 = 4;
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return 5;
                        }
                        throw new C0907f();
                    }
                }
            }
        }
        return i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0105, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r41.m8497O(), java.lang.Integer.valueOf(r3)) == false) goto L53;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6394f(C3172c c3172c, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        int i11;
        C5155q c5155q2;
        int i12;
        InterfaceC7738q interfaceC7738q3;
        AbstractC5444k.m9028h(c3172c, "failure");
        c5155q.m8509a0(-1509168722);
        int i13 = i8 | (c5155q.m8520g(c3172c) ? 4 : 2) | (c5155q.m8524i(interfaceC5040a) ? 32 : 16);
        int i14 = i9 & 4;
        if (i14 != 0) {
            i10 = i13 | 384;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i13 | (c5155q.m8520g(interfaceC7738q2) ? 256 : 128);
        }
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q2;
            c5155q2 = c5155q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q4 = i14 != 0 ? c7735n : interfaceC7738q2;
            c5155q.m8506Y(5004770);
            int i15 = i10 & 14;
            boolean z8 = i15 == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 1387810335, interfaceC5122Z)).booleanValue()) {
                c5155q.m8506Y(5004770);
                boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g || m8497O2 == obj) {
                    m8497O2 = new C3019O(21, interfaceC5122Z);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC3780G1.m7045y(c3172c, (InterfaceC5040a) m8497O2, null, c5155q, i15);
            }
            c5155q.m8536q(false);
            float f8 = 24;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(interfaceC7738q4.mo483j(AbstractC6079e.f24408c), f8);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O) {
                i11 = i10;
            } else {
                i11 = i10;
            }
            AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q, 48);
            int i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, c7735n);
            c5155q.m8513c0();
            InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a2);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q, i17, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            String m5554c = c3172c.m5554c();
            AbstractC5148m0 abstractC5148m0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q.m8530l(abstractC5148m0)).f16150k;
            AbstractC5148m0 abstractC5148m02 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b(m5554c, null, ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16786s, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65018);
            AbstractC4237E3.m7395b(c3172c.m5552a(), AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 0.0f, 13), C10548x.m17061c(0.6f, ((C4370i0) c5155q.m8530l(abstractC5148m02)).f16786s), 0L, null, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(abstractC5148m0)).f16154o, c5155q, 48, 0, 65464);
            c5155q2 = c5155q;
            c5155q2.m8506Y(870700220);
            if (interfaceC5040a != null) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                i12 = 4;
                AbstractC4362g2.m7466a(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n, 0.0f, 16, 0.0f, 0.0f, 13), m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7386a(c5155q2)), null, null, null, AbstractC6929b.m12224b(2077492167, new C3933p0(1, c3172c), c5155q), c5155q, ((i11 >> 3) & 14) | 805306368, 492);
                c5155q2 = c5155q;
            } else {
                i12 = 4;
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(870715297);
            if (c3172c.m5553b() != null) {
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                C4228D m6860b = m6858c2.m6860b(AbstractC4233E.m7393h(c5155q2));
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n, 0.0f, i12, 0.0f, 0.0f, 13), m6858c2, AbstractC1523g.m3266b(20), 0.0f, c5155q2, 6, 4);
                c5155q2.m8506Y(5004770);
                boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z);
                Object m8497O3 = c5155q2.m8497O();
                if (m8520g2 || m8497O3 == obj) {
                    m8497O3 = new C3019O(22, interfaceC5122Z);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                C5155q c5155q3 = c5155q2;
                AbstractC4362g2.m7470e((InterfaceC5040a) m8497O3, m6856a, false, null, m6860b, null, AbstractC3799L0.f13763a, c5155q3, 805306368, 492);
                c5155q2 = c5155q3;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
            interfaceC7738q3 = interfaceC7738q5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(c3172c, interfaceC5040a, interfaceC7738q3, i8, i9);
        }
    }

    /* renamed from: f0 */
    public static byte[] m6395f0(C4508i c4508i) {
        String str;
        AbstractC5444k.m9028h(c4508i, "data");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                HashMap hashMap = c4508i.f17453a;
                dataOutputStream.writeInt(hashMap.size());
                for (Map.Entry entry : hashMap.entrySet()) {
                    m6397g0(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                AbstractC5444k.m9027g(byteArray, "{\n                ByteAr…          }\n            }");
                return byteArray;
            } finally {
            }
        } catch (IOException e3) {
            str = AbstractC4509j.f17454a;
            C4521v.m7575e().m7580d(str, "Error in Data#toByteArray: ", e3);
            return new byte[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0051  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6396g(final int i8, final int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str) {
        int i10;
        final String str2;
        int i11;
        int i12;
        InterfaceC7738q interfaceC7738q2;
        boolean z8;
        boolean z9;
        final InterfaceC7738q interfaceC7738q3;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(755546909);
        int i13 = i9 & 1;
        if (i13 != 0) {
            i10 = i8 | 6;
        } else {
            i10 = i8 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2);
        }
        int i14 = i9 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            str2 = str;
            i10 |= c5155q2.m8520g(str2) ? 32 : 16;
            if ((i10 & 19) == 18 || !c5155q2.m8487E()) {
                C7735n c7735n = C7735n.f31624m;
                InterfaceC7738q interfaceC7738q4 = i13 == 0 ? c7735n : interfaceC7738q;
                if (i14 != 0) {
                    str2 = null;
                }
                InterfaceC7738q m13013b = AbstractC7501g.m13013b(interfaceC7738q4.mo483j(AbstractC6079e.f24408c));
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                i11 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m13013b);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                C1386i c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
                C1386i c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
                C1386i c1386i3 = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(16), C7723b.f31612z, c5155q2, 54);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
                c5155q2.m8513c0();
                InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                AbstractC3780G1.m7046z(null, 88, c5155q2, 48, 1);
                c5155q2.m8506Y(-562869216);
                if (str2 == null) {
                    C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
                    long j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                    String str3 = str2;
                    interfaceC7738q2 = interfaceC7738q5;
                    z8 = false;
                    z9 = true;
                    AbstractC4237E3.m7395b(str3, AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 40, 0.0f, 2), j8, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, c3617m, c5155q, ((i10 >> 3) & 14) | 48, 0, 65016);
                    str2 = str3;
                    c5155q2 = c5155q;
                } else {
                    interfaceC7738q2 = interfaceC7738q5;
                    z8 = false;
                    z9 = true;
                }
                AbstractC5147m.m8422A(c5155q2, z8, z9, z9);
                interfaceC7738q3 = interfaceC7738q2;
            } else {
                c5155q2.m8500S();
                interfaceC7738q3 = interfaceC7738q;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new InterfaceC5044e() { // from class: R4.J0
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                        String str4 = str2;
                        AbstractC3488b.m6396g(m8587h0, i9, (C5155q) obj, interfaceC7738q3, str4);
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        str2 = str;
        if ((i10 & 19) == 18) {
        }
        C7735n c7735n2 = C7735n.f31624m;
        if (i13 == 0) {
        }
        if (i14 != 0) {
        }
        InterfaceC7738q m13013b2 = AbstractC7501g.m13013b(interfaceC7738q4.mo483j(AbstractC6079e.f24408c));
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
        i11 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m13013b2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        C1386i c1386i5 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i5, c5155q2, m587e2);
        C1386i c1386i22 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i22, c5155q2, m8533n3);
        C1386i c1386i32 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i32);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c3);
        C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(16), C7723b.f31612z, c5155q2, 54);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, c7735n2);
        c5155q2.m8513c0();
        InterfaceC7738q interfaceC7738q52 = interfaceC7738q4;
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i5, c5155q2, m591a2);
        AbstractC5157r.m8579d0(c1386i22, c5155q2, m8533n22);
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i32);
        AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c22);
        AbstractC3780G1.m7046z(null, 88, c5155q2, 48, 1);
        c5155q2.m8506Y(-562869216);
        if (str2 == null) {
        }
        AbstractC5147m.m8422A(c5155q2, z8, z9, z9);
        interfaceC7738q3 = interfaceC7738q2;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: g0 */
    public static final void m6397g0(DataOutputStream dataOutputStream, String str, Object obj) {
        int i8;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + AbstractC5458y.m9035a(obj.getClass()).m9017c());
            }
            Object[] objArr = (Object[]) obj;
            C5438e m9035a = AbstractC5458y.m9035a(objArr.getClass());
            if (m9035a.equals(AbstractC5458y.m9035a(Boolean[].class))) {
                i8 = 8;
            } else if (m9035a.equals(AbstractC5458y.m9035a(Byte[].class))) {
                i8 = 9;
            } else if (m9035a.equals(AbstractC5458y.m9035a(Integer[].class))) {
                i8 = 10;
            } else if (m9035a.equals(AbstractC5458y.m9035a(Long[].class))) {
                i8 = 11;
            } else if (m9035a.equals(AbstractC5458y.m9035a(Float[].class))) {
                i8 = 12;
            } else if (m9035a.equals(AbstractC5458y.m9035a(Double[].class))) {
                i8 = 13;
            } else {
                if (!m9035a.equals(AbstractC5458y.m9035a(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + AbstractC5458y.m9035a(objArr.getClass()).m9016b());
                }
                i8 = 14;
            }
            dataOutputStream.writeByte(i8);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i8 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i8 == 9) {
                    Byte b8 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b8 != null ? b8.byteValue() : (byte) 0);
                } else if (i8 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i8 == 11) {
                    Long l8 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l8 != null ? l8.longValue() : 0L);
                } else if (i8 == 12) {
                    Float f8 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f8 != null ? f8.floatValue() : 0.0f);
                } else if (i8 == 13) {
                    Double d8 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d8 != null ? d8.doubleValue() : 0.0d);
                } else if (i8 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    /* renamed from: h */
    public static C3620a m6398h(String str, C3617M c3617m, long j8, InterfaceC6447b interfaceC6447b, InterfaceC4859h interfaceC4859h, int i8, int i9) {
        C1157z c1157z = C1157z.f3959m;
        return new C3620a(new C5712c(str, c3617m, c1157z, c1157z, interfaceC4859h, interfaceC6447b), i8, false, j8);
    }

    /* renamed from: h0 */
    public static final long m6399h0(long j8, EnumC7327c enumC7327c) {
        AbstractC5444k.m9028h(enumC7327c, "unit");
        EnumC7327c enumC7327c2 = EnumC7327c.f30094n;
        long m11099s = AbstractC6453h.m11099s(4611686018426999999L, enumC7327c2, enumC7327c);
        if ((-m11099s) > j8 || j8 > m11099s) {
            return m6411w(AbstractC3487a.m6303G(AbstractC6453h.m11098r(j8, enumC7327c, EnumC7327c.f30095o), -4611686018427387903L, 4611686018427387903L));
        }
        long m11099s2 = AbstractC6453h.m11099s(j8, enumC7327c, enumC7327c2) << 1;
        int i8 = C7325a.f30091p;
        int i9 = AbstractC7326b.f30093a;
        return m11099s2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6400i(final String str, final String str2, final InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d, final C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        int i10;
        InterfaceC7725d interfaceC7725d2;
        boolean z8;
        Object m8497O;
        InterfaceC5122Z m8606z;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str2, "contentDescription");
        c5155q.m8509a0(-2095055216);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i11 = i9 & 8;
        if (i11 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            interfaceC7725d2 = interfaceC7725d;
            i10 |= c5155q.m8520g(interfaceC7725d2) ? 2048 : 1024;
            if ((i8 & 24576) == 0) {
                i10 |= c5155q.m8524i(c6928a) ? 16384 : 8192;
            }
            if ((i10 & 9363) == 9362 || !c5155q.m8487E()) {
                if (i11 != 0) {
                    interfaceC7725d2 = C7723b.f31602p;
                }
                c5155q.m8506Y(5004770);
                int i12 = i10 & 14;
                z8 = i12 != 4;
                m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (!z8 || m8497O == obj) {
                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                c5155q.m8536q(false);
                m8606z = AbstractC5157r.m8606z(C2880c2.f10165R, c5155q);
                c5155q.m8506Y(991614696);
                if (((Boolean) m8606z.getValue()).booleanValue() || str == null || AbstractC7049p.m12354c1(str) || ((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c6928a.mo3i(c5155q, Integer.valueOf((i10 >> 12) & 14));
                    c5155q.m8536q(false);
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                        final int i13 = 0;
                        final InterfaceC7725d interfaceC7725d3 = interfaceC7725d2;
                        m8541v.f20721d = new InterfaceC5044e() { // from class: R4.B2
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj2, Object obj3) {
                                switch (i13) {
                                    case 0:
                                        ((Integer) obj3).getClass();
                                        int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                        C6928a c6928a2 = c6928a;
                                        AbstractC3488b.m6400i(str, str2, interfaceC7738q, interfaceC7725d3, c6928a2, (C5155q) obj2, m8587h0, i9);
                                        break;
                                    default:
                                        ((Integer) obj3).getClass();
                                        int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                        C6928a c6928a3 = c6928a;
                                        AbstractC3488b.m6400i(str, str2, interfaceC7738q, interfaceC7725d3, c6928a3, (C5155q) obj2, m8587h02, i9);
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c5155q.m8536q(false);
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q.m8506Y(5004770);
                boolean z9 = i12 == 4;
                Object m8497O2 = c5155q.m8497O();
                if (z9 || m8497O2 == obj) {
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = str;
                    c10780g.m17338b(1024, 1024);
                    c10780g.f45887g = EnumC10882d.f46285n;
                    c10780g.f45888h = AbstractC10102f.m16035C0(AbstractC1145n.m2288v0(new C3840V2[]{C3840V2.f13948a}));
                    m8497O2 = c10780g.m17337a();
                    c5155q.m8525i0(m8497O2);
                }
                C10781h c10781h = (C10781h) m8497O2;
                c5155q.m8536q(false);
                C1001N c1001n = C1029i.f3680b;
                c5155q.m8506Y(5004770);
                boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                Object m8497O3 = c5155q.m8497O();
                if (m8520g || m8497O3 == obj) {
                    m8497O3 = new C3681e(3, interfaceC5122Z);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC7585p.m13183b(c10781h, str2, interfaceC7738q, null, null, null, null, null, (InterfaceC5042c) m8497O3, interfaceC7725d2, c1001n, c5155q, (i10 & 1008) | ((i10 << 18) & 1879048192), 6, 63736);
            } else {
                c5155q.m8500S();
            }
            final InterfaceC7725d interfaceC7725d4 = interfaceC7725d2;
            C5154p0 m8541v2 = c5155q.m8541v();
            if (m8541v2 != null) {
                final int i14 = 1;
                m8541v2.f20721d = new InterfaceC5044e() { // from class: R4.B2
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj2, Object obj3) {
                        switch (i14) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                C6928a c6928a2 = c6928a;
                                AbstractC3488b.m6400i(str, str2, interfaceC7738q, interfaceC7725d4, c6928a2, (C5155q) obj2, m8587h0, i9);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                C6928a c6928a3 = c6928a;
                                AbstractC3488b.m6400i(str, str2, interfaceC7738q, interfaceC7725d4, c6928a3, (C5155q) obj2, m8587h02, i9);
                                break;
                        }
                        return C0900B.f3255a;
                    }
                };
                return;
            }
            return;
        }
        interfaceC7725d2 = interfaceC7725d;
        if ((i8 & 24576) == 0) {
        }
        if ((i10 & 9363) == 9362) {
        }
        if (i11 != 0) {
        }
        c5155q.m8506Y(5004770);
        int i122 = i10 & 14;
        if (i122 != 4) {
        }
        m8497O = c5155q.m8497O();
        Object obj2 = C5145l.f20694a;
        if (!z8) {
        }
        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        c5155q.m8525i0(m8497O);
        InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        m8606z = AbstractC5157r.m8606z(C2880c2.f10165R, c5155q);
        c5155q.m8506Y(991614696);
        if (((Boolean) m8606z.getValue()).booleanValue()) {
        }
        c6928a.mo3i(c5155q, Integer.valueOf((i10 >> 12) & 14));
        c5155q.m8536q(false);
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: i0 */
    public static final C6841h m6401i0(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new C6841h(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i8 = 0; i8 < readInt; i8++) {
                    iArr[i8] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i9 = 0; i9 < readInt2; i9++) {
                    iArr2[i9] = objectInputStream.readInt();
                }
                C6841h m12160b = AbstractC6842i.m12160b(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return m12160b;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: j */
    public static final void m6402j(float f8, int i8, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i9;
        c5155q.m8509a0(1003732684);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8514d(f8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            if (f8 <= 0.01f) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3787I0(f8, interfaceC7738q, i8, 0);
                    return;
                }
                return;
            }
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(interfaceC7738q, 3), AbstractC1523g.m3266b((float) 1.5d));
            long m17061c = C10548x.m17061c(0.25f, C10548x.f44717e);
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, c2792a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10214e(AbstractC6079e.m10212c(c7735n, 1.0f), AbstractC3487a.m6300D(f8, 0.04f, 1.0f)), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a, c2792a), c5155q, 0);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3787I0(f8, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: k */
    public static final C7045l m6403k(Matcher matcher, int i8, CharSequence charSequence) {
        if (matcher.find(i8)) {
            return new C7045l(matcher, charSequence);
        }
        return null;
    }

    /* renamed from: l */
    public static final long m6404l(String str) {
        long m6412x;
        char charAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i8 = C7325a.f30091p;
        char charAt2 = str.charAt(0);
        int i9 = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z8 = (i9 > 0) && AbstractC7049p.m12371t1(str, '-');
        if (length <= i9) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i9) != 'P') {
            throw new IllegalArgumentException();
        }
        int i10 = i9 + 1;
        if (i10 == length) {
            throw new IllegalArgumentException();
        }
        EnumC7327c enumC7327c = null;
        long j8 = 0;
        boolean z9 = false;
        while (i10 < length) {
            if (str.charAt(i10) != 'T') {
                int i11 = i10;
                while (i11 < str.length() && (('0' <= (charAt = str.charAt(i11)) && charAt < ':') || AbstractC7049p.m12341P0("+-.", charAt))) {
                    i11++;
                }
                String substring = str.substring(i10, i11);
                AbstractC5444k.m9027g(substring, "substring(...)");
                if (substring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = substring.length() + i10;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                }
                char charAt3 = str.charAt(length2);
                int i12 = length2 + 1;
                EnumC7327c m11100t = AbstractC6453h.m11100t(charAt3, z9);
                if (enumC7327c != null && enumC7327c.compareTo(m11100t) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int m12351Z0 = AbstractC7049p.m12351Z0(substring, '.', 0, 6);
                if (m11100t != EnumC7327c.f30096p || m12351Z0 <= 0) {
                    j8 = C7325a.m12663e(j8, m6399h0(m6381V(substring), m11100t));
                } else {
                    String substring2 = substring.substring(0, m12351Z0);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    long m12663e = C7325a.m12663e(j8, m6399h0(m6381V(substring2), m11100t));
                    String substring3 = substring.substring(m12351Z0);
                    AbstractC5444k.m9027g(substring3, "substring(...)");
                    double parseDouble = Double.parseDouble(substring3);
                    double m11097q = AbstractC6453h.m11097q(parseDouble, m11100t, EnumC7327c.f30094n);
                    if (Double.isNaN(m11097q)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long m9571N = AbstractC5779a.m9571N(m11097q);
                    if (-4611686018426999999L > m9571N || m9571N >= 4611686018427000000L) {
                        m6412x = m6412x(AbstractC5779a.m9571N(AbstractC6453h.m11097q(parseDouble, m11100t, EnumC7327c.f30095o)));
                    } else {
                        m6412x = m9571N << 1;
                        int i13 = C7325a.f30091p;
                        int i14 = AbstractC7326b.f30093a;
                    }
                    j8 = C7325a.m12663e(m12663e, m6412x);
                }
                enumC7327c = m11100t;
                i10 = i12;
            } else {
                if (z9 || (i10 = i10 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z9 = true;
            }
        }
        if (!z8) {
            return j8;
        }
        long j9 = ((-(j8 >> 1)) << 1) + (((int) j8) & 1);
        int i15 = AbstractC7326b.f30093a;
        return j9;
    }

    /* renamed from: m */
    public static final LinkedHashSet m6405m(byte[] bArr) {
        ObjectInputStream objectInputStream;
        AbstractC5444k.m9028h(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length != 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i8 = 0; i8 < readInt; i8++) {
                        Uri parse = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        AbstractC5444k.m9027g(parse, "uri");
                        linkedHashSet.add(new C4502c(readBoolean, parse));
                    }
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } finally {
                }
            } finally {
            }
        }
        return linkedHashSet;
    }

    /* renamed from: n */
    public static final void m6406n(C4757s c4757s, String str) {
        C4737J m7834b;
        WorkDatabase workDatabase = c4757s.f18820c;
        AbstractC5444k.m9027g(workDatabase, "workManagerImpl.workDatabase");
        C6516y mo10831v = workDatabase.mo10831v();
        C6494c mo10816f = workDatabase.mo10816f();
        ArrayList m2348k0 = AbstractC1148q.m2348k0(str);
        while (!m2348k0.isEmpty()) {
            String str2 = (String) AbstractC1154w.m2359B0(m2348k0);
            EnumC4493I m11447i = mo10831v.m11447i(str2);
            if (m11447i != EnumC4493I.f17391o && m11447i != EnumC4493I.f17392p) {
                WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
                workDatabase_Impl.m10812b();
                C6501j c6501j = mo10831v.f26312f;
                C1992i m2170a = c6501j.m2170a();
                m2170a.mo2166h(1, str2);
                try {
                    workDatabase_Impl.m10813c();
                    try {
                        m2170a.m4152b();
                        workDatabase_Impl.m10827q();
                    } finally {
                    }
                } finally {
                    c6501j.m2173d(m2170a);
                }
            }
            m2348k0.addAll(mo10816f.m11327q(str2));
        }
        C4743e c4743e = c4757s.f18823f;
        AbstractC5444k.m9027g(c4743e, "workManagerImpl.processor");
        synchronized (c4743e.f18780k) {
            C4521v.m7575e().m7577a(C4743e.f18769l, "Processor cancelling " + str);
            c4743e.f18778i.add(str);
            m7834b = c4743e.m7834b(str);
        }
        C4743e.m7832e(str, m7834b, 1);
        Iterator it = c4757s.f18822e.iterator();
        while (it.hasNext()) {
            ((InterfaceC4745g) it.next()).mo7841b(str);
        }
    }

    /* renamed from: r */
    public static final void m6407r(long j8) {
        if (m6375P(j8)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* renamed from: s */
    public static final void m6408s(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC7972S3.m13597l(th, th2);
            }
        }
    }

    /* renamed from: t */
    public static final String m6409t(int i8) {
        return AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(i8 >= 1000000 ? String.format(Locale.US, "%.1fM", Arrays.copyOf(new Object[]{Float.valueOf(i8 / 1000000.0f)}, 1)) : i8 >= 1000 ? String.format(Locale.US, "%.1fK", Arrays.copyOf(new Object[]{Float.valueOf(i8 / 1000.0f)}, 1)) : String.valueOf(i8), ".0K", "K", false), ".0M", "M", false);
    }

    /* renamed from: u */
    public static final double m6410u(int i8, int i9, int i10, int i11, EnumC10885g enumC10885g) {
        double d8 = i10 / i8;
        double d9 = i11 / i9;
        int ordinal = enumC10885g.ordinal();
        if (ordinal == 0) {
            return Math.max(d8, d9);
        }
        if (ordinal == 1) {
            return Math.min(d8, d9);
        }
        throw new C0907f();
    }

    /* renamed from: w */
    public static final long m6411w(long j8) {
        long j9 = (j8 << 1) + 1;
        int i8 = C7325a.f30091p;
        int i9 = AbstractC7326b.f30093a;
        return j9;
    }

    /* renamed from: x */
    public static final long m6412x(long j8) {
        if (-4611686018426L > j8 || j8 >= 4611686018427L) {
            return m6411w(AbstractC3487a.m6303G(j8, -4611686018427387903L, 4611686018427387903L));
        }
        long j9 = (j8 * 1000000) << 1;
        int i8 = C7325a.f30091p;
        int i9 = AbstractC7326b.f30093a;
        return j9;
    }

    /* renamed from: z */
    public static final boolean m6413z(C0799B c0799b, double d8) {
        Set set;
        return (c0799b == null || (set = c0799b.f2871k) == null || !set.contains(Double.valueOf(d8))) ? false : true;
    }

    /* renamed from: W */
    public abstract void mo6414W(C7532f c7532f, C7532f c7532f2);

    /* renamed from: X */
    public abstract void mo6415X(C7532f c7532f, Thread thread);

    /* renamed from: o */
    public abstract boolean mo6416o(AbstractC7533g abstractC7533g, C7529c c7529c, C7529c c7529c2);

    /* renamed from: p */
    public abstract boolean mo6417p(AbstractC7533g abstractC7533g, Object obj, Object obj2);

    /* renamed from: q */
    public abstract boolean mo6418q(AbstractC7533g abstractC7533g, C7532f c7532f, C7532f c7532f2);

    /* renamed from: v */
    public abstract String mo6419v(byte[] bArr, int i8, int i9);

    /* renamed from: y */
    public abstract int mo6420y(String str, byte[] bArr, int i8, int i9);
}
